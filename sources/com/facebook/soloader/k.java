package com.facebook.soloader;

import java.io.FileInputStream;
import java.io.IOException;

/* loaded from: classes11.dex */
public final class k extends j0 {

    /* renamed from: d */
    public int f25671d;

    /* renamed from: e */
    public final /* synthetic */ l f25672e;

    public k(l lVar, j jVar) {
        this.f25672e = lVar;
    }

    @Override // com.facebook.soloader.j0
    public boolean a() {
        return this.f25671d < this.f25672e.f25675d.length;
    }

    @Override // com.facebook.soloader.j0
    public i0 b() throws IOException {
        m[] mVarArr = this.f25672e.f25675d;
        int i16 = this.f25671d;
        this.f25671d = i16 + 1;
        m mVar = mVarArr[i16];
        FileInputStream fileInputStream = new FileInputStream(mVar.f25676f);
        try {
            return new k0(mVar, fileInputStream);
        } catch (Throwable th6) {
            fileInputStream.close();
            throw th6;
        }
    }
}
