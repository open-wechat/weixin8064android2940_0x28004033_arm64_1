package com.tencent.mm.feature.lite;

/* loaded from: classes12.dex */
public class o implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ p f63301d;

    public o(p pVar) {
        this.f63301d = pVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        i40.f0 f0Var = this.f63301d.f63303d;
        if (f0Var != null) {
            f0Var.fail();
        }
    }
}
