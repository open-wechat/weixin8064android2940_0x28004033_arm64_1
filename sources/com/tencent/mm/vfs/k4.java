package com.tencent.mm.vfs;

import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;

/* loaded from: classes8.dex */
public abstract class k4 implements q2 {
    @Override // com.tencent.mm.vfs.q2
    public boolean B(String str) {
        return false;
    }

    @Override // com.tencent.mm.vfs.q2
    public InputStream a(String str) throws FileNotFoundException {
        throw new FileNotFoundException("Path '" + str + "' not found on NullFileSystem");
    }

    @Override // com.tencent.mm.vfs.q2
    public OutputStream c(String str, boolean z16) throws FileNotFoundException {
        throw new FileNotFoundException("Path '" + str + "' not found on NullFileSystem");
    }

    @Override // com.tencent.mm.vfs.q2
    public boolean d(String str, boolean z16) {
        return false;
    }

    @Override // com.tencent.mm.vfs.q2
    public boolean e(String str) {
        return false;
    }

    @Override // com.tencent.mm.vfs.q2
    public o2 g(String str) {
        return null;
    }

    @Override // com.tencent.mm.vfs.q2
    public WritableByteChannel h(String str, boolean z16) throws FileNotFoundException {
        throw new FileNotFoundException("Path '" + str + "' not found on NullFileSystem");
    }

    @Override // com.tencent.mm.vfs.q2
    public long i(String str, q2 q2Var, String str2, boolean z16) throws FileNotFoundException {
        throw new FileNotFoundException("Path '" + str + "' not found on NullFileSystem");
    }

    @Override // com.tencent.mm.vfs.q2
    public Iterable list(String str) {
        return null;
    }

    @Override // com.tencent.mm.vfs.q2
    public x1 m(String str) {
        return null;
    }

    @Override // com.tencent.mm.vfs.q2
    public boolean o(String str, long j16) {
        return false;
    }

    @Override // com.tencent.mm.vfs.q2
    public int p() {
        return 28;
    }

    @Override // com.tencent.mm.vfs.q2
    public void r(CancellationSignal cancellationSignal) {
    }

    @Override // com.tencent.mm.vfs.q2
    public boolean t(String str) {
        return false;
    }

    @Override // com.tencent.mm.vfs.q2
    public ReadableByteChannel u(String str) throws FileNotFoundException {
        throw new FileNotFoundException("Path '" + str + "' not found on NullFileSystem");
    }

    @Override // com.tencent.mm.vfs.q2
    public boolean v(String str, q2 q2Var, String str2) {
        return false;
    }

    @Override // com.tencent.mm.vfs.q2
    public ParcelFileDescriptor w(String str, String str2) throws FileNotFoundException {
        throw new FileNotFoundException("Path '" + str + "' not found on NullFileSystem");
    }

    @Override // com.tencent.mm.vfs.q2
    public Iterable y(String str) {
        return null;
    }

    @Override // com.tencent.mm.vfs.q2
    public String z(String str, boolean z16) {
        return null;
    }
}
