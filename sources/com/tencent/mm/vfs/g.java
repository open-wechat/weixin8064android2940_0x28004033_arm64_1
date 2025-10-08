package com.tencent.mm.vfs;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;
import java.util.Arrays;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public class g extends o8 {

    /* renamed from: f */
    public final int f199628f;

    /* renamed from: g */
    public final /* synthetic */ AccessLogFileSystem f199629g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(AccessLogFileSystem accessLogFileSystem, q2 q2Var, int i16, Map map) {
        super(q2Var, accessLogFileSystem, map);
        this.f199629g = accessLogFileSystem;
        this.f199628f = i16;
    }

    @Override // com.tencent.mm.vfs.o8, com.tencent.mm.vfs.q2
    public boolean B(String str) {
        boolean zB = super.B(str);
        H(4, zB, str);
        return zB;
    }

    @Override // com.tencent.mm.vfs.o8, com.tencent.mm.vfs.a
    public long D(String str, q2 q2Var, String str2, boolean z16) throws Throwable {
        boolean z17 = true;
        try {
            long jD = super.D(str, q2Var, str2, z16);
            I(256, true, str, q2Var, str2);
            return jD;
        } catch (Exception e16) {
            try {
                throw e16;
            } catch (Throwable th6) {
                th = th6;
                z17 = false;
                I(256, z17, str, q2Var, str2);
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            I(256, z17, str, q2Var, str2);
            throw th;
        }
    }

    @Override // com.tencent.mm.vfs.o8, com.tencent.mm.vfs.a
    public boolean E(String str, q2 q2Var, String str2) {
        try {
            boolean zE = super.E(str, q2Var, str2);
            I(512, zE, str, q2Var, str2);
            return zE;
        } catch (Throwable th6) {
            I(512, false, str, q2Var, str2);
            throw th6;
        }
    }

    @Override // com.tencent.mm.vfs.o8, com.tencent.mm.vfs.a
    public boolean F(String str, q2 q2Var, String str2) {
        boolean zF = super.F(str, q2Var, str2);
        I(1024, zF, str, q2Var, str2);
        return zF;
    }

    public void H(int i16, boolean z16, String str) {
        if ((this.f199628f & i16) != 0) {
            G(0, "op", Integer.valueOf(i16), "ok", Boolean.valueOf(z16), ConstantsKinda.INTENT_LITEAPP_PATH, str);
        }
    }

    public void I(int i16, boolean z16, String str, q2 q2Var, String str2) {
        if ((this.f199628f & i16) != 0) {
            G(0, "op", Integer.valueOf(i16), "ok", Boolean.valueOf(z16), ConstantsKinda.INTENT_LITEAPP_PATH, str, "targetFS", q2Var, "targetPath", str2);
        }
    }

    @Override // com.tencent.mm.vfs.o8, com.tencent.mm.vfs.q2
    public InputStream a(String str) throws Throwable {
        boolean z16;
        try {
            InputStream inputStreamA = super.a(str);
            H(1, true, str);
            return inputStreamA;
        } catch (Exception e16) {
            try {
                throw e16;
            } catch (Throwable th6) {
                th = th6;
                z16 = false;
                H(1, z16, str);
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            z16 = true;
            H(1, z16, str);
            throw th;
        }
    }

    @Override // com.tencent.mm.vfs.o8, com.tencent.mm.vfs.q2
    public OutputStream c(String str, boolean z16) throws Throwable {
        boolean z17 = true;
        try {
            OutputStream outputStreamC = super.c(str, z16);
            H(2, true, str);
            return outputStreamC;
        } catch (Exception e16) {
            try {
                throw e16;
            } catch (Throwable th6) {
                th = th6;
                z17 = false;
                H(2, z17, str);
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            H(2, z17, str);
            throw th;
        }
    }

    @Override // com.tencent.mm.vfs.o8, com.tencent.mm.vfs.q2
    public boolean d(String str, boolean z16) {
        boolean zD = super.d(str, z16);
        H(16, zD, str);
        return zD;
    }

    @Override // com.tencent.mm.vfs.o8, com.tencent.mm.vfs.q2
    public boolean e(String str) {
        boolean zE = super.e(str);
        H(16, zE, str);
        return zE;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f199804e.equals(gVar.f199804e) && this.f199628f == gVar.f199628f;
    }

    @Override // com.tencent.mm.vfs.o8, com.tencent.mm.vfs.a, com.tencent.mm.vfs.q2
    public WritableByteChannel h(String str, boolean z16) throws Throwable {
        boolean z17 = true;
        try {
            WritableByteChannel writableByteChannelH = super.h(str, z16);
            H(2, true, str);
            return writableByteChannelH;
        } catch (Exception e16) {
            try {
                throw e16;
            } catch (Throwable th6) {
                th = th6;
                z17 = false;
                H(2, z17, str);
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            H(2, z17, str);
            throw th;
        }
    }

    public int hashCode() {
        int iHashCode = g.class.hashCode();
        Object[] objArr = {this.f199804e, Integer.valueOf(this.f199628f)};
        Pattern pattern = e8.f199603a;
        return iHashCode ^ Arrays.deepHashCode(objArr);
    }

    @Override // com.tencent.mm.vfs.o8, com.tencent.mm.vfs.q2
    public Iterable list(String str) {
        Iterable list = super.list(str);
        H(32, list != null, str);
        return list;
    }

    @Override // com.tencent.mm.vfs.o8, com.tencent.mm.vfs.q2
    public x1 m(String str) {
        x1 x1VarM = super.m(str);
        H(8, x1VarM != null, str);
        return x1VarM;
    }

    @Override // com.tencent.mm.vfs.o8, com.tencent.mm.vfs.q2
    public boolean o(String str, long j16) {
        return super.o(str, j16);
    }

    @Override // com.tencent.mm.vfs.o8, com.tencent.mm.vfs.q2
    public boolean t(String str) {
        boolean zT = super.t(str);
        H(64, zT, str);
        return zT;
    }

    @Override // com.tencent.mm.vfs.a
    public String toString() {
        return String.format("log(%04x) <- %s", Integer.valueOf(this.f199628f), this.f199804e);
    }

    @Override // com.tencent.mm.vfs.o8, com.tencent.mm.vfs.a, com.tencent.mm.vfs.q2
    public ReadableByteChannel u(String str) throws Throwable {
        boolean z16;
        try {
            ReadableByteChannel readableByteChannelU = super.u(str);
            H(1, true, str);
            return readableByteChannelU;
        } catch (Exception e16) {
            try {
                throw e16;
            } catch (Throwable th6) {
                th = th6;
                z16 = false;
                H(1, z16, str);
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            z16 = true;
            H(1, z16, str);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0023  */
    @Override // com.tencent.mm.vfs.o8, com.tencent.mm.vfs.a, com.tencent.mm.vfs.q2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.os.ParcelFileDescriptor w(java.lang.String r6, java.lang.String r7) throws java.lang.Throwable {
        /*
            r5 = this;
            java.lang.String r0 = "w"
            r1 = 2
            r2 = 1
            android.os.ParcelFileDescriptor r3 = super.w(r6, r7)     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18
            boolean r7 = r7.contains(r0)
            if (r7 == 0) goto L10
            goto L11
        L10:
            r1 = r2
        L11:
            r5.H(r1, r2, r6)
            return r3
        L15:
            r3 = move-exception
            r4 = r2
            goto L1c
        L18:
            r3 = move-exception
            throw r3     // Catch: java.lang.Throwable -> L1a
        L1a:
            r3 = move-exception
            r4 = 0
        L1c:
            boolean r7 = r7.contains(r0)
            if (r7 == 0) goto L23
            goto L24
        L23:
            r1 = r2
        L24:
            r5.H(r1, r4, r6)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.vfs.g.w(java.lang.String, java.lang.String):android.os.ParcelFileDescriptor");
    }

    @Override // com.tencent.mm.vfs.q2
    public FileSystem x() {
        return this.f199629g;
    }

    @Override // com.tencent.mm.vfs.o8, com.tencent.mm.vfs.q2
    public Iterable y(String str) {
        Iterable iterableY = super.y(str);
        H(32, iterableY != null, str);
        return iterableY;
    }

    @Override // com.tencent.mm.vfs.o8, com.tencent.mm.vfs.q2
    public String z(String str, boolean z16) {
        String strZ = super.z(str, z16);
        boolean z17 = strZ != null;
        if ((this.f199628f & 128) != 0) {
            G(0, "op", 128, "ok", Boolean.valueOf(z17), ConstantsKinda.INTENT_LITEAPP_PATH, str, "forWrite", Boolean.valueOf(z16));
        }
        return strZ;
    }
}
