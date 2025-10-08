package com.tencent.mm.sdk.platformtools;

import java.io.OutputStream;

/* loaded from: classes6.dex */
public class a7 extends c7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ OutputStream[] f181974a;

    public a7(OutputStream[] outputStreamArr) {
        this.f181974a = outputStreamArr;
    }

    @Override // com.tencent.mm.sdk.platformtools.c7
    public void a(e7 e7Var) {
        super.a(e7Var);
        this.f181974a[0] = null;
    }

    @Override // com.tencent.mm.sdk.platformtools.c7
    public void b(e7 e7Var) {
        OutputStream outputStreamB = e7Var.b();
        OutputStream[] outputStreamArr = this.f181974a;
        outputStreamArr[0] = outputStreamB;
        if (outputStreamArr[0] == null) {
            a(e7Var);
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.c7
    public boolean c() {
        return false;
    }
}
