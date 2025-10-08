package com.unionpay;

/* loaded from: classes11.dex */
public final class q implements a0 {

    /* renamed from: a */
    public final /* synthetic */ UPPayWapActivity f204693a;

    public q(UPPayWapActivity uPPayWapActivity) {
        this.f204693a = uPPayWapActivity;
    }

    @Override // com.unionpay.a0
    public final void a(String str, b0 b0Var) {
        String strA = a.a(this.f204693a, a.f204667d, null, "0", null, null);
        if (b0Var != null) {
            ((y) b0Var).a(UPPayWapActivity.E6("0", oa.b.SUCCESS, strA));
        }
    }
}
