package com.tencent.mm.plugin.finder.live.viewmodel;

import com.tencent.mm.ui.widget.MMSwitchBtn;

/* loaded from: classes3.dex */
public final class x7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z7 f111058d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a8 f111059e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f111060f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MMSwitchBtn f111061g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x7(z7 z7Var, a8 a8Var, boolean z16, MMSwitchBtn mMSwitchBtn) {
        super(1);
        this.f111058d = z7Var;
        this.f111059e = a8Var;
        this.f111060f = z16;
        this.f111061g = mMSwitchBtn;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (zBooleanValue) {
            this.f111058d.f111103e.invoke(this.f111059e, Boolean.valueOf(this.f111060f));
        }
        this.f111061g.setCheck(zBooleanValue);
        return oh5.f0.f319900a;
    }
}
