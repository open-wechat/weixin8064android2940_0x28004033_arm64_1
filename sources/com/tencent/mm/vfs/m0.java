package com.tencent.mm.vfs;

import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public abstract class m0 extends a implements p2 {
    @Override // com.tencent.mm.vfs.p2
    public final List A() {
        return H();
    }

    @Override // com.tencent.mm.vfs.q2
    public boolean B(String str) {
        q2 q2VarI = I(str, 1);
        return q2VarI != null && q2VarI.B(str);
    }

    @Override // com.tencent.mm.vfs.a
    public final long D(String str, q2 q2Var, String str2, boolean z16) {
        throw new AssertionError();
    }

    @Override // com.tencent.mm.vfs.a
    public final boolean E(String str, q2 q2Var, String str2) {
        throw new AssertionError();
    }

    @Override // com.tencent.mm.vfs.a
    public boolean F(String str, q2 q2Var, String str2) {
        throw new AssertionError();
    }

    public abstract List H();

    public abstract q2 I(String str, int i16);

    public Iterable J(String str, int i16) {
        return H();
    }

    public final boolean K(String str, boolean z16) {
        x1 x1VarM;
        String strH = e8.h(str);
        if (strH == null) {
            return false;
        }
        q2 q2VarI = I(strH, 2);
        while (z16 && (q2VarI instanceof m0)) {
            q2VarI = ((m0) q2VarI).I(strH, 2);
        }
        q2 q2VarI2 = I(strH, 1);
        while (z16 && (q2VarI2 instanceof m0)) {
            q2VarI2 = ((m0) q2VarI2).I(strH, 1);
        }
        if (q2VarI == q2VarI2 || q2VarI.B(strH) || (x1VarM = q2VarI2.m(strH)) == null || !x1VarM.f199922f) {
            return false;
        }
        return q2VarI.t(strH);
    }

    @Override // com.tencent.mm.vfs.q2
    public InputStream a(String str) throws FileNotFoundException {
        q2 q2VarI = I(str, 1);
        if (q2VarI != null) {
            return q2VarI.a(str);
        }
        throw new FileNotFoundException("Path not found on any filesystems: " + str);
    }

    @Override // com.tencent.mm.vfs.q2
    public OutputStream c(String str, boolean z16) throws FileNotFoundException {
        q2 q2VarI = I(str, z16 ? 3 : 2);
        if (q2VarI == null) {
            throw new FileNotFoundException("Path not found on any filesystems: " + str);
        }
        if (z16 || H().size() <= 1) {
            return q2VarI.c(str, z16);
        }
        try {
            return q2VarI.c(str, false);
        } catch (FileNotFoundException e16) {
            if (K(str, false)) {
                return q2VarI.c(str, false);
            }
            throw e16;
        }
    }

    @Override // com.tencent.mm.vfs.q2
    public boolean d(String str, boolean z16) {
        Iterator it = J(str, 5).iterator();
        boolean zD = false;
        while (it.hasNext()) {
            zD |= ((q2) it.next()).d(str, z16);
        }
        return zD;
    }

    @Override // com.tencent.mm.vfs.q2
    public boolean e(String str) {
        Iterator it = J(str, 5).iterator();
        boolean zE = false;
        while (it.hasNext()) {
            zE |= ((q2) it.next()).e(str);
        }
        return zE;
    }

    @Override // com.tencent.mm.vfs.q2
    public o2 g(String str) {
        q2 q2VarI = I(str, 0);
        if (q2VarI != null) {
            return q2VarI.g(str);
        }
        throw new RuntimeException("Cannot delegate path to filesystem: " + str);
    }

    @Override // com.tencent.mm.vfs.a, com.tencent.mm.vfs.q2
    public WritableByteChannel h(String str, boolean z16) throws FileNotFoundException {
        q2 q2VarI = I(str, z16 ? 3 : 2);
        if (q2VarI == null) {
            throw new FileNotFoundException("Path not found on any filesystems: " + str);
        }
        if (z16 || H().size() <= 1) {
            return q2VarI.h(str, z16);
        }
        try {
            return q2VarI.h(str, false);
        } catch (FileNotFoundException e16) {
            if (K(str, false)) {
                return q2VarI.h(str, false);
            }
            throw e16;
        }
    }

    @Override // com.tencent.mm.vfs.a, com.tencent.mm.vfs.q2
    public long i(String str, q2 q2Var, String str2, boolean z16) throws IOException {
        if (str.equals(str2) && equals(q2Var)) {
            throw new IOException("Copying within the same filesystem is not allowed: " + str + " -> " + this);
        }
        try {
            return super.i(str, q2Var, str2, z16);
        } catch (FileNotFoundException e16) {
            if (K(str, true)) {
                return super.i(str, q2Var, str2, z16);
            }
            throw e16;
        }
    }

    @Override // com.tencent.mm.vfs.q2
    public Iterable list(String str) {
        List listJ = e8.j(J(str, 4));
        int size = listJ.size();
        if (size == 1) {
            return ((q2) listJ.get(0)).list(str);
        }
        if (size == 0) {
            return null;
        }
        k0 k0Var = new k0(str);
        return new j65.e(new j65.b(listJ, k0Var), k0Var);
    }

    @Override // com.tencent.mm.vfs.q2
    public x1 m(String str) {
        q2 q2VarI = I(str, 1);
        if (q2VarI == null) {
            return null;
        }
        return q2VarI.m(str);
    }

    @Override // com.tencent.mm.vfs.q2
    public boolean o(String str, long j16) {
        q2 q2VarI = I(str, 3);
        return q2VarI != null && q2VarI.o(str, j16);
    }

    @Override // com.tencent.mm.vfs.q2
    public int p() {
        return I("", 0).p();
    }

    @Override // com.tencent.mm.vfs.a, com.tencent.mm.vfs.q2
    public void r(CancellationSignal cancellationSignal) {
        for (q2 q2Var : H()) {
            cancellationSignal.throwIfCanceled();
            q2Var.r(cancellationSignal);
        }
    }

    @Override // com.tencent.mm.vfs.q2
    public boolean t(String str) {
        q2 q2VarI = I(str, 2);
        return q2VarI != null && q2VarI.t(str);
    }

    @Override // com.tencent.mm.vfs.a, com.tencent.mm.vfs.q2
    public ReadableByteChannel u(String str) throws FileNotFoundException {
        q2 q2VarI = I(str, 1);
        if (q2VarI != null) {
            return q2VarI.u(str);
        }
        throw new FileNotFoundException("Path not found on any filesystems: " + str);
    }

    @Override // com.tencent.mm.vfs.a, com.tencent.mm.vfs.q2
    public boolean v(String str, q2 q2Var, String str2) throws IOException {
        if (str.equals(str2) && equals(q2Var)) {
            return false;
        }
        boolean zV = super.v(str, q2Var, str2);
        return (zV || !K(str, true)) ? zV : super.v(str, q2Var, str2);
    }

    @Override // com.tencent.mm.vfs.a, com.tencent.mm.vfs.q2
    public ParcelFileDescriptor w(String str, String str2) throws FileNotFoundException {
        q2 q2VarI = I(str, str2.contains("rw") ? 3 : str2.contains("w") ? 2 : 1);
        if (q2VarI != null) {
            return q2VarI.w(str, str2);
        }
        throw new FileNotFoundException("Path not found on any filesystems: " + str);
    }

    @Override // com.tencent.mm.vfs.q2
    public Iterable y(String str) {
        List listJ = e8.j(J(str, 4));
        int size = listJ.size();
        if (size == 1) {
            return ((q2) listJ.get(0)).y(str);
        }
        if (size == 0) {
            return null;
        }
        l0 l0Var = new l0(str);
        return new j65.e(new j65.b(listJ, l0Var), l0Var);
    }

    @Override // com.tencent.mm.vfs.q2
    public String z(String str, boolean z16) {
        q2 q2VarI = I(str, z16 ? 2 : 1);
        if (q2VarI == null) {
            return null;
        }
        return q2VarI.z(str, z16);
    }
}
