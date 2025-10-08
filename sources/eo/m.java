package eo;

import android.os.Environment;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.File;
import vn.v1;

/* loaded from: classes11.dex */
public abstract class m {

    /* renamed from: a */
    public static Boolean f222319a;

    public static File a() {
        vn.o oVar = v1.f384945m;
        return x8.K0(oVar.B) ? Environment.getDataDirectory() : new File(oVar.B);
    }

    public static File b() {
        vn.o oVar = v1.f384945m;
        return x8.K0(oVar.f384880z) ? Environment.getExternalStorageDirectory() : new File(oVar.f384880z);
    }

    public static String c() {
        vn.o oVar = v1.f384945m;
        return x8.K0(oVar.C) ? Environment.getExternalStorageState() : oVar.C;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x004c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean d() throws java.lang.Throwable {
        /*
            java.lang.Boolean r0 = eo.m.f222319a
            if (r0 != 0) goto L50
            r0 = 0
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L34
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L34
            java.io.File r3 = android.os.Environment.getRootDirectory()     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L34
            java.lang.String r4 = "build.prop"
            r2.<init>(r3, r4)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L34
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L34
            java.util.Properties r0 = new java.util.Properties     // Catch: java.lang.Exception -> L2d java.lang.Throwable -> L49
            r0.<init>()     // Catch: java.lang.Exception -> L2d java.lang.Throwable -> L49
            r0.load(r1)     // Catch: java.lang.Exception -> L2d java.lang.Throwable -> L49
            java.lang.String r2 = "ro.miui.ui.version.name"
            boolean r0 = r0.containsKey(r2)     // Catch: java.lang.Exception -> L2d java.lang.Throwable -> L49
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Exception -> L2d java.lang.Throwable -> L49
            eo.m.f222319a = r0     // Catch: java.lang.Exception -> L2d java.lang.Throwable -> L49
        L29:
            r1.close()     // Catch: java.lang.Exception -> L50
            goto L50
        L2d:
            r0 = move-exception
            goto L38
        L2f:
            r1 = move-exception
            r5 = r1
            r1 = r0
            r0 = r5
            goto L4a
        L34:
            r1 = move-exception
            r5 = r1
            r1 = r0
            r0 = r5
        L38:
            java.lang.String r2 = "MicroMsg.Environment"
            java.lang.String r3 = "** failed to fetch miui prop, assume we are not on miui. **"
            r4 = 0
            java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L49
            com.tencent.mm.sdk.platformtools.m2.n(r2, r0, r3, r4)     // Catch: java.lang.Throwable -> L49
            java.lang.Boolean r0 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L49
            eo.m.f222319a = r0     // Catch: java.lang.Throwable -> L49
            if (r1 == 0) goto L50
            goto L29
        L49:
            r0 = move-exception
        L4a:
            if (r1 == 0) goto L4f
            r1.close()     // Catch: java.lang.Exception -> L4f
        L4f:
            throw r0
        L50:
            java.lang.Boolean r0 = eo.m.f222319a
            boolean r0 = r0.booleanValue()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: eo.m.d():boolean");
    }

    public static boolean e() {
        return false;
    }
}
