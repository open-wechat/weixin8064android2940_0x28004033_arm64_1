package com.tencent.mm.vfs;

import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public abstract class o8 extends a implements p2 {

    /* renamed from: e, reason: collision with root package name */
    public final q2 f199804e;

    public o8(q2 q2Var) {
        this.f199804e = q2Var;
    }

    @Override // com.tencent.mm.vfs.p2
    public List A() {
        return Collections.singletonList(this.f199804e);
    }

    @Override // com.tencent.mm.vfs.q2
    public boolean B(String str) {
        return this.f199804e.B(str);
    }

    @Override // com.tencent.mm.vfs.a
    public long D(String str, q2 q2Var, String str2, boolean z16) {
        return this.f199804e.i(str, q2Var, str2, z16);
    }

    @Override // com.tencent.mm.vfs.a
    public boolean E(String str, q2 q2Var, String str2) throws IOException {
        q2 q2VarP = e8.p(this.f199804e, str, 2);
        q2 q2VarP2 = e8.p(q2Var, str2, 1);
        if (q2VarP == null || q2VarP2 == null) {
            throw new IOException("Cannot resolve delegate filesystem.");
        }
        return q2VarP instanceof a ? ((a) q2VarP).E(str, q2VarP2, str2) : q2VarP.v(str, q2VarP2, str2);
    }

    @Override // com.tencent.mm.vfs.a
    public boolean F(String str, q2 q2Var, String str2) {
        q2 q2VarP = e8.p(this.f199804e, str2, 2);
        q2 q2VarP2 = e8.p(q2Var, str, 1);
        if (q2VarP2 == null || q2VarP == null) {
            return false;
        }
        if (q2VarP instanceof a) {
            return ((a) q2VarP).F(str, q2VarP2, str2);
        }
        return true;
    }

    @Override // com.tencent.mm.vfs.q2
    public InputStream a(String str) {
        return this.f199804e.a(str);
    }

    @Override // com.tencent.mm.vfs.q2
    public OutputStream c(String str, boolean z16) {
        return this.f199804e.c(str, z16);
    }

    @Override // com.tencent.mm.vfs.q2
    public boolean d(String str, boolean z16) {
        return this.f199804e.d(str, z16);
    }

    @Override // com.tencent.mm.vfs.q2
    public boolean e(String str) {
        return this.f199804e.e(str);
    }

    @Override // com.tencent.mm.vfs.q2
    public o2 g(String str) {
        return this.f199804e.g(str);
    }

    @Override // com.tencent.mm.vfs.a, com.tencent.mm.vfs.q2
    public WritableByteChannel h(String str, boolean z16) {
        return this.f199804e.h(str, z16);
    }

    @Override // com.tencent.mm.vfs.q2
    public Iterable list(String str) {
        return this.f199804e.list(str);
    }

    @Override // com.tencent.mm.vfs.q2
    public x1 m(String str) {
        return this.f199804e.m(str);
    }

    @Override // com.tencent.mm.vfs.q2
    public boolean o(String str, long j16) {
        return this.f199804e.o(str, j16);
    }

    @Override // com.tencent.mm.vfs.q2
    public int p() {
        return this.f199804e.p();
    }

    @Override // com.tencent.mm.vfs.a, com.tencent.mm.vfs.q2
    public void r(CancellationSignal cancellationSignal) {
        this.f199804e.r(cancellationSignal);
    }

    @Override // com.tencent.mm.vfs.q2
    public boolean t(String str) {
        return this.f199804e.t(str);
    }

    @Override // com.tencent.mm.vfs.a, com.tencent.mm.vfs.q2
    public ReadableByteChannel u(String str) {
        return this.f199804e.u(str);
    }

    @Override // com.tencent.mm.vfs.a, com.tencent.mm.vfs.q2
    public ParcelFileDescriptor w(String str, String str2) {
        return this.f199804e.w(str, str2);
    }

    @Override // com.tencent.mm.vfs.q2
    public Iterable y(String str) {
        return this.f199804e.y(str);
    }

    @Override // com.tencent.mm.vfs.q2
    public String z(String str, boolean z16) {
        return this.f199804e.z(str, z16);
    }

    public o8(q2 q2Var, FileSystem fileSystem, Map map) {
        super(fileSystem, map);
        this.f199804e = q2Var;
    }
}
