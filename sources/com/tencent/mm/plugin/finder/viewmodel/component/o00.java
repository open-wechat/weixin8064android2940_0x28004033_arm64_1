package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import wq4.ns0;
import wq4.oa2;

/* loaded from: classes2.dex */
public final class o00 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMActivity f127240d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o00(MMActivity mMActivity) {
        super(2);
        this.f127240d = mMActivity;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        oa2 req = (oa2) obj;
        ns0 ret = (ns0) obj2;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        MMActivity mMActivity = this.f127240d;
        tw4.u7.f(mMActivity, mMActivity.getString(R.string.f47943f62), n00.f127144a);
        dl2.t.f214868a.m(ph5.p0.f327427d, 2, "", true);
        return oh5.f0.f319900a;
    }
}
