package hg5;

import android.content.Context;
import com.tencent.xwebsdk.BuildConfig;
import gg5.w3;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public abstract class m {

    /* renamed from: a */
    public static final Map f261528a = new HashMap();

    /* renamed from: b */
    public static volatile boolean f261529b = false;

    /* JADX WARN: Removed duplicated region for block: B:98:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(int r9) {
        /*
            boolean r0 = hg5.m.f261529b
            java.lang.String r1 = "XWalkPluginManager"
            if (r0 != 0) goto Lc
            java.lang.String r9 = "checkKeyFiles error, not init"
            gg5.w3.c(r1, r9)
            return
        Lc:
            java.util.Map r0 = hg5.m.f261528a
            r2 = r0
            java.util.HashMap r2 = (java.util.HashMap) r2
            int r2 = r2.size()
            if (r2 != 0) goto L1d
            java.lang.String r9 = "checkFilesSimple error, sPluginMap size is 0"
            gg5.w3.c(r1, r9)
            return
        L1d:
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L27:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Ld9
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r1 = r1.getValue()
            hg5.h r1 = (hg5.h) r1
            r2 = 1
            int r3 = r1.f(r2)
            if (r3 <= 0) goto L27
            java.util.List r4 = r1.j(r3)
            if (r4 != 0) goto L51
            java.lang.String r1 = r1.m()
            r2 = 7
            java.lang.String r4 = "keyFilesList"
            dg5.b.a(r9, r1, r3, r2, r4)
            goto L27
        L51:
            r5 = 0
        L52:
            int r6 = r4.size()
            if (r5 >= r6) goto L27
            java.lang.Object r6 = r4.get(r5)
            if (r6 != 0) goto L5f
            goto L77
        L5f:
            java.io.File r6 = new java.io.File
            java.lang.Object r7 = r4.get(r5)
            java.lang.String r7 = (java.lang.String) r7
            r6.<init>(r7)
            boolean r7 = r6.exists()
            if (r7 == 0) goto L7a
            boolean r6 = r6.isFile()
            if (r6 != 0) goto L77
            goto L7a
        L77:
            int r5 = r5 + 1
            goto L52
        L7a:
            java.lang.String r6 = r1.m()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "apk file in version = ("
            r7.<init>(r8)
            r7.append(r3)
            java.lang.String r8 = ") missed"
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            gg5.w3.c(r6, r7)
            java.lang.Object r6 = r4.get(r5)
            if (r6 == 0) goto Lba
            java.lang.Object r6 = r4.get(r5)
            java.lang.String r6 = (java.lang.String) r6
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto Lba
            java.lang.Object r4 = r4.get(r5)
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r5 = java.io.File.separator
            java.lang.String[] r4 = r4.split(r5)
            int r5 = r4.length
            if (r5 <= 0) goto Lba
            int r5 = r4.length
            int r5 = r5 - r2
            r4 = r4[r5]
            goto Lbc
        Lba:
            java.lang.String r4 = ""
        Lbc:
            java.lang.String r5 = r1.m()
            r6 = 2
            dg5.b.a(r9, r5, r3, r6, r4)
            r4 = -1
            r1.u(r4, r2)
            java.lang.String r1 = r1.o(r3)
            if (r1 == 0) goto L27
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L27
            gg5.v.h(r1)
            goto L27
        Ld9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: hg5.m.a(int):void");
    }

    public static List b() {
        ArrayList arrayList = new ArrayList();
        if (!f261529b) {
            w3.c("XWalkPluginManager", "getAllPlugins error, not init");
            return arrayList;
        }
        Iterator it = ((HashMap) f261528a).entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add((h) ((Map.Entry) it.next()).getValue());
        }
        return arrayList;
    }

    public static Map c(Context context) {
        HashMap map = new HashMap();
        map.put(BuildConfig.PLUGIN_NAME_FULL_SCREEN_VIDEO, Integer.valueOf(XWalkEnvironment.j(context, BuildConfig.PLUGIN_NAME_FULL_SCREEN_VIDEO)));
        map.put(BuildConfig.PLUGIN_NAME_PDF, Integer.valueOf(XWalkEnvironment.j(context, BuildConfig.PLUGIN_NAME_PDF)));
        map.put(BuildConfig.PLUGIN_NAME_PPT, Integer.valueOf(XWalkEnvironment.j(context, BuildConfig.PLUGIN_NAME_PPT)));
        map.put(BuildConfig.PLUGIN_NAME_WORD, Integer.valueOf(XWalkEnvironment.j(context, BuildConfig.PLUGIN_NAME_WORD)));
        map.put(BuildConfig.PLUGIN_NAME_EXCEL, Integer.valueOf(XWalkEnvironment.j(context, BuildConfig.PLUGIN_NAME_EXCEL)));
        map.put(BuildConfig.PLUGIN_NAME_OFFICE, Integer.valueOf(XWalkEnvironment.j(context, BuildConfig.PLUGIN_NAME_OFFICE)));
        map.put(BuildConfig.PLUGIN_NAME_TXT, Integer.valueOf(XWalkEnvironment.j(context, BuildConfig.PLUGIN_NAME_TXT)));
        return map;
    }

    public static h d(String str) {
        if (!f261529b) {
            w3.c("XWalkPluginManager", "getPlugin error, not init");
            return null;
        }
        if (str == null || str.isEmpty()) {
            return null;
        }
        return (h) ((HashMap) f261528a).get(str);
    }

    public static l e(File file) {
        if (file == null) {
            w3.c("XWalkPluginManager", "getPluginInfoFromDir, dirFile is null");
            return null;
        }
        if (!file.exists() || !file.isDirectory()) {
            w3.c("XWalkPluginManager", "getPluginInfoFromDir, dirFile is invalid");
            return null;
        }
        String name = file.getName();
        int iLastIndexOf = name.lastIndexOf(95);
        if (iLastIndexOf < 0 || iLastIndexOf >= name.length() - 1) {
            w3.c("XWalkPluginManager", "getPluginInfoFromDir, can not find _");
            return null;
        }
        try {
            return new l(name.substring(0, iLastIndexOf), Integer.parseInt(name.substring(iLastIndexOf + 1)));
        } catch (Throwable th6) {
            w3.c("XWalkPluginManager", "getPluginInfoFromDir, error: " + th6);
            return null;
        }
    }

    public static synchronized boolean f() {
        if (f261529b) {
            fe5.c.a(new k());
        } else {
            w3.f("XWalkPluginManager", "initPlugins");
            d dVar = new d();
            Map map = f261528a;
            ((HashMap) map).put(BuildConfig.PLUGIN_NAME_FULL_SCREEN_VIDEO, dVar);
            ((HashMap) map).put(BuildConfig.PLUGIN_NAME_PDF, new f());
            ((HashMap) map).put(BuildConfig.PLUGIN_NAME_PPT, new g());
            ((HashMap) map).put(BuildConfig.PLUGIN_NAME_WORD, new a0());
            ((HashMap) map).put(BuildConfig.PLUGIN_NAME_EXCEL, new c());
            ((HashMap) map).put(BuildConfig.PLUGIN_NAME_OFFICE, new e());
            ((HashMap) map).put(BuildConfig.PLUGIN_NAME_TXT, new z());
            f261529b = true;
            try {
                w3.f("XWalkPluginManager", "initEmbedPluginInfo, no embed or embed failed, return");
            } catch (Throwable th6) {
                w3.d("XWalkPluginManager", "initEmbedPluginInfo error", th6);
            }
            fe5.c.a(new k());
        }
        return true;
    }
}
