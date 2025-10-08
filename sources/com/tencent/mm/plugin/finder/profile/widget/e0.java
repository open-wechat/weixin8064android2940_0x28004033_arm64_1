package com.tencent.mm.plugin.finder.profile.widget;

import com.tencent.mm.ui.vas.VASActivity;

/* loaded from: classes2.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ k0 f117682d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(k0 k0Var) {
        super(0);
        this.f117682d = k0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f117682d.f117741a.getIntent().getBooleanExtra(VASActivity.KEY_IS_FRAGMENT_MODE, false));
    }
}
