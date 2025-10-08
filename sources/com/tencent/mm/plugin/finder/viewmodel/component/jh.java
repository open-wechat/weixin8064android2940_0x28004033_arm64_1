package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;

/* loaded from: classes2.dex */
public final class jh extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e32.c0 f126782d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f126783e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderThumbPlayerProxy f126784f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jh(e32.c0 c0Var, long j16, FinderThumbPlayerProxy finderThumbPlayerProxy) {
        super(0);
        this.f126782d = c0Var;
        this.f126783e = j16;
        this.f126784f = finderThumbPlayerProxy;
    }

    @Override // di5.a
    public Object invoke() {
        e32.c0 c0Var = this.f126782d;
        c0Var.getBulletManager().j(this.f126783e, this.f126784f.currentPlayState == 6);
        c0Var.setReuse(false);
        return oh5.f0.f319900a;
    }
}
