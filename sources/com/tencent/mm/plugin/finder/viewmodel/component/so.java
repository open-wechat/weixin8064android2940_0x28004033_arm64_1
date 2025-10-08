package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.view.TouchableLayout;

/* loaded from: classes2.dex */
public final class so extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderImmersiveImageUIC f127789d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public so(FinderImmersiveImageUIC finderImmersiveImageUIC) {
        super(0);
        this.f127789d = finderImmersiveImageUIC;
    }

    @Override // di5.a
    public Object invoke() {
        FinderImmersiveImageUIC finderImmersiveImageUIC = this.f127789d;
        TouchableLayout touchableLayout = finderImmersiveImageUIC.B3().f429289a;
        kotlin.jvm.internal.o.f(touchableLayout, "getRoot(...)");
        return new com.tencent.mm.plugin.finder.convert.dk(touchableLayout, finderImmersiveImageUIC.f125569i);
    }
}
