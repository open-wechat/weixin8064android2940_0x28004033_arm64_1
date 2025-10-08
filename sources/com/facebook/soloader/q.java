package com.facebook.soloader;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes11.dex */
public final class q extends j0 {

    /* renamed from: d, reason: collision with root package name */
    public int f25682d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f25683e;

    public q(r rVar, o oVar) {
        this.f25683e = rVar;
    }

    @Override // com.facebook.soloader.j0
    public boolean a() {
        r rVar = this.f25683e;
        rVar.c();
        return this.f25682d < rVar.f25684d.length;
    }

    @Override // com.facebook.soloader.j0
    public i0 b() throws IOException {
        r rVar = this.f25683e;
        rVar.c();
        p[] pVarArr = rVar.f25684d;
        int i16 = this.f25682d;
        this.f25682d = i16 + 1;
        p pVar = pVarArr[i16];
        InputStream inputStream = rVar.f25685e.getInputStream(pVar.f25680f);
        try {
            return new k0(pVar, inputStream);
        } catch (Throwable th6) {
            if (inputStream != null) {
                inputStream.close();
            }
            throw th6;
        }
    }
}
