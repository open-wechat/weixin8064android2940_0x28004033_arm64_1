package com.tencent.mm.pluginsdk.model;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.tencent.mm.R;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public class g3 extends k3 implements bs.y {

    /* renamed from: a */
    public static final String[] f179013a = {"application/msword", "application/vnd.ms-powerpoint", "application/vnd.ms-excel", "application/pdf", "application/epub+zip", "text/plain", "application/vnd.openxmlformats-officedocument.wordprocessingml.document", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", "application/vnd.openxmlformats-officedocument.presentationml.presentation", "application/zip", "application/rar", "*/ofd"};

    /* renamed from: b */
    public static final List f179014b = Arrays.asList("application/pdf", "application/msword", "application/vnd.ms-powerpoint", "application/vnd.ms-excel", "application/vnd.openxmlformats-officedocument.wordprocessingml.document", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", "application/vnd.openxmlformats-officedocument.presentationml.presentation");

    /* renamed from: c */
    public static final Set f179015c;

    /* renamed from: d */
    public static final String[] f179016d;

    /* renamed from: e */
    public static final Set f179017e;

    /* renamed from: f */
    public static final Map f179018f;

    /* renamed from: g */
    public static final Map f179019g;

    /* renamed from: h */
    public static final int[] f179020h;

    /* renamed from: i */
    public static final int[] f179021i;

    /* renamed from: j */
    public static final int[] f179022j;

    /* renamed from: k */
    public static final int[] f179023k;

    /* renamed from: l */
    public static final int[] f179024l;

    static {
        HashSet hashSet = new HashSet();
        f179015c = hashSet;
        hashSet.add("application/pdf");
        hashSet.add("application/msword");
        hashSet.add("application/vnd.openxmlformats-officedocument.wordprocessingml.document");
        hashSet.add("application/vnd.ms-excel");
        hashSet.add("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        hashSet.add("application/vnd.ms-powerpoint");
        hashSet.add("application/vnd.openxmlformats-officedocument.presentationml.presentation");
        f179016d = new String[]{"application/msword", "application/vnd.ms-powerpoint", "application/vnd.ms-excel", "application/pdf", "application/epub+zip", "text/plain", "application/vnd.openxmlformats-officedocument.wordprocessingml.document", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", "application/vnd.openxmlformats-officedocument.presentationml.presentation", "application/zip", "application/rar", "*/ofd", "application/ofd", "application/ms-word", "application/vnd.ms-word", "application/kswps", "application/kset", "application/wps", "application/wpss", "application/et", "application/ets", "application/wpt", "application/ett", "application/dwg", "application/x-dwg", "application/acad", "image/vnd.dwg", "image/x-dwg", "text/csv", "text/comma-separated-values", "video/*", MimeTypes.APPLICATION_MP4, "*/rmvb", "*/avi", "*/mkv", "application/mpeg*", "application/vnd.rn-realmedia*", "application/3gpp*", "application/vnd.3gp*", "application/x-chm", "application/xslt+xml", "text/xml", "application/xml", "text/rtf", "application/rtf", "text/json", "application/json", "text/xsl", "application/xhtml+xml", "text/html", MimeTypes.AUDIO_MPEG, "audio/x-mpeg", MimeTypes.AUDIO_MP4, "audio/x-wav", MimeTypes.AUDIO_FLAC, "audio/x-flac", "audio/x-ape", "application/flac", "application/x-flac", "audio/x-ms-wma", "audio/amr", "audio/aac", "audio/AMR", "audio/mid", "audio/midi", "audio/ogg", "audio/x-realaudio", "audio/x-pn-realaudio", MimeTypes.AUDIO_AMR_NB, "audio/m4a", "*/mp3", "application/ogg", "image/gif", "image/jpeg", "image/png", "image/tif", "image/tiff", "image/bmp", "image/webp", "application/x-rar-compressed", "application/x-7z-compressed", "application/7z", "application/x-gzip", "application/gzip", "application/x-bzip2", "application/x-gtar", "application/x-tar", "application/vnd.android.package-archive", "application/apk", "application/apk.1", "application/apk.1.1", "application/apk.1.1.1", "application/apk.1.1.1.1", "application/apk.1.1.1.1.1", "*/apk.1", "*/apk.1.1", "*/apk.1.1.1", "*/apk.1.1.1.1", "*/apk.1.1.1.1.1", "*/dwg", "*/et", "*/wps", "*/mp4", "*/wpt", "*/rmvb", "*/mpeg", "*/chm", "*/avi", "*/3gp", "*/gzip", "*/bzip2", MimeTypes.VIDEO_MP4, "*/gtar", "*/gz", "*/bz2", "*/tar.gz"};
        HashSet hashSet2 = new HashSet();
        f179017e = hashSet2;
        hashSet2.add("application/pdf");
        hashSet2.add("application/msword");
        hashSet2.add("application/vnd.openxmlformats-officedocument.wordprocessingml.document");
        hashSet2.add("application/vnd.ms-excel");
        hashSet2.add("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        hashSet2.add("application/vnd.ms-powerpoint");
        hashSet2.add("application/vnd.openxmlformats-officedocument.presentationml.presentation");
        hashSet2.add(MimeTypes.AUDIO_MPEG);
        hashSet2.add("text/plain");
        HashMap map = new HashMap();
        f179018f = map;
        map.put("FROM_SCENE_BOTTOM_BAR", 10210);
        map.put("FROM_SCENE_HALF_DIALOG", 10251);
        map.put("FROM_SCENE_OPEN_NO_OFFICE_FILE", 10261);
        map.put("OTHER_APP_OPEN", 10254);
        map.put("SEARCH_IN_FILE", 10253);
        map.put("FROM_SCENE_OPEN_BY_QB", 10269);
        map.put("FROM_SCENE_OPEN_FILE_NO_SUPPORT_DOWNLOAD_UI", 10270);
        HashMap map2 = new HashMap();
        f179019g = map2;
        map2.put("FROM_SCENE_BOTTOM_BAR", "https://upage.imtt.qq.com/m_imtt/download-middle-page/plugin/20220318/wechat_plugin.html?channel=1100124136");
        map2.put("FROM_SCENE_HALF_DIALOG", "https://upage.imtt.qq.com/m_imtt/download-middle-page/plugin/20220318/wechat_plugin.html?channel=1100124150");
        map2.put("FROM_SCENE_OPEN_NO_OFFICE_FILE", "https://upage.imtt.qq.com/m_imtt/download-middle-page/plugin/20220318/wechat_plugin.html?channel=1100124190");
        f179020h = new int[]{R.raw.app_attach_file_icon_word, R.raw.app_attach_file_icon_ppt, R.raw.app_attach_file_icon_excel, R.raw.app_attach_file_icon_pdf, R.raw.app_attach_file_icon_epub, R.raw.app_attach_file_icon_txt, R.raw.app_attach_file_icon_word, R.raw.app_attach_file_icon_excel, R.raw.app_attach_file_icon_ppt, R.raw.app_attach_file_icon_rar, R.raw.app_attach_file_icon_rar, R.raw.app_attach_file_icon_ofd};
        f179021i = new int[]{R.raw.app_attach_file_icon_word, R.raw.app_attach_file_icon_ppt, R.raw.app_attach_file_icon_excel, R.raw.app_attach_file_icon_pdf, R.raw.app_attach_file_icon_epub, R.raw.app_attach_file_icon_txt, R.raw.app_attach_file_icon_word, R.raw.app_attach_file_icon_excel, R.raw.app_attach_file_icon_ppt, R.raw.app_attach_file_icon_rar, R.raw.app_attach_file_icon_rar, R.raw.app_attach_file_icon_ofd};
        f179022j = new int[]{R.raw.app_attach_file_icon_word, R.raw.app_attach_file_icon_ppt, R.raw.app_attach_file_icon_excel, R.raw.app_attach_file_icon_pdf, R.raw.app_attach_file_icon_epub, R.raw.app_attach_file_icon_txt_dark, R.raw.app_attach_file_icon_word, R.raw.app_attach_file_icon_excel, R.raw.app_attach_file_icon_ppt, R.raw.app_attach_file_icon_rar, R.raw.app_attach_file_icon_rar, R.raw.app_attach_file_icon_ofd};
        f179023k = new int[]{R.raw.app_attach_file_icon_word_simple, R.raw.app_attach_file_icon_ppt_simple, R.raw.app_attach_file_icon_excel_simple, R.raw.app_attach_file_icon_pdf_simple, R.raw.app_attach_file_icon_epub_simple, R.raw.app_attach_file_icon_simple, R.raw.app_attach_file_icon_word_simple, R.raw.app_attach_file_icon_excel_simple, R.raw.app_attach_file_icon_ppt_simple, R.raw.app_attach_file_icon_rar_simple, R.raw.app_attach_file_icon_rar_simple, R.raw.app_attach_file_icon_ofd_simple};
        f179024l = new int[]{R.raw.app_attach_file_icon_word_simple, R.raw.app_attach_file_icon_ppt_simple, R.raw.app_attach_file_icon_excel_simple, R.raw.app_attach_file_icon_pdf_simple, R.raw.app_attach_file_icon_epub_simple, R.raw.app_attach_file_icon_simple_dark, R.raw.app_attach_file_icon_word_simple, R.raw.app_attach_file_icon_excel_simple, R.raw.app_attach_file_icon_ppt_simple, R.raw.app_attach_file_icon_rar_simple, R.raw.app_attach_file_icon_rar_simple, R.raw.app_attach_file_icon_ofd_simple};
    }

    public static j3 j(Context context, Uri uri) {
        Intent intent = new Intent("com.tencent.QQBrowser.action.VIEW");
        intent.setData(uri);
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
        if (listQueryIntentActivities.size() <= 0) {
            return null;
        }
        j3 j3Var = new j3(null);
        for (ResolveInfo resolveInfo : listQueryIntentActivities) {
            String str = resolveInfo.activityInfo.packageName;
            if (str.contains("com.tencent.mtt")) {
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                j3Var.f179055a = activityInfo.name;
                j3Var.f179056b = activityInfo.packageName;
                return j3Var;
            }
            if (str.contains("com.tencent.qbx")) {
                ActivityInfo activityInfo2 = resolveInfo.activityInfo;
                j3Var.f179055a = activityInfo2.name;
                j3Var.f179056b = activityInfo2.packageName;
            }
        }
        return j3Var;
    }

    public static boolean k(String str, String str2) {
        return (x8.K0(str) || x8.K0(str2) || (!l(str) && !((HashSet) f179017e).contains(str2))) ? false : true;
    }

    public static boolean l(String str) {
        oc0.r rVar = (oc0.r) bv4.n0.c(oc0.r.class);
        if (rVar == null) {
            return false;
        }
        Intent intent = new Intent();
        ((nc0.u) rVar).getClass();
        boolean z16 = com.tencent.xweb.n.h(str, true, intent) == com.tencent.xweb.k.XWEB;
        StringBuilder sb6 = new StringBuilder("fileCanOpenByXWeb fileExt = ");
        if (str == null) {
            str = "";
        }
        sb6.append(str);
        sb6.append(", ret = ");
        sb6.append(z16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QQBrowserHelper", sb6.toString(), null);
        return z16;
    }

    public static i3 m(Context context) throws PackageManager.NameNotFoundException {
        int i16;
        i3 i3Var = new i3();
        try {
            PackageManager packageManager = context.getPackageManager();
            PackageInfo packageInfo = null;
            try {
                packageInfo = packageManager.getPackageInfo("com.tencent.mtt", 0);
                i3Var.f179045a = 2;
                i3Var.f179047c = "ADRQB_";
                if (packageInfo != null && (i16 = packageInfo.versionCode) > 420000) {
                    i3Var.f179046b = i16;
                    i3Var.f179047c += packageInfo.versionName.replaceAll("\\.", "");
                    return i3Var;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
            try {
                try {
                    try {
                        try {
                            try {
                                packageInfo = packageManager.getPackageInfo("com.tencent.qbx", 0);
                                i3Var.f179045a = 0;
                                i3Var.f179047c = "ADRQBX_";
                            } catch (PackageManager.NameNotFoundException unused2) {
                                packageInfo = packageManager.getPackageInfo("com.tencent.mtt", 0);
                                i3Var.f179045a = 2;
                                i3Var.f179047c = "ADRQB_";
                            }
                        } catch (PackageManager.NameNotFoundException unused3) {
                            packageInfo = packageManager.getPackageInfo("com.tencent.qbx5", 0);
                            i3Var.f179045a = 1;
                            i3Var.f179047c = "ADRQBX5_";
                        }
                    } catch (PackageManager.NameNotFoundException unused4) {
                        packageInfo = packageManager.getPackageInfo("com.tencent.mtt.x86", 0);
                        i3Var.f179045a = 2;
                        i3Var.f179047c = "ADRQB_";
                    }
                } catch (Exception unused5) {
                }
            } catch (Exception unused6) {
                j3 j3VarJ = j(context, Uri.parse("http://appchannel.html5.qq.com/directdown?app=qqbrowser&channel=10375"));
                if (j3VarJ != null && !TextUtils.isEmpty(j3VarJ.f179056b)) {
                    PackageInfo packageInfo2 = packageManager.getPackageInfo(j3VarJ.f179056b, 0);
                    try {
                        i3Var.f179045a = 2;
                        i3Var.f179047c = "ADRQB_";
                    } catch (Exception unused7) {
                    }
                    packageInfo = packageInfo2;
                }
            }
            if (packageInfo != null) {
                i3Var.f179046b = packageInfo.versionCode;
                i3Var.f179047c += packageInfo.versionName.replaceAll("\\.", "");
            }
        } catch (Exception unused8) {
        }
        return i3Var;
    }

    public static int n(String str, boolean z16) {
        String strO = o(str);
        int i16 = -1;
        for (int i17 = 0; i17 < 12; i17++) {
            if (f179013a[i17].equals(strO)) {
                i16 = i17;
            }
        }
        return i16 != -1 ? z16 ? f179021i[i16] : f179020h[i16] : R.raw.app_attach_file_icon_unknow;
    }

    public static String o(String str) {
        String mimeTypeFromExtension = (str == null || str.length() <= 0) ? null : MimeTypeMap.getSingleton().getMimeTypeFromExtension(str);
        if (mimeTypeFromExtension != null && mimeTypeFromExtension.length() != 0) {
            return mimeTypeFromExtension;
        }
        return "*/" + str;
    }

    public static boolean p(Context context) {
        return m(context).f179045a != -1;
    }

    public static void q(Context context, String str, String str2, String str3, String str4, String str5, String str6) {
        r(context, str, str2, str3, str4, str5, str6, null);
    }

    public static void r(final Context context, final String str, final String str2, final String str3, final String str4, String str5, final String str6, final bs.z zVar) {
        Integer num;
        int iIntValue = 0;
        String strF = l3.a().b(0, null).f();
        if (!x8.K0(str5)) {
            Map map = f179019g;
            if (((HashMap) map).containsKey(str5)) {
                strF = (String) ((HashMap) map).get(str5);
            }
            Map map2 = f179018f;
            if (((HashMap) map2).containsKey(str5) && (num = (Integer) ((HashMap) map2).get(str5)) != null) {
                iIntValue = num.intValue();
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QQBrowserHelper", "launchOrInstallQQBrowser: %s,%s,%s", str5, Integer.valueOf(iIntValue), strF);
        }
        final int i16 = iIntValue;
        if (p(context)) {
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(context);
            r1Var.g(context.getString(R.string.g_7, context.getString(R.string.lc9)));
            r1Var.a(true);
            r1Var.m(R.string.i4);
            r1Var.l(new com.tencent.mm.ui.widget.dialog.t1(str, str2, str3, zVar, str4, str6, context, i16) { // from class: com.tencent.mm.pluginsdk.model.g3$$a

                /* renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f179025a;

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f179026b;

                /* renamed from: c, reason: collision with root package name */
                public final /* synthetic */ String f179027c;

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ String f179028d;

                /* renamed from: e, reason: collision with root package name */
                public final /* synthetic */ String f179029e;

                /* renamed from: f, reason: collision with root package name */
                public final /* synthetic */ Context f179030f;

                /* renamed from: g, reason: collision with root package name */
                public final /* synthetic */ int f179031g;

                {
                    this.f179028d = str4;
                    this.f179029e = str6;
                    this.f179030f = context;
                    this.f179031g = i16;
                }

                @Override // com.tencent.mm.ui.widget.dialog.t1
                public final void a(boolean z16, String str7) {
                    String str8 = this.f179027c;
                    String str9 = this.f179028d;
                    String str10 = this.f179029e;
                    Context context2 = this.f179030f;
                    if (z16) {
                        String str11 = this.f179025a;
                        if (!x8.K0(str11)) {
                            String str12 = this.f179026b;
                            if (!x8.K0(str12) && !x8.K0(str8)) {
                                e3.b(str9, str8, str10, 152L, context2);
                                com.tencent.mm.pluginsdk.ui.otherway.e0.f180502a.a("com.tencent.mtt", com.tencent.mm.pluginsdk.ui.tools.f.g(str8));
                                Intent intentC = com.tencent.mm.pluginsdk.ui.tools.f.c(context2, com.tencent.mm.pluginsdk.ui.tools.f.g(str8), str11, str12, this.f179031g);
                                if (x8.I0(context2, intentC, false, false)) {
                                    Context context3 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                                    ArrayList arrayList = new ArrayList();
                                    arrayList.add(intentC);
                                    Collections.reverse(arrayList);
                                    ie0.a.d(context3, arrayList.toArray(), "com/tencent/mm/pluginsdk/model/QQBrowserHelper", "lambda$launchOrInstallQQBrowser$0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tencent/mm/feature/appchooser/api/IQQBrowserHelperService$OnDismissListener;Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;IZLjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                                    context3.startActivity((Intent) arrayList.get(0));
                                    ie0.a.f(context3, "com/tencent/mm/pluginsdk/model/QQBrowserHelper", "lambda$launchOrInstallQQBrowser$0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tencent/mm/feature/appchooser/api/IQQBrowserHelperService$OnDismissListener;Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;IZLjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                                    return;
                                }
                                return;
                            }
                        }
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.QQBrowserHelper", "launchOrInstallQQBrowser: fail by NPE", null);
                    }
                }
            });
            r1Var.i(new com.tencent.mm.ui.widget.dialog.t1() { // from class: com.tencent.mm.pluginsdk.model.g3$$b
                @Override // com.tencent.mm.ui.widget.dialog.t1
                public final void a(boolean z16, String str7) {
                    e3.b(str4, str3, str6, 153L, context);
                }
            });
            r1Var.e(new DialogInterface.OnDismissListener(zVar) { // from class: com.tencent.mm.pluginsdk.model.g3$$c
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    String[] strArr = g3.f179013a;
                }
            });
            r1Var.o();
            e3.b(str4, str3, str6, 151L, context);
            return;
        }
        String postId = String.valueOf(i16);
        kotlin.jvm.internal.o.g(postId, "postId");
        df0.a.c(new IPCString(postId), f3.f179010d, null, 4, null);
        zi4.f fVar = new zi4.f(context);
        fVar.f445103b = "mmdownloadapp_teNYsTpJ8ofO09hqmb";
        ((yi4.l) ((zi4.g) bv4.n0.c(zi4.g.class))).aa(fVar, null);
        if (zVar != null) {
            zVar.b();
        }
    }

    @Override // com.tencent.mm.pluginsdk.model.k3
    public String a(Context context, ResolveInfo resolveInfo) {
        ActivityInfo activityInfo;
        String str;
        if (context == null || resolveInfo == null || (activityInfo = resolveInfo.activityInfo) == null || (str = activityInfo.packageName) == null) {
            return null;
        }
        if ("com.qihoo.browser".equals(str)) {
            return "360\u6d4f\u89c8\u5668";
        }
        if ("com.mx.browser".equals(str)) {
            return "\u50b2\u6e38\u4e91\u6d4f\u89c8\u5668";
        }
        if ("com.dolphin.browser.xf".equals(str)) {
            return "\u6d77\u8c5a\u6d4f\u89c8\u5668";
        }
        if ("com.UCMobile".equals(str)) {
            return "UC\u6d4f\u89c8\u5668";
        }
        if ("com.baidu.browser.apps".equals(str)) {
            return "\u767e\u5ea6\u6d4f\u89c8\u5668";
        }
        if ("sogou.mobile.explorer".equals(str)) {
            return "\u641c\u72d7\u6d4f\u89c8\u5668";
        }
        if ("com.ijinshan.browser".equals(str)) {
            return "\u730e\u8c79\u6d4f\u89c8\u5668";
        }
        if ("com.mediawoz.xbrowser".equals(str)) {
            return "GO\u6d4f\u89c8\u5668";
        }
        if ("com.oupeng.browser".equals(str)) {
            return "\u6b27\u670b\u6d4f\u89c8\u5668";
        }
        if ("com.tiantianmini.android.browser".equals(str)) {
            return "\u5929\u5929\u6d4f\u89c8\u5668";
        }
        CharSequence charSequenceLoadLabel = resolveInfo.activityInfo.loadLabel(context.getPackageManager());
        if (charSequenceLoadLabel != null) {
            Matcher matcher = Pattern.compile("\\(.*\u63a8\u8350.*\\)", 2).matcher(charSequenceLoadLabel.toString());
            if (matcher.find()) {
                return matcher.replaceAll("");
            }
        }
        return resolveInfo.activityInfo.loadLabel(context.getPackageManager()).toString();
    }

    @Override // com.tencent.mm.pluginsdk.model.k3
    public bs.u b() {
        bs.u uVar = new bs.u();
        uVar.f17568b = R.string.hok;
        uVar.f17570d = R.string.hop;
        uVar.f17567a = R.drawable.icon_qqbrowser;
        return uVar;
    }

    @Override // com.tencent.mm.pluginsdk.model.k3
    public String c() {
        return "qq_browser.apk";
    }

    @Override // com.tencent.mm.pluginsdk.model.k3
    public String d() {
        return "http://appchannel.html5.qq.com/directdown?app=qqbrowser&channel=10318";
    }

    @Override // com.tencent.mm.pluginsdk.model.k3
    public String e() {
        return "com.tencent.mtt";
    }

    @Override // com.tencent.mm.pluginsdk.model.k3
    public String f() {
        return "https://upage.imtt.qq.com/m_imtt/download-middle-page/plugin/wechat_plugin.html";
    }

    @Override // com.tencent.mm.pluginsdk.model.k3
    public boolean g(Context context) throws PackageManager.NameNotFoundException {
        i3 i3VarM = m(context);
        int i16 = i3VarM.f179045a;
        if (i16 == -1) {
            return false;
        }
        return i16 != 2 || i3VarM.f179046b >= 33;
    }

    @Override // com.tencent.mm.pluginsdk.model.k3
    public boolean h(String str) {
        return "com.tencent.mtt".equals(str) || "com.tencent.qbx".equals(str) || "com.tencent.mtt.x86".equals(str) || "com.tencent.qbx5".equals(str);
    }

    @Override // com.tencent.mm.pluginsdk.model.k3
    public boolean i(Context context, Intent intent) {
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
        if (listQueryIntentActivities != null && listQueryIntentActivities.size() > 0) {
            Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
            while (it.hasNext()) {
                String str = it.next().activityInfo.packageName;
                if (str.contains("com.tencent.mtt") || str.contains("com.tencent.qbx")) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int s(android.content.Context r14, java.lang.String r15) throws android.content.pm.PackageManager.NameNotFoundException, android.app.PendingIntent.CanceledException {
        /*
            Method dump skipped, instructions count: 465
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.model.g3.s(android.content.Context, java.lang.String):int");
    }
}
