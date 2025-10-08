package com.unionpay;

import com.unionpay.utils.UPUtils;

/* loaded from: classes11.dex */
public final class s implements a0 {

    /* renamed from: a */
    public final /* synthetic */ UPPayWapActivity f204695a;

    public s(UPPayWapActivity uPPayWapActivity) {
        this.f204695a = uPPayWapActivity;
    }

    @Override // com.unionpay.a0
    public final void a(String str, b0 b0Var) {
        String strA = UPUtils.a(this.f204695a, str);
        if (b0Var != null) {
            ((y) b0Var).a(UPPayWapActivity.E6("0", oa.b.SUCCESS, strA));
        }
    }
}
