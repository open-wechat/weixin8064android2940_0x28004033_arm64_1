package pa4;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.updater.xlabupdater.XUpdateDownloadUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.r7;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import rd5.t0;
import s65.a1;
import wk5.n0;
import wq4.c96;

/* loaded from: classes9.dex */
public final class c0 {

    /* renamed from: a */
    public static final c0 f326176a = new c0();

    /* renamed from: b */
    public static final Map f326177b = new LinkedHashMap();

    /* renamed from: c */
    public static final r6 f326178c;

    /* renamed from: d */
    public static boolean f326179d;

    /* renamed from: e */
    public static String f326180e;

    /* renamed from: f */
    public static final r f326181f;

    /* renamed from: g */
    public static final y f326182g;

    /* renamed from: h */
    public static final x f326183h;

    static {
        r7 r7Var = q7.f199827a;
        f326178c = vj0.b.i0("patchapk");
        f326180e = "";
        f326181f = new r();
        f326182g = new y();
        f326183h = new x();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(pa4.c0 r3, java.lang.String r4, di5.l r5) {
        /*
            java.util.Map r0 = pa4.c0.f326177b
            r3.b(r4, r0)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r1 = "notifyCallback "
            r3.<init>(r1)
            r3.append(r4)
            r1 = 32
            r3.append(r1)
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r1 = r0.get(r4)
            java.util.Set r1 = (java.util.Set) r1
            r2 = 0
            if (r1 == 0) goto L29
            int r1 = r1.size()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L2a
        L29:
            r1 = r2
        L2a:
            r3.append(r1)
            java.lang.String r3 = r3.toString()
            java.lang.String r1 = "MicroMsg.XUpdate.XUpdateHelper"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r3, r2)
            pa4.y r3 = pa4.c0.f326182g
            r5.invoke(r3)
            java.lang.Object r3 = r0.get(r4)
            java.util.Set r3 = (java.util.Set) r3
            if (r3 == 0) goto L4c
            boolean r3 = r3.isEmpty()
            r1 = 1
            r3 = r3 ^ r1
            if (r3 != r1) goto L4c
            goto L4d
        L4c:
            r1 = 0
        L4d:
            if (r1 != 0) goto L55
            pa4.r r3 = pa4.c0.f326181f
            r5.invoke(r3)
            goto L79
        L55:
            java.lang.Object r3 = r0.get(r4)
            java.util.Set r3 = (java.util.Set) r3
            if (r3 == 0) goto L79
            java.util.Iterator r3 = r3.iterator()
        L61:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L79
            java.lang.Object r4 = r3.next()
            java.lang.ref.WeakReference r4 = (java.lang.ref.WeakReference) r4
            java.lang.Object r4 = r4.get()
            pa4.q r4 = (pa4.q) r4
            if (r4 == 0) goto L61
            r5.invoke(r4)
            goto L61
        L79:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: pa4.c0.a(pa4.c0, java.lang.String, di5.l):void");
    }

    public final void b(String str, Map map) {
        Iterator it;
        Set set = (Set) map.get(str);
        if (set == null || (it = set.iterator()) == null) {
            return;
        }
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            if ((weakReference != null ? (q) weakReference.get() : null) == null) {
                StringBuilder sb6 = new StringBuilder("clearEmptyCallbacks clear ");
                sb6.append(weakReference != null ? Integer.valueOf(weakReference.hashCode()) : null);
                m2.j("MicroMsg.XUpdate.XUpdateHelper", sb6.toString(), null);
                it.remove();
            }
        }
    }

    public final String c() throws Throwable {
        if (f326180e.length() > 0) {
            return f326180e;
        }
        String strQ = w6.q(d());
        kotlin.jvm.internal.o.d(strQ);
        f326180e = strQ;
        return strQ;
    }

    public final String d() {
        String string = r4.H("xupdate_repairer").getString("x_repairer_mockapkpath", "");
        String str = string != null ? string : "";
        if (str.length() > 0) {
            return str;
        }
        String sourceDir = a3.f181960a.getApplicationInfo().sourceDir;
        kotlin.jvm.internal.o.f(sourceDir, "sourceDir");
        return sourceDir;
    }

    public final int e(String cdnUrl) {
        kotlin.jvm.internal.o.g(cdnUrl, "cdnUrl");
        int i16 = r4.H("MMKV_NAME_XUPDATE_STATUS").getInt(g(cdnUrl), 0);
        m2.j("MicroMsg.XUpdate.XUpdateHelper", "getCurStatus: " + i16, null);
        return i16;
    }

    public final String f(String cdnUrl) throws IOException {
        kotlin.jvm.internal.o.g(cdnUrl, "cdnUrl");
        String string = r4.H("MMKV_NAME_FILE_NAME").getString(cdnUrl, null);
        if (string == null) {
            string = System.currentTimeMillis() + "_patch.apk";
            r4.H("MMKV_NAME_FILE_NAME").putString(cdnUrl, string);
        }
        kotlin.jvm.internal.o.d(string);
        r6 r6Var = new r6(f326178c.n(), string);
        if (!r6Var.m()) {
            r6Var.k();
        }
        String strO = r6Var.o();
        kotlin.jvm.internal.o.f(strO, "let(...)");
        return strO;
    }

    public final String g(String cdnUrl) {
        kotlin.jvm.internal.o.g(cdnUrl, "cdnUrl");
        String string = r4.H("MMKV_NAME_MEDIA_ID").getString(cdnUrl, null);
        if (string == null) {
            string = System.currentTimeMillis() + "_patch.apk";
            r4.H("MMKV_NAME_MEDIA_ID").putString(cdnUrl, string);
        }
        kotlin.jvm.internal.o.d(string);
        return string;
    }

    public final boolean h() {
        e0 e0Var = e0.f326186d;
        if (e0Var.l(e0Var.b().f396247g)) {
            return false;
        }
        try {
            String oldApkMd5 = e0Var.b().f396248h;
            kotlin.jvm.internal.o.f(oldApkMd5, "oldApkMd5");
            String strH0 = n0.h0(oldApkMd5, new ji5.k(0, 5));
            String strH02 = n0.h0(c(), new ji5.k(0, 5));
            m2.j("MicroMsg.XUpdate.XUpdateHelper", "hasUpdateVersion oldApkMd5=" + e0Var.b().f396247g + " baseMd5=" + f326176a.c(), null);
            return kotlin.jvm.internal.o.b(strH0, strH02);
        } catch (ArrayIndexOutOfBoundsException e16) {
            m2.n("MicroMsg.XUpdate.XUpdateHelper", e16, "hasUpdateVersion error:", new Object[0]);
            return false;
        } catch (Exception e17) {
            m2.n("MicroMsg.XUpdate.XUpdateHelper", e17, "hasUpdateVersion error:", new Object[0]);
            return false;
        }
    }

    public final void i(String cdnUrl, int i16) {
        kotlin.jvm.internal.o.g(cdnUrl, "cdnUrl");
        m2.j("MicroMsg.XUpdate.XUpdateHelper", "saveCurStatus: status", null);
        r4.H("MMKV_NAME_XUPDATE_STATUS").putInt(g(cdnUrl), i16);
    }

    public final void j(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        ma4.e eVar = (ma4.e) bv4.n0.c(ma4.e.class);
        e0 e0Var = e0.f326186d;
        boolean zAa = ((la4.o) eVar).aa(context, e0Var.b().f396247g);
        m2.j("MicroMsg.XUpdate.XUpdateHelper", "startXUpdate, checkAndShowInstallPatchDialogm success = %s, response.newApkMd5 = %s, ", Boolean.valueOf(zAa), e0Var.b().f396247g);
        if (zAa) {
            return;
        }
        if (e0Var.l(e0Var.b().f396247g)) {
            m2.e("MicroMsg.XUpdate.XUpdateHelper", "startXUpdate but ignore", null);
            return;
        }
        c96 c96VarB = e0Var.b();
        Intent intent = new Intent(context, (Class<?>) XUpdateDownloadUI.class);
        intent.putExtra("x_dialoginfo", c96VarB.toJSON().toString());
        intent.setFlags(268435456);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/updater/xlabupdater/XUpdateHelper", "startDownload", "(Landroid/content/Context;Lcom/tencent/mm/protocal/protobuf/TinkerInstallDialog;Ljava/lang/Class;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/updater/xlabupdater/XUpdateHelper", "startDownload", "(Landroid/content/Context;Lcom/tencent/mm/protocal/protobuf/TinkerInstallDialog;Ljava/lang/Class;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void k(final Context context, final c96 info) throws IOException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(info, "info");
        String cdnUrl = info.f396253p;
        kotlin.jvm.internal.o.f(cdnUrl, "cdnUrl");
        if (r4.H("MMKV_NAME_XUPDATE_MERGE_TRYTIME").getInt(cdnUrl, 0) >= 2) {
            m2.e("MicroMsg.XUpdate.XUpdateHelper", "tryMergeApk ignore, fail too many time", null);
            e0 e0Var = e0.f326186d;
            String newApkMd5 = info.f396247g;
            kotlin.jvm.internal.o.f(newApkMd5, "newApkMd5");
            e0Var.f(newApkMd5);
            return;
        }
        a1.f(new z(context));
        String cdnUrl2 = info.f396253p;
        kotlin.jvm.internal.o.f(cdnUrl2, "cdnUrl");
        if (e(cdnUrl2) == 3 && !f326179d) {
            String cdnUrl3 = info.f396253p;
            kotlin.jvm.internal.o.f(cdnUrl3, "cdnUrl");
            i(cdnUrl3, 2);
        }
        if (f326179d) {
            return;
        }
        String cdnUrl4 = info.f396253p;
        kotlin.jvm.internal.o.f(cdnUrl4, "cdnUrl");
        i(cdnUrl4, 3);
        f326179d = true;
        String cdnUrl5 = info.f396253p;
        kotlin.jvm.internal.o.f(cdnUrl5, "cdnUrl");
        final String strF = f(cdnUrl5);
        final b0 b0Var = new b0(info);
        AtomicBoolean atomicBoolean = fy2.a.f234070b;
        ((t0) t0.f344539d).g(new Runnable() { // from class: fy2.a$$a
            /* JADX WARN: Removed duplicated region for block: B:9:0x003b  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void run() throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 423
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: fy2.a$$a.run():void");
            }
        });
    }
}
