package com.tencent.mm.plugin.finder.live.widget;

import android.content.res.Resources;
import com.tencent.mm.ui.widget.MMSwitchBtn;

/* loaded from: classes3.dex */
public final class q6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v6 f112896d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q6(v6 v6Var) {
        super(0);
        this.f112896d = v6Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        v6 v6Var = this.f112896d;
        ((zd2.e6) v6Var.H.a(zd2.e6.class)).f443754i.postValue(Boolean.TRUE);
        MMSwitchBtn mMSwitchBtn = v6Var.P;
        if (mMSwitchBtn != null) {
            mMSwitchBtn.setCheck(true);
        }
        p7 p7Var = v6Var.f113400s1;
        if (p7Var != null) {
            d0.J(p7Var, v6Var, false, 0, 6, null);
        }
        return oh5.f0.f319900a;
    }
}
