package com.tencent.tinker.loader.hotplug;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.text.TextUtils;
import com.eclipsesource.mmv8.Platform;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tinker.loader.shareutil.ShareReflectUtil;
import com.tencent.tinker.loader.shareutil.ShareTinkerLog;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes11.dex */
public final class IncrementComponentManager {
    private static final String TAG = "Tinker.IncrementCompMgr";
    private static final int TAG_ACTIVITY = 0;
    private static final int TAG_PROVIDER = 2;
    private static final int TAG_RECEIVER = 3;
    private static final int TAG_SERVICE = 1;
    private static Context sContext;
    private static volatile boolean sInitialized;
    private static String sPackageName;
    private static final Map<String, ActivityInfo> CLASS_NAME_TO_ACTIVITY_INFO_MAP = new HashMap();
    private static final Map<String, IntentFilter> CLASS_NAME_TO_INTENT_FILTER_MAP = new HashMap();
    private static final AttrTranslator<ActivityInfo> ACTIVITY_INFO_ATTR_TRANSLATOR = new AttrTranslator<ActivityInfo>() { // from class: com.tencent.tinker.loader.hotplug.IncrementComponentManager.1
        private int parseLaunchMode(String str) {
            if ("standard".equalsIgnoreCase(str)) {
                return 0;
            }
            if ("singleTop".equalsIgnoreCase(str)) {
                return 1;
            }
            if ("singleTask".equalsIgnoreCase(str)) {
                return 2;
            }
            if ("singleInstance".equalsIgnoreCase(str)) {
                return 3;
            }
            ShareTinkerLog.w(IncrementComponentManager.TAG, "Unknown launchMode: " + str, new Object[0]);
            return 0;
        }

        private int parseScreenOrientation(String str) {
            if ("unspecified".equalsIgnoreCase(str)) {
                return -1;
            }
            if ("behind".equalsIgnoreCase(str)) {
                return 3;
            }
            if ("landscape".equalsIgnoreCase(str)) {
                return 0;
            }
            if ("portrait".equalsIgnoreCase(str)) {
                return 1;
            }
            if ("reverseLandscape".equalsIgnoreCase(str)) {
                return 8;
            }
            if ("reversePortrait".equalsIgnoreCase(str)) {
                return 9;
            }
            if ("sensorLandscape".equalsIgnoreCase(str)) {
                return 6;
            }
            if ("sensorPortrait".equalsIgnoreCase(str)) {
                return 7;
            }
            if ("sensor".equalsIgnoreCase(str)) {
                return 4;
            }
            if ("fullSensor".equalsIgnoreCase(str)) {
                return 10;
            }
            if ("nosensor".equalsIgnoreCase(str)) {
                return 5;
            }
            if ("user".equalsIgnoreCase(str)) {
                return 2;
            }
            if ("fullUser".equalsIgnoreCase(str)) {
                return 13;
            }
            if ("locked".equalsIgnoreCase(str)) {
                return 14;
            }
            if ("userLandscape".equalsIgnoreCase(str)) {
                return 11;
            }
            return "userPortrait".equalsIgnoreCase(str) ? 12 : -1;
        }

        @Override // com.tencent.tinker.loader.hotplug.IncrementComponentManager.AttrTranslator
        public void onInit(Context context, int i16, XmlPullParser xmlPullParser) {
            if (i16 == 0) {
                try {
                    if (xmlPullParser.getEventType() == 2 && EnvConsts.ACTIVITY_MANAGER_SRVNAME.equals(xmlPullParser.getName())) {
                    } else {
                        throw new IllegalStateException("unexpected xml parser state when parsing incremental component manifest.");
                    }
                } catch (XmlPullParserException e16) {
                    throw new IllegalStateException(e16);
                }
            }
        }

        @Override // com.tencent.tinker.loader.hotplug.IncrementComponentManager.AttrTranslator
        public void onTranslate(Context context, int i16, String str, String str2, ActivityInfo activityInfo) {
            int identifier = 0;
            if (TPReportKeys.PlayerStep.PLAYER_TRACK_NAME.equals(str)) {
                if (str2.charAt(0) != '.') {
                    activityInfo.name = str2;
                    return;
                }
                activityInfo.name = context.getPackageName() + str2;
                return;
            }
            if ("parentActivityName".equals(str)) {
                if (str2.charAt(0) != '.') {
                    activityInfo.parentActivityName = str2;
                    return;
                }
                activityInfo.parentActivityName = context.getPackageName() + str2;
                return;
            }
            if ("exported".equals(str)) {
                activityInfo.exported = "true".equalsIgnoreCase(str2);
                return;
            }
            if ("launchMode".equals(str)) {
                activityInfo.launchMode = parseLaunchMode(str2);
                return;
            }
            if ("theme".equals(str)) {
                activityInfo.theme = context.getResources().getIdentifier(str2, "style", context.getPackageName());
                return;
            }
            if ("uiOptions".equals(str)) {
                activityInfo.uiOptions = Integer.decode(str2).intValue();
                return;
            }
            if ("permission".equals(str)) {
                activityInfo.permission = str2;
                return;
            }
            if ("taskAffinity".equals(str)) {
                activityInfo.taskAffinity = str2;
                return;
            }
            if ("multiprocess".equals(str)) {
                if ("true".equalsIgnoreCase(str2)) {
                    activityInfo.flags |= 1;
                    return;
                } else {
                    activityInfo.flags &= -2;
                    return;
                }
            }
            if ("finishOnTaskLaunch".equals(str)) {
                if ("true".equalsIgnoreCase(str2)) {
                    activityInfo.flags |= 2;
                    return;
                } else {
                    activityInfo.flags &= -3;
                    return;
                }
            }
            if ("clearTaskOnLaunch".equals(str)) {
                if ("true".equalsIgnoreCase(str2)) {
                    activityInfo.flags |= 4;
                    return;
                } else {
                    activityInfo.flags &= -5;
                    return;
                }
            }
            if ("noHistory".equals(str)) {
                if ("true".equalsIgnoreCase(str2)) {
                    activityInfo.flags |= 128;
                    return;
                } else {
                    activityInfo.flags &= -129;
                    return;
                }
            }
            if ("alwaysRetainTaskState".equals(str)) {
                if ("true".equalsIgnoreCase(str2)) {
                    activityInfo.flags |= 8;
                    return;
                } else {
                    activityInfo.flags &= -9;
                    return;
                }
            }
            if ("stateNotNeeded".equals(str)) {
                if ("true".equalsIgnoreCase(str2)) {
                    activityInfo.flags |= 16;
                    return;
                } else {
                    activityInfo.flags &= -17;
                    return;
                }
            }
            if ("excludeFromRecents".equals(str)) {
                if ("true".equalsIgnoreCase(str2)) {
                    activityInfo.flags |= 32;
                    return;
                } else {
                    activityInfo.flags &= -33;
                    return;
                }
            }
            if ("allowTaskReparenting".equals(str)) {
                if ("true".equalsIgnoreCase(str2)) {
                    activityInfo.flags |= 64;
                    return;
                } else {
                    activityInfo.flags &= -65;
                    return;
                }
            }
            if ("finishOnCloseSystemDialogs".equals(str)) {
                if ("true".equalsIgnoreCase(str2)) {
                    activityInfo.flags |= 256;
                    return;
                } else {
                    activityInfo.flags &= -257;
                    return;
                }
            }
            if ("showOnLockScreen".equals(str) || "showForAllUsers".equals(str)) {
                int valueOfStaticIntField = ShareReflectUtil.getValueOfStaticIntField(ActivityInfo.class, "FLAG_SHOW_FOR_ALL_USERS", 0);
                if ("true".equalsIgnoreCase(str2)) {
                    activityInfo.flags = valueOfStaticIntField | activityInfo.flags;
                    return;
                } else {
                    activityInfo.flags = (~valueOfStaticIntField) & activityInfo.flags;
                    return;
                }
            }
            if ("immersive".equals(str)) {
                if ("true".equalsIgnoreCase(str2)) {
                    activityInfo.flags |= 2048;
                    return;
                } else {
                    activityInfo.flags &= -2049;
                    return;
                }
            }
            if ("hardwareAccelerated".equals(str)) {
                if ("true".equalsIgnoreCase(str2)) {
                    activityInfo.flags |= 512;
                    return;
                } else {
                    activityInfo.flags &= -513;
                    return;
                }
            }
            if ("documentLaunchMode".equals(str)) {
                activityInfo.documentLaunchMode = Integer.decode(str2).intValue();
                return;
            }
            if ("maxRecents".equals(str)) {
                activityInfo.maxRecents = Integer.decode(str2).intValue();
                return;
            }
            if ("configChanges".equals(str)) {
                activityInfo.configChanges = Integer.decode(str2).intValue();
                return;
            }
            if ("windowSoftInputMode".equals(str)) {
                activityInfo.softInputMode = Integer.decode(str2).intValue();
                return;
            }
            if ("persistableMode".equals(str)) {
                activityInfo.persistableMode = Integer.decode(str2).intValue();
                return;
            }
            if ("allowEmbedded".equals(str)) {
                int valueOfStaticIntField2 = ShareReflectUtil.getValueOfStaticIntField(ActivityInfo.class, "FLAG_ALLOW_EMBEDDED", 0);
                if ("true".equalsIgnoreCase(str2)) {
                    activityInfo.flags = valueOfStaticIntField2 | activityInfo.flags;
                    return;
                } else {
                    activityInfo.flags = (~valueOfStaticIntField2) & activityInfo.flags;
                    return;
                }
            }
            if ("autoRemoveFromRecents".equals(str)) {
                if ("true".equalsIgnoreCase(str2)) {
                    activityInfo.flags |= 8192;
                    return;
                } else {
                    activityInfo.flags &= -8193;
                    return;
                }
            }
            if ("relinquishTaskIdentity".equals(str)) {
                if ("true".equalsIgnoreCase(str2)) {
                    activityInfo.flags |= 4096;
                    return;
                } else {
                    activityInfo.flags &= -4097;
                    return;
                }
            }
            if ("resumeWhilePausing".equals(str)) {
                if ("true".equalsIgnoreCase(str2)) {
                    activityInfo.flags |= 16384;
                    return;
                } else {
                    activityInfo.flags &= -16385;
                    return;
                }
            }
            if ("screenOrientation".equals(str)) {
                activityInfo.screenOrientation = parseScreenOrientation(str2);
                return;
            }
            if ("label".equals(str)) {
                try {
                    identifier = context.getResources().getIdentifier(str2, "string", IncrementComponentManager.sPackageName);
                } catch (Throwable unused) {
                }
                if (identifier != 0) {
                    activityInfo.labelRes = identifier;
                    return;
                } else {
                    activityInfo.nonLocalizedLabel = str2;
                    return;
                }
            }
            try {
                if ("icon".equals(str)) {
                    activityInfo.icon = context.getResources().getIdentifier(str2, null, IncrementComponentManager.sPackageName);
                } else if ("banner".equals(str)) {
                    activityInfo.banner = context.getResources().getIdentifier(str2, null, IncrementComponentManager.sPackageName);
                } else if (!"logo".equals(str)) {
                } else {
                    activityInfo.logo = context.getResources().getIdentifier(str2, null, IncrementComponentManager.sPackageName);
                }
            } catch (Throwable unused2) {
            }
        }
    };

