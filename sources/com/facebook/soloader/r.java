package com.facebook.soloader;

import java.io.IOException;
import java.util.zip.ZipFile;

/* loaded from: classes11.dex */
public abstract class r extends l0 {

    /* renamed from: d */
    public p[] f25684d;

    /* renamed from: e */
    public final ZipFile f25685e;

    /* renamed from: f */
    public final m0 f25686f;

    /* renamed from: g */
    public final /* synthetic */ s f25687g;

    public r(s sVar, m0 m0Var) {
        this.f25687g = sVar;
        this.f25685e = new ZipFile(sVar.f25688f);
        this.f25686f = m0Var;
    }

    @Override // com.facebook.soloader.l0
    public final h0 a() {
        return new h0(c());
    }

    @Override // com.facebook.soloader.l0
    public final j0 b() {
        return new q(this, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.facebook.soloader.p[] c() {
        /*
            Method dump skipped, instructions count: 284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.r.c():com.facebook.soloader.p[]");
    }

    @Override // com.facebook.soloader.l0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f25685e.close();
    }
}
