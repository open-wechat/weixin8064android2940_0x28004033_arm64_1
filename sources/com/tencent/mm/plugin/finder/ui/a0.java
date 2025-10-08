package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import wq4.na2;
import wq4.ns0;

/* loaded from: classes.dex */
public final class a0 implements pp2.xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMActivity f121182d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f121183e;

    public a0(MMActivity mMActivity, di5.l lVar) {
        this.f121182d = mMActivity;
        this.f121183e = lVar;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        na2 req = (na2) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        int integer = req.getInteger(0);
        di5.l lVar = this.f121183e;
        if (integer != 5) {
            lVar.invoke(Boolean.FALSE);
            return;
        }
        MMActivity mMActivity = this.f121182d;
        tw4.u7.h(mMActivity, mMActivity.getResources().getString(R.string.mao));
        lVar.invoke(Boolean.TRUE);
    }
}