    /* loaded from: classes8.dex */
    public static abstract class AttrTranslator<T_RESULT> {
        private AttrTranslator() {
        }

        public void onInit(Context context, int i16, XmlPullParser xmlPullParser) {
        }

        public abstract void onTranslate(Context context, int i16, String str, String str2, T_RESULT t_result);

        public final void translate(Context context, int i16, XmlPullParser xmlPullParser, T_RESULT t_result) {
            onInit(context, i16, xmlPullParser);
            int attributeCount = xmlPullParser.getAttributeCount();
            for (int i17 = 0; i17 < attributeCount; i17++) {
                if (Platform.ANDROID.equals(xmlPullParser.getAttributePrefix(i17))) {
                    onTranslate(context, i16, xmlPullParser.getAttributeName(i17), xmlPullParser.getAttributeValue(i17), t_result);
                }
            }
        }
    }

    private IncrementComponentManager() {
        throw new UnsupportedOperationException();
    }

    private static synchronized void ensureInitialized() {
        if (!sInitialized) {
            throw new IllegalStateException("Not initialized!!");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v3, types: [org.xmlpull.v1.XmlPullParser] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static synchronized boolean init(android.content.Context r6, com.tencent.tinker.loader.shareutil.ShareSecurityCheck r7) {
        /*
            java.lang.Class<com.tencent.tinker.loader.hotplug.IncrementComponentManager> r0 = com.tencent.tinker.loader.hotplug.IncrementComponentManager.class
            monitor-enter(r0)
            java.util.HashMap r1 = r7.getMetaContentMap()     // Catch: java.lang.Throwable -> Lad
            java.lang.String r2 = "assets/inc_component_meta.txt"
            boolean r1 = r1.containsKey(r2)     // Catch: java.lang.Throwable -> Lad
            if (r1 != 0) goto L1b
            java.lang.String r6 = "Tinker.IncrementCompMgr"
            java.lang.String r7 = "package has no incremental component meta, skip init."
            r1 = 0
            java.lang.Object[] r2 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> Lad
            com.tencent.tinker.loader.shareutil.ShareTinkerLog.i(r6, r7, r2)     // Catch: java.lang.Throwable -> Lad
            monitor-exit(r0)
            return r1
        L1b:
            boolean r1 = r6 instanceof android.content.ContextWrapper     // Catch: java.lang.Throwable -> Lad
            if (r1 == 0) goto L2b
            r1 = r6
            android.content.ContextWrapper r1 = (android.content.ContextWrapper) r1     // Catch: java.lang.Throwable -> Lad
            android.content.Context r1 = r1.getBaseContext()     // Catch: java.lang.Throwable -> Lad
            if (r1 != 0) goto L29
            goto L2b
        L29:
            r6 = r1
            goto L1b
        L2b:
            com.tencent.tinker.loader.hotplug.IncrementComponentManager.sContext = r6     // Catch: java.lang.Throwable -> Lad
            java.lang.String r1 = r6.getPackageName()     // Catch: java.lang.Throwable -> Lad
            com.tencent.tinker.loader.hotplug.IncrementComponentManager.sPackageName = r1     // Catch: java.lang.Throwable -> Lad
            java.util.HashMap r7 = r7.getMetaContentMap()     // Catch: java.lang.Throwable -> Lad
            java.lang.String r1 = "assets/inc_component_meta.txt"
            java.lang.Object r7 = r7.get(r1)     // Catch: java.lang.Throwable -> Lad
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Throwable -> Lad
            java.io.StringReader r1 = new java.io.StringReader     // Catch: java.lang.Throwable -> Lad
            r1.<init>(r7)     // Catch: java.lang.Throwable -> Lad
            r7 = 0
            org.xmlpull.v1.XmlPullParser r2 = android.util.Xml.newPullParser()     // Catch: java.lang.Throwable -> L99 org.xmlpull.v1.XmlPullParserException -> L9c
            r2.setInput(r1)     // Catch: java.lang.Throwable -> L95 org.xmlpull.v1.XmlPullParserException -> L97
            int r3 = r2.getEventType()     // Catch: java.lang.Throwable -> L95 org.xmlpull.v1.XmlPullParserException -> L97
        L50:
            r4 = 1
            if (r3 == r4) goto L8b
            r4 = 2
            if (r3 == r4) goto L57
            goto L86
        L57:
            java.lang.String r3 = r2.getName()     // Catch: java.lang.Throwable -> L95 org.xmlpull.v1.XmlPullParserException -> L97
            java.lang.String r4 = "activity"
            boolean r4 = r4.equalsIgnoreCase(r3)     // Catch: java.lang.Throwable -> L95 org.xmlpull.v1.XmlPullParserException -> L97
            if (r4 == 0) goto L6f
            android.content.pm.ActivityInfo r3 = parseActivity(r6, r2)     // Catch: java.lang.Throwable -> L95 org.xmlpull.v1.XmlPullParserException -> L97
            java.util.Map<java.lang.String, android.content.pm.ActivityInfo> r4 = com.tencent.tinker.loader.hotplug.IncrementComponentManager.CLASS_NAME_TO_ACTIVITY_INFO_MAP     // Catch: java.lang.Throwable -> L95 org.xmlpull.v1.XmlPullParserException -> L97
            java.lang.String r5 = r3.name     // Catch: java.lang.Throwable -> L95 org.xmlpull.v1.XmlPullParserException -> L97
            r4.put(r5, r3)     // Catch: java.lang.Throwable -> L95 org.xmlpull.v1.XmlPullParserException -> L97
            goto L86
        L6f:
            java.lang.String r4 = "service"
            boolean r4 = r4.equalsIgnoreCase(r3)     // Catch: java.lang.Throwable -> L95 org.xmlpull.v1.XmlPullParserException -> L97
            if (r4 == 0) goto L78
            goto L86
        L78:
            java.lang.String r4 = "receiver"
            boolean r4 = r4.equalsIgnoreCase(r3)     // Catch: java.lang.Throwable -> L95 org.xmlpull.v1.XmlPullParserException -> L97
            if (r4 == 0) goto L81
            goto L86
        L81:
            java.lang.String r4 = "provider"
            r4.equalsIgnoreCase(r3)     // Catch: java.lang.Throwable -> L95 org.xmlpull.v1.XmlPullParserException -> L97
        L86:
            int r3 = r2.next()     // Catch: java.lang.Throwable -> L95 org.xmlpull.v1.XmlPullParserException -> L97
            goto L50
        L8b:
            com.tencent.tinker.loader.hotplug.IncrementComponentManager.sInitialized = r4     // Catch: java.lang.Throwable -> L95 org.xmlpull.v1.XmlPullParserException -> L97
            r2.setInput(r7)     // Catch: java.lang.Throwable -> L90
        L90:
            com.tencent.tinker.loader.shareutil.SharePatchFileUtil.closeQuietly(r1)     // Catch: java.lang.Throwable -> Lad
            monitor-exit(r0)
            return r4
        L95:
            r6 = move-exception
            goto La4
        L97:
            r6 = move-exception
            goto L9e
        L99:
            r6 = move-exception
            r2 = r7
            goto La4
        L9c:
            r6 = move-exception
            r2 = r7
        L9e:
            java.io.IOException r3 = new java.io.IOException     // Catch: java.lang.Throwable -> L95
            r3.<init>(r6)     // Catch: java.lang.Throwable -> L95
            throw r3     // Catch: java.lang.Throwable -> L95
        La4:
            if (r2 == 0) goto La9
            r2.setInput(r7)     // Catch: java.lang.Throwable -> La9
        La9:
            com.tencent.tinker.loader.shareutil.SharePatchFileUtil.closeQuietly(r1)     // Catch: java.lang.Throwable -> Lad
            throw r6     // Catch: java.lang.Throwable -> Lad
        Lad:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.tinker.loader.hotplug.IncrementComponentManager.init(android.content.Context, com.tencent.tinker.loader.shareutil.ShareSecurityCheck):boolean");
    }

    public static boolean isIncrementActivity(String str) {
        ensureInitialized();
        return str != null && CLASS_NAME_TO_ACTIVITY_INFO_MAP.containsKey(str);
    }

    private static synchronized ActivityInfo parseActivity(Context context, XmlPullParser xmlPullParser) {
        ActivityInfo activityInfo;
        activityInfo = new ActivityInfo();
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        activityInfo.applicationInfo = applicationInfo;
        activityInfo.packageName = sPackageName;
        activityInfo.processName = applicationInfo.processName;
        activityInfo.launchMode = 0;
        activityInfo.permission = applicationInfo.permission;
        activityInfo.screenOrientation = -1;
        activityInfo.taskAffinity = applicationInfo.taskAffinity;
        if ((applicationInfo.flags & 536870912) != 0) {
            activityInfo.flags |= 512;
        }
        activityInfo.documentLaunchMode = 0;
        activityInfo.uiOptions = applicationInfo.uiOptions;
        ACTIVITY_INFO_ATTR_TRANSLATOR.translate(context, 0, xmlPullParser, activityInfo);
        int depth = xmlPullParser.getDepth();
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1 || (next == 3 && xmlPullParser.getDepth() <= depth)) {
                break;
            }
            if (next != 3 && next != 4) {
                String name = xmlPullParser.getName();
                if ("intent-filter".equalsIgnoreCase(name)) {
                    parseIntentFilter(context, activityInfo.name, xmlPullParser);
                } else if ("meta-data".equalsIgnoreCase(name)) {
                    parseMetaData(context, activityInfo, xmlPullParser);
                }
            }
        }
        return activityInfo;
    }

    private static synchronized void parseIntentFilter(Context context, String str, XmlPullParser xmlPullParser) {
        IntentFilter intentFilter = new IntentFilter();
        String attributeValue = xmlPullParser.getAttributeValue(null, DownloadInfo.PRIORITY);
        if (!TextUtils.isEmpty(attributeValue)) {
            intentFilter.setPriority(Integer.decode(attributeValue).intValue());
        }
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "autoVerify");
        if (!TextUtils.isEmpty(attributeValue2)) {
            try {
                ShareReflectUtil.findMethod((Class<?>) IntentFilter.class, "setAutoVerify", (Class<?>[]) new Class[]{Boolean.TYPE}).invoke(intentFilter, Boolean.valueOf("true".equalsIgnoreCase(attributeValue2)));
            } catch (Throwable unused) {
            }
        }
        int depth = xmlPullParser.getDepth();
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1 || (next == 3 && xmlPullParser.getDepth() <= depth)) {
                break;
            }
            if (next != 3 && next != 4) {
                String name = xmlPullParser.getName();
                if ("action".equals(name)) {
                    String attributeValue3 = xmlPullParser.getAttributeValue(null, TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                    if (attributeValue3 != null) {
                        intentFilter.addAction(attributeValue3);
                    }
                } else if ("category".equals(name)) {
                    String attributeValue4 = xmlPullParser.getAttributeValue(null, TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                    if (attributeValue4 != null) {
                        intentFilter.addCategory(attributeValue4);
                    }
                } else if ("data".equals(name)) {
                    String attributeValue5 = xmlPullParser.getAttributeValue(null, "mimeType");
                    if (attributeValue5 != null) {
                        try {
                            intentFilter.addDataType(attributeValue5);
                        } catch (IntentFilter.MalformedMimeTypeException e16) {
                            throw new XmlPullParserException("bad mimeType", xmlPullParser, e16);
                        }
                    }
                    String attributeValue6 = xmlPullParser.getAttributeValue(null, "scheme");
                    if (attributeValue6 != null) {
                        intentFilter.addDataScheme(attributeValue6);
                    }
                    String attributeValue7 = xmlPullParser.getAttributeValue(null, "ssp");
                    if (attributeValue7 != null) {
                        intentFilter.addDataSchemeSpecificPart(attributeValue7, 0);
                    }
                    String attributeValue8 = xmlPullParser.getAttributeValue(null, "sspPrefix");
                    if (attributeValue8 != null) {
                        intentFilter.addDataSchemeSpecificPart(attributeValue8, 1);
                    }
                    String attributeValue9 = xmlPullParser.getAttributeValue(null, "sspPattern");
                    if (attributeValue9 != null) {
                        intentFilter.addDataSchemeSpecificPart(attributeValue9, 2);
                    }
                    String attributeValue10 = xmlPullParser.getAttributeValue(null, "host");
                    String attributeValue11 = xmlPullParser.getAttributeValue(null, "port");
                    if (attributeValue10 != null) {
                        intentFilter.addDataAuthority(attributeValue10, attributeValue11);
                    }
                    String attributeValue12 = xmlPullParser.getAttributeValue(null, ConstantsKinda.INTENT_LITEAPP_PATH);
                    if (attributeValue12 != null) {
                        intentFilter.addDataPath(attributeValue12, 0);
                    }
                    String attributeValue13 = xmlPullParser.getAttributeValue(null, "pathPrefix");
                    if (attributeValue13 != null) {
                        intentFilter.addDataPath(attributeValue13, 1);
                    }
                    String attributeValue14 = xmlPullParser.getAttributeValue(null, "pathPattern");
                    if (attributeValue14 != null) {
                        intentFilter.addDataPath(attributeValue14, 2);
                    }
                }
                skipCurrentTag(xmlPullParser);
            }
        }
        CLASS_NAME_TO_INTENT_FILTER_MAP.put(str, intentFilter);
    }

    private static synchronized void parseMetaData(Context context, ActivityInfo activityInfo, XmlPullParser xmlPullParser) {
        ClassLoader classLoader = IncrementComponentManager.class.getClassLoader();
        String attributeValue = xmlPullParser.getAttributeValue(null, TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "value");
        if (!TextUtils.isEmpty(attributeValue)) {
            if (activityInfo.metaData == null) {
                activityInfo.metaData = new Bundle(classLoader);
            }
            activityInfo.metaData.putString(attributeValue, attributeValue2);
        }
    }

    public static ActivityInfo queryActivityInfo(String str) {
        ensureInitialized();
        if (str != null) {
            return CLASS_NAME_TO_ACTIVITY_INFO_MAP.get(str);
        }
        return null;
    }

    public static ResolveInfo resolveIntent(Intent intent) {
        IntentFilter intentFilter;
        String className;
        ensureInitialized();
        ComponentName component = intent.getComponent();
        int i16 = -1;
        int i17 = 0;
        if (component != null) {
            className = component.getClassName();
            if (CLASS_NAME_TO_ACTIVITY_INFO_MAP.containsKey(className)) {
                i16 = 0;
            } else {
                className = null;
            }
            intentFilter = null;
        } else {
            int i18 = -1;
            String str = null;
            intentFilter = null;
            int i19 = 0;
            for (Map.Entry<String, IntentFilter> entry : CLASS_NAME_TO_INTENT_FILTER_MAP.entrySet()) {
                String key = entry.getKey();
                IntentFilter value = entry.getValue();
                int iMatch = value.match(intent.getAction(), intent.getType(), intent.getScheme(), intent.getData(), intent.getCategories(), TAG);
                boolean z16 = (iMatch == -3 || iMatch == -4 || iMatch == -2 || iMatch == -1) ? false : true;
                int priority = value.getPriority();
                if (z16 && priority > i18) {
                    intentFilter = value;
                    str = key;
                    i19 = iMatch;
                    i18 = priority;
                }
            }
            className = str;
            i16 = i18;
            i17 = i19;
        }
        if (className == null) {
            return null;
        }
        ResolveInfo resolveInfo = new ResolveInfo();
        ActivityInfo activityInfo = CLASS_NAME_TO_ACTIVITY_INFO_MAP.get(className);
        resolveInfo.activityInfo = activityInfo;
        resolveInfo.filter = intentFilter;
        resolveInfo.match = i17;
        resolveInfo.priority = i16;
        resolveInfo.resolvePackageName = sPackageName;
        resolveInfo.icon = activityInfo.icon;
        resolveInfo.labelRes = activityInfo.labelRes;
        return resolveInfo;
    }

    private static void skipCurrentTag(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth();
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1) {
                return;
            }
            if (next == 3 && xmlPullParser.getDepth() <= depth) {
                return;
            }
        }
    }
}
