package ae3;

import com.tencent.cso.CsoLoader;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;

/* loaded from: classes.dex */
public final class r {
    public r(kotlin.jvm.internal.i iVar) {
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String a(java.lang.String r9) throws java.lang.Throwable {
        /*
            r8 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 0
            r2 = 1
            if (r9 == 0) goto L12
            int r3 = r9.length()
            if (r3 != 0) goto L10
            goto L12
        L10:
            r3 = r1
            goto L13
        L12:
            r3 = r2
        L13:
            java.lang.String r4 = "toString(...)"
            if (r3 == 0) goto L1f
            java.lang.String r9 = r0.toString()
            kotlin.jvm.internal.o.f(r9, r4)
            return r9
        L1f:
            com.tencent.mm.vfs.r6 r3 = new com.tencent.mm.vfs.r6
            com.tencent.mm.vfs.z7 r9 = com.tencent.mm.vfs.z7.a(r9)
            r3.<init>(r9)
            boolean r9 = r3.w()
            if (r9 == 0) goto Lac
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r5 = "[doGetFileDirectoryMd5] folderName\uff1a"
            r9.<init>(r5)
            java.lang.String r5 = r3.getName()
            r9.append(r5)
            java.lang.String r9 = r9.toString()
            java.lang.String r5 = "MicroMsg.PalmPrintSdkManager"
            r6 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r5, r9, r6)
            com.tencent.mm.vfs.r6[] r9 = r3.E()
            if (r9 == 0) goto L54
            int r3 = r9.length
            if (r3 != 0) goto L51
            r3 = r2
            goto L52
        L51:
            r3 = r1
        L52:
            if (r3 == 0) goto L55
        L54:
            r1 = r2
        L55:
            if (r1 != 0) goto Lac
            java.util.Iterator r9 = kotlin.jvm.internal.c.a(r9)
        L5b:
            r1 = r9
            kotlin.jvm.internal.b r1 = (kotlin.jvm.internal.b) r1
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Lac
            java.lang.Object r1 = r1.next()
            com.tencent.mm.vfs.r6 r1 = (com.tencent.mm.vfs.r6) r1
            boolean r2 = r1.x()
            if (r2 == 0) goto L9a
            java.lang.String r2 = r1.t()
            java.lang.String r2 = com.tencent.mm.vfs.w6.q(r2)
            r0.append(r2)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r7 = "[doGetFileDirectoryMd5] fileNmae\uff1a"
            r3.<init>(r7)
            java.lang.String r1 = r1.getName()
            r3.append(r1)
            java.lang.String r1 = "\uff0c md5\uff1a"
            r3.append(r1)
            r3.append(r2)
            java.lang.String r1 = r3.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r5, r1, r6)
            goto L5b
        L9a:
            boolean r2 = r1.w()
            if (r2 == 0) goto L5b
            java.lang.String r1 = r1.t()
            java.lang.String r1 = r8.a(r1)
            r0.append(r1)
            goto L5b
        Lac:
            java.lang.String r9 = r0.toString()
            kotlin.jvm.internal.o.f(r9, r4)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: ae3.r.a(java.lang.String):java.lang.String");
    }

    public final String b() {
        return s.f2736c + "sdk";
    }

    public final String c() {
        return b() + "/PalmRegister/models/";
    }

    public final String d() {
        return b() + "/PalmRegister/libs/arm64-v8a/libYTBizPalmRegister.so";
    }

    public final synchronized void e() {
        if (s.f2737d) {
            m2.j("MicroMsg.PalmPrintSdkManager", "[tryLoadPalmLibrary] has load sdk", null);
        } else {
            if (z.f182626k) {
                m2.j("MicroMsg.PalmPrintSdkManager", "[tryLoadPalmLibrary] load sdk arm64 : " + d(), null);
                CsoLoader.g(d());
            } else {
                m2.e("MicroMsg.PalmPrintSdkManager", "[tryLoadPalmLibrary] is 32, not support!", null);
            }
            s.f2737d = true;
        }
    }
}
