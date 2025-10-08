package com.tencent.mm.pluginsdk.ui.tools;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.MimeTypeMap;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ExDeviceHaveBindNetworkDeviceEvent;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.repairer.config.file.RepairerConfigFileOpenDirect;
import com.tencent.mm.ui.MMActivity;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import wq4.r30;

/* loaded from: classes6.dex */
public abstract class f {

    /* renamed from: b */
    public static Intent f181156b;

    /* renamed from: c */
    public static WeakReference f181157c;

    /* renamed from: e */
    public static final HashMap f181159e;

    /* renamed from: a */
    public static final List f181155a = new ArrayList();

    /* renamed from: d */
    public static final HashMap f181158d = new HashMap();

    static {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            String[] strArrSplit = com.tencent.mm.vfs.w6.N("assets:///mimetype.txt").split("\n");
            for (String str : strArrSplit) {
                String[] strArrSplit2 = str.split(",");
                if (strArrSplit2 == null || strArrSplit2.length <= 1 || com.tencent.mm.sdk.platformtools.x8.K0(strArrSplit2[0]) || com.tencent.mm.sdk.platformtools.x8.K0(strArrSplit2[1])) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppChooserIntentUtil", "mimeType %s", str);
                } else {
                    f181158d.put(strArrSplit2[0].trim(), strArrSplit2[1].trim());
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppChooserIntentUtil", "read from mimetype text %d %d %d", Integer.valueOf(strArrSplit.length), Integer.valueOf(f181158d.size()), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppChooserIntentUtil", e16, "read mimeType from asset", new Object[0]);
        }
        HashMap map = new HashMap();
        f181159e = map;
        map.put("txt", "mtt/txt");
        map.put("epub", "mtt/epub");
        map.put("pdf", "mtt/pdf");
        map.put("doc", "mtt/doc");
        map.put("xls", "mtt/xls");
        map.put("ppt", "mtt/ppt");
        map.put("docx", "mtt/docx");
        map.put("xlsx", "mtt/xlsx");
        map.put("pptx", "mtt/pptx");
        map.put("chm", "mtt/chm");
        map.put("ini", "mtt/ini");
        map.put("log", "mtt/log");
        map.put("bat", "mtt/bat");
        map.put("php", "mtt/php");
        map.put("lrc", "mtt/lrc");
        map.put("js", "mtt/js");
    }

    public static void a(String str, int i16) {
        if (rg0.j1.a()) {
            rg0.j1.u().d().w(e(str, i16), "");
        }
    }

    public static Intent b(Context context, String str, String str2) {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.addFlags(268435456);
        com.tencent.mm.sdk.platformtools.i1.e(context, intent, new com.tencent.mm.vfs.r6(com.tencent.mm.vfs.z7.a(str2 == null ? "" : str2)), str, false);
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppChooserIntentUtil", "createNormalIntent %s %s %s", str, str2, intent.toString());
        } catch (Exception unused) {
        }
        return intent;
    }

    public static Intent c(Context context, String str, String str2, String str3, int i16) {
        Intent intent = new Intent();
        intent.setPackage("com.tencent.mtt");
        intent.addFlags(268435456);
        intent.setAction("android.intent.action.VIEW");
        intent.putExtra("ChannelID", "com.tencent.mm");
        intent.putExtra("key_reader_sdk_id", 1);
        intent.putExtra("key_reader_sdk_type", 0);
        intent.putExtra("key_reader_sdk_path", str2);
        intent.putExtra("key_reader_sdk_sub_id", 1);
        if (i16 != -1) {
            intent.putExtra("PosID", i16);
        }
        if (str3 != null) {
            intent.putExtra(DownloadInfo.FILENAME, str3);
            intent.putExtra("key_reader_sdk_format", com.tencent.mm.vfs.w6.o(str3));
        }
        com.tencent.mm.sdk.platformtools.i1.e(context, intent, new com.tencent.mm.vfs.r6(com.tencent.mm.vfs.z7.a(str2 == null ? "" : str2)), str, false);
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppChooserIntentUtil", "createQQBrowserIntent %s %s %s", str, str2, intent.toString());
        } catch (Exception unused) {
        }
        return intent;
    }

    public static Intent d(Context context, String str, String str2) {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.addFlags(268435456);
        intent.putExtra("android.intent.extra.STREAM", com.tencent.mm.sdk.platformtools.i1.b(context, new com.tencent.mm.vfs.r6(com.tencent.mm.vfs.z7.a(str2 == null ? "" : str2))));
        intent.addFlags(1);
        intent.setType(str);
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppChooserIntentUtil", "createSendNormalIntent %s %s %s", str, str2, intent.toString());
        } catch (Exception unused) {
        }
        return intent;
    }

    public static int e(String str, int i16) {
        return str != null ? i16 + 274528 + str.hashCode() : i16 + 274528;
    }

    public static String f(String str, int i16) {
        return (String) rg0.j1.u().d().l(e(str, i16), "");
    }

    public static String g(String str) {
        String strConcat = "application/octet-stream";
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(str);
            if (com.tencent.mm.sdk.platformtools.x8.K0(mimeTypeFromExtension)) {
                mimeTypeFromExtension = (String) f181158d.get(str);
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(mimeTypeFromExtension)) {
                strConcat = mimeTypeFromExtension;
            } else if (!str.startsWith("/")) {
                strConcat = "application/".concat(str);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppChooserIntentUtil", "getMimeTypeByExt fileExt: %s mimeType: %s", str, strConcat);
        return strConcat;
    }

    public static void h(Activity activity, int i16, int i17, Intent intent, boolean z16, int i18, int i19, int i26) {
        if (i16 == 2) {
            if (-1 != i17 || intent == null) {
                if (4098 == i17) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppChooserIntentUtil", "Not Found App Support media type", null);
                    if (z16) {
                        tw4.e1.i(activity, i18, i19);
                        return;
                    }
                    return;
                }
                if (4097 != i17) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppChooserIntentUtil", "AppChooserUI result code is not ok or data is null", null);
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppChooserIntentUtil", "AppChooserUI result code is no choice", null);
                if (z16) {
                    tw4.e1.i(activity, i18, i19);
                    return;
                }
                return;
            }
            String stringExtra = intent.getStringExtra("selectpkg");
            Intent intent2 = (Intent) intent.getBundleExtra("transferback").getParcelable("targetintent");
            if (intent2 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppChooserIntentUtil", "AppChooserUI target intent is null in handlerResultOfAppChooserUI", null);
                if (z16) {
                    tw4.e1.i(activity, i18, i19);
                    return;
                }
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppChooserIntentUtil", "AppChooserUI select package name %s and target intent is not null", stringExtra);
            Intent intent3 = new Intent(intent2);
            intent3.setPackage(stringExtra);
            com.tencent.mm.pluginsdk.ui.otherway.e0.f180502a.a(stringExtra, intent2.getType());
            if (!com.tencent.mm.sdk.platformtools.x8.I0(activity, intent3, true, false)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppChooserIntentUtil", "Always Intent is not support mimetype", null);
                if (z16) {
                    tw4.e1.i(activity, i18, i19);
                    return;
                }
                return;
            }
            try {
                if ("com.tencent.mtt".equals(stringExtra)) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11168, 5, Integer.valueOf(i26));
                    intent3.putExtra("PosID", 10262);
                    intent3.putExtra("ChannelID", "com.tencent.mtt");
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent3);
                Collections.reverse(arrayList);
                ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/tools/AppChooserIntentUtil", "handlerResultOfAppChooserUI", "(Landroid/app/Activity;IILandroid/content/Intent;ZIII)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                activity.startActivity((Intent) arrayList.get(0));
                ie0.a.f(activity, "com/tencent/mm/pluginsdk/ui/tools/AppChooserIntentUtil", "handlerResultOfAppChooserUI", "(Landroid/app/Activity;IILandroid/content/Intent;ZIII)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } catch (ActivityNotFoundException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppChooserIntentUtil", "ActivityNotFoundException:" + e16, null);
                if (z16) {
                    tw4.e1.i(activity, i18, i19);
                }
            }
        }
    }

    public static void i(Context context, long j16, String str, boolean z16, String str2, String str3, String str4, int i16, String str5, r30 r30Var) {
        if (!com.tencent.mm.pluginsdk.model.g3.k(str3, str5)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppChooserIntentUtil", "openByMiniQB: file Can't OpenByMiniQB ", null);
            return;
        }
        ExDeviceHaveBindNetworkDeviceEvent exDeviceHaveBindNetworkDeviceEvent = new ExDeviceHaveBindNetworkDeviceEvent();
        dl.d6 d6Var = exDeviceHaveBindNetworkDeviceEvent.f51489g;
        d6Var.f212577a = j16;
        d6Var.f212578b = str;
        exDeviceHaveBindNetworkDeviceEvent.e();
        dl.e6 e6Var = exDeviceHaveBindNetworkDeviceEvent.f51490h;
        boolean z17 = e6Var.f212685a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppChooserIntentUtil", "openByMiniQB msgId: " + j16 + ", filePath:" + str2 + ", fileExt:" + str3 + ", sence:" + i16, null);
        Intent intent = new Intent();
        intent.putExtra("msg_id", j16);
        intent.putExtra("msg_talker", str);
        intent.putExtra("msg_share_forbidden", z16);
        intent.putExtra("open_in_device", e6Var.f212685a);
        intent.putExtra("file_path", str2);
        intent.putExtra("file_ext", str3);
        intent.putExtra("file_name", str4);
        intent.putExtra("sence", i16);
        if (r30Var != null) {
            try {
                intent.putExtra("key_multi_task_common_info", r30Var.toByteArray());
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppChooserIntentUtil", "invoke openByMiniQB Exception! Error:%s", e16.getMessage());
            }
        }
        intent.addFlags(268435456);
        intent.setComponent(new ComponentName(com.tencent.mm.ui.v2.f197718a, "com.tencent.mm.booter.MMReceivers$ToolsProcessReceiver"));
        intent.putExtra("tools_process_action_code_key", "com.tencent.mm.intent.ACTION_CHECK_MINIQB_CAN_OPEN_FILE");
        if (qy1.d.g().c(new RepairerConfigFileOpenDirect()) == 1) {
            com.tencent.mm.pluginsdk.model.o3.a(intent);
        } else {
            context.sendBroadcast(intent);
        }
        if (str2 == null) {
            str2 = "";
        }
        Uri uriB = com.tencent.mm.sdk.platformtools.i1.b(context, new com.tencent.mm.vfs.r6(com.tencent.mm.vfs.z7.a(str2)));
        if (uriB != null) {
            ((HashSet) com.tencent.mm.sdk.platformtools.x8.f182605g).add(uriB.toString());
        }
    }

    public static void j(String str, int i16) {
        if (str != null) {
            rg0.j1.u().d().w(i16 + 274576 + str.hashCode(), Boolean.TRUE);
        } else {
            rg0.j1.u().d().l(i16 + 274576, Boolean.TRUE);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void k(android.app.Activity r32, long r33, java.lang.String r35, java.lang.String r36, java.lang.String r37, java.lang.String r38, int r39) {
        /*
            Method dump skipped, instructions count: 766
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.ui.tools.f.k(android.app.Activity, long, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x021d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean l(long r32, java.lang.String r34, boolean r35, java.lang.String r36, java.lang.String r37, java.lang.String r38, int r39, wq4.r30 r40, boolean r41) {
        /*
            Method dump skipped, instructions count: 586
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.ui.tools.f.l(long, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, int, wq4.r30, boolean):boolean");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:421|(2:423|(14:425|(1:427)(1:428)|429|433|(1:436)|437|488|438|(1:440)(1:441)|(1:443)|444|(1:446)|447|451)(1:430))(1:431)|432|433|(0)|437|488|438|(0)(0)|(0)|444|(0)|447|451) */
    /* JADX WARN: Can't wrap try/catch for region: R(21:486|355|(1:(20:371|482|372|373|(1:375)(1:376)|377|(1:379)|380|470|381|382|472|383|384|395|(1:397)|398|(1:400)(1:401)|(1:403)(1:404)|405)(1:368))(1:362)|369|373|(0)(0)|377|(0)|380|470|381|382|472|383|384|395|(0)|398|(0)(0)|(0)(0)|405) */
    /* JADX WARN: Can't wrap try/catch for region: R(7:278|(1:280)(2:281|(1:283)(2:284|(1:286)(13:288|492|289|(1:291)(1:293)|292|295|(4:297|(1:334)(14:302|490|303|304|495|305|(2:308|306)|497|309|(2:312|310)|498|313|314|(0)(4:324|(3:326|(1:328)|329)(1:330)|(0)(1:333)|(11:337|341|342|476|343|(1:348)(1:347)|349|(1:351)|352|353|(21:486|355|(1:(20:371|482|372|373|(1:375)(1:376)|377|(1:379)|380|470|381|382|472|383|384|395|(1:397)|398|(1:400)(1:401)|(1:403)(1:404)|405)(1:368))(1:362)|369|373|(0)(0)|377|(0)|380|470|381|382|472|383|384|395|(0)|398|(0)(0)|(0)(0)|405)(0))(1:338)))|335|(0)(0))(1:339)|340|341|342|476|343|(7:345|348|349|(0)|352|353|(0)(0))(0))))|287|342|476|343|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:385:0x048c, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:387:0x048e, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:388:0x048f, code lost:
    
        r13 = "MicroMsg.AppChooserIntentUtil";
     */
    /* JADX WARN: Code restructure failed: missing block: B:391:0x0496, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:392:0x0497, code lost:
    
        r13 = "MicroMsg.AppChooserIntentUtil";
        r4 = r32;
        r3 = r39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:449:0x081a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:450:0x081b, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.e(r13, "startByQb() (by QQBrowserDocumentIntent) Exception:%s %s", r0.getClass().getSimpleName(), r0.getMessage());
        r14.a(r1, r3, -102, r40 + r0.getMessage());
        com.tencent.xweb.n.p(r14);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0382 A[Catch: Exception -> 0x0496, TryCatch #3 {Exception -> 0x0496, blocks: (B:343:0x02f5, B:345:0x0382, B:349:0x038b, B:351:0x039f, B:352:0x03bf), top: B:476:0x02f5 }] */
    /* JADX WARN: Removed duplicated region for block: B:348:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x039f A[Catch: Exception -> 0x0496, TryCatch #3 {Exception -> 0x0496, blocks: (B:343:0x02f5, B:345:0x0382, B:349:0x038b, B:351:0x039f, B:352:0x03bf), top: B:476:0x02f5 }] */
    /* JADX WARN: Removed duplicated region for block: B:365:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0433  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x046c A[Catch: Exception -> 0x0492, TryCatch #6 {Exception -> 0x0492, blocks: (B:373:0x041a, B:377:0x0434, B:379:0x046c, B:380:0x047b, B:372:0x0417), top: B:482:0x0417 }] */
    /* JADX WARN: Removed duplicated region for block: B:397:0x059d  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x0628  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x062a  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x062d  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x0631  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x063e  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x065d  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x069c  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x074c  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x07cb A[Catch: Exception -> 0x081a, TryCatch #9 {Exception -> 0x081a, blocks: (B:438:0x076e, B:440:0x07cb, B:443:0x07db, B:444:0x07e5, B:446:0x07e9, B:447:0x0805), top: B:488:0x076e }] */
    /* JADX WARN: Removed duplicated region for block: B:441:0x07d8  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x07db A[Catch: Exception -> 0x081a, TryCatch #9 {Exception -> 0x081a, blocks: (B:438:0x076e, B:440:0x07cb, B:443:0x07db, B:444:0x07e5, B:446:0x07e9, B:447:0x0805), top: B:488:0x076e }] */
    /* JADX WARN: Removed duplicated region for block: B:446:0x07e9 A[Catch: Exception -> 0x081a, TryCatch #9 {Exception -> 0x081a, blocks: (B:438:0x076e, B:440:0x07cb, B:443:0x07db, B:444:0x07e5, B:446:0x07e9, B:447:0x0805), top: B:488:0x076e }] */
    /* JADX WARN: Removed duplicated region for block: B:452:0x0856  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x0891  */
    /* JADX WARN: Removed duplicated region for block: B:486:0x03d1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v45, types: [java.lang.Object[], java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v50 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m(java.lang.String r47, java.lang.String r48, java.lang.String r49, java.lang.String r50, int r51, boolean r52, wq4.r30 r53) throws org.json.JSONException, java.security.NoSuchAlgorithmException, android.content.pm.PackageManager.NameNotFoundException {
        /*
            Method dump skipped, instructions count: 2424
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.ui.tools.f.m(java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, boolean, wq4.r30):boolean");
    }

    public static boolean n(Activity activity, String str, String str2, int i16, int i17) {
        String strG = g(str2);
        Uri uriB = com.tencent.mm.sdk.platformtools.i1.b(activity, new com.tencent.mm.vfs.r6(com.tencent.mm.vfs.z7.a(str == null ? "" : str)));
        Bundle bundle = new Bundle();
        Intent intentB = b(activity, strG, str);
        bundle.putString("targeturl", uriB != null ? uriB.toString() : "");
        bundle.putString("filepath", str);
        bundle.putString("fileext", str2);
        bundle.putParcelable("targetintent", intentB);
        Intent intent = new Intent(activity, (Class<?>) AppChooserUI.class);
        intent.putExtra("type", 0);
        intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, activity.getResources().getString(R.string.b74));
        intent.putExtra("mimetype", strG);
        intent.putExtra("targetintent", intentB);
        intent.putExtra("transferback", bundle);
        intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, i16);
        intent.putExtra("enter_scene", i17);
        intent.putExtra("openWay", true);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(2);
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/tools/AppChooserIntentUtil", "startChooseWayActivity", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;II)Z", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        return true;
    }

    public static void o(MMActivity mMActivity, String str, String str2, int i16) {
        String strG = g(str2);
        a(strG, 0);
        Uri uriB = com.tencent.mm.sdk.platformtools.i1.b(mMActivity, new com.tencent.mm.vfs.r6(com.tencent.mm.vfs.z7.a(str == null ? "" : str)));
        Bundle bundle = new Bundle();
        Intent intentB = b(mMActivity, strG, str);
        bundle.putString("targeturl", uriB.toString());
        bundle.putString("filepath", str);
        bundle.putString("fileext", str2);
        bundle.putParcelable("targetintent", intentB);
        Intent intent = new Intent();
        intent.putExtra("type", 0);
        intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, mMActivity.getResources().getString(R.string.b74));
        intent.putExtra("mimetype", strG);
        intent.putExtra("targetintent", intentB);
        intent.putExtra("transferback", bundle);
        intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, i16);
        intent.putExtra("openWay", true);
        oq4.l.w(mMActivity, ".pluginsdk.ui.tools.AppChooserUI", intent, 2, new e(mMActivity, i16));
    }
}
