package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.ui.widget.MMSwitchBtn;

/* loaded from: classes.dex */
public final class df extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMSwitchBtn f104185d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public df(MMSwitchBtn mMSwitchBtn) {
        super(1);
        this.f104185d = mMSwitchBtn;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f104185d.setCheck(!((Boolean) obj).booleanValue());
        return oh5.f0.f319900a;
    }
}
