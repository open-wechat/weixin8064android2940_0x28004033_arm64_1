package b43;

import com.tencent.mm.plugin.appbrand.appstorage.i1;
import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.plugin.magicbrush.j4;
import com.tencent.mm.plugin.magicbrush.t6;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.w6;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* loaded from: classes6.dex */
public abstract class r0 {
    /* JADX WARN: Removed duplicated region for block: B:97:0x009f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean a(java.lang.String r9, java.lang.String r10) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "close file error: "
            java.lang.String r1 = "dump file error: "
            java.lang.String r2 = "dumpFileName"
            kotlin.jvm.internal.o.g(r9, r2)
            java.lang.String r2 = "content"
            kotlin.jvm.internal.o.g(r10, r2)
            boolean r2 = eo.i.b()
            r3 = 0
            java.lang.String r4 = "MicroMsg.MagicBaseUtil"
            r5 = 0
            if (r2 != 0) goto L1e
            java.lang.String r9 = "dumpToFile error, SDCard is unavailable."
            com.tencent.mm.sdk.platformtools.m2.e(r4, r9, r5)
            return r3
        L1e:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L74
            r2.<init>()     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L74
            java.lang.String r6 = vj0.b.D()     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L74
            r2.append(r6)     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L74
            java.lang.String r6 = "appbrand/trace/"
            r2.append(r6)     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L74
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L74
            com.tencent.mm.vfs.r6 r6 = new com.tencent.mm.vfs.r6     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L74
            r6.<init>(r2)     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L74
            boolean r7 = r6.m()     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L74
            if (r7 != 0) goto L44
            r6.H()     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L74
            com.tencent.mm.vfs.w6.u(r2)     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L74
        L44:
            com.tencent.mm.vfs.r6 r2 = new com.tencent.mm.vfs.r6     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L74
            r2.<init>(r6, r9)     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L74
            com.tencent.mm.vfs.a7 r9 = new com.tencent.mm.vfs.a7     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L74
            r9.<init>(r2, r3)     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L74
            r9.write(r10)     // Catch: java.lang.Throwable -> L67 java.lang.Exception -> L6c
            r9.close()     // Catch: java.lang.Exception -> L55
            goto L65
        L55:
            r9 = move-exception
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>(r0)
            r10.append(r9)
            java.lang.String r9 = r10.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r4, r9, r5)
        L65:
            r3 = 1
            goto L9b
        L67:
            r10 = move-exception
            r8 = r10
            r10 = r9
            r9 = r8
            goto L9d
        L6c:
            r10 = move-exception
            r8 = r10
            r10 = r9
            r9 = r8
            goto L76
        L71:
            r9 = move-exception
            r10 = r5
            goto L9d
        L74:
            r9 = move-exception
            r10 = r5
        L76:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L9c
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L9c
            r2.append(r9)     // Catch: java.lang.Throwable -> L9c
            java.lang.String r9 = r2.toString()     // Catch: java.lang.Throwable -> L9c
            com.tencent.mm.sdk.platformtools.m2.e(r4, r9, r5)     // Catch: java.lang.Throwable -> L9c
            if (r10 == 0) goto L9b
            r10.close()     // Catch: java.lang.Exception -> L8b
            goto L9b
        L8b:
            r9 = move-exception
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>(r0)
            r10.append(r9)
            java.lang.String r9 = r10.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r4, r9, r5)
        L9b:
            return r3
        L9c:
            r9 = move-exception
        L9d:
            if (r10 == 0) goto Lb3
            r10.close()     // Catch: java.lang.Exception -> La3
            goto Lb3
        La3:
            r10 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r0)
            r1.append(r10)
            java.lang.String r10 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r4, r10, r5)
        Lb3:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: b43.r0.a(java.lang.String, java.lang.String):boolean");
    }

    public static final String b(l23.a aVar, String pkgId) {
        StringBuilder sb6 = new StringBuilder();
        ((t6) ((j4) bv4.n0.c(j4.class))).getClass();
        kotlin.jvm.internal.o.g(pkgId, "pkgId");
        String str = w6.i(q7.b("magicAssets"), true) + "/" + pkgId;
        m2.j("MicroMsg.MagicPkgPath", "getMagicAssetsPkgPath path:%s", str);
        kotlin.jvm.internal.o.f(str, "getMagicAssetsPkgPath(...)");
        sb6.append(str);
        sb6.append(File.separator);
        return sb6.toString();
    }

    public static final String c(l23.a aVar, String str) {
        return b(aVar, str) + str + '@' + aVar.f295314c;
    }

    public static final String d(t1 t1Var, String str) {
        kotlin.jvm.internal.o.g(t1Var, "<this>");
        zc1.e0 e0Var = new zc1.e0();
        i1 file = t1Var.readFile(str, e0Var);
        kotlin.jvm.internal.o.f(file, "readFile(...)");
        if (file != i1.OK) {
            m2.e("MicroMsg.MagicBaseUtil", "no file found", null);
            return "";
        }
        byte[] bArrA = zc1.h.a((ByteBuffer) e0Var.f443487a);
        kotlin.jvm.internal.o.f(bArrA, "arrayOfByteBuffer(...)");
        Charset UTF_8 = StandardCharsets.UTF_8;
        kotlin.jvm.internal.o.f(UTF_8, "UTF_8");
        return new String(bArrA, UTF_8);
    }
}
