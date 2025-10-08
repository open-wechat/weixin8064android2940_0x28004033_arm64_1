package com.tencent.mm.plugin.finder.live.view;

import com.tencent.mm.ui.widget.MMRoundCornerImageView;

/* loaded from: classes.dex */
public final class f9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f109943d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMRoundCornerImageView f109944e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f9(String str, MMRoundCornerImageView mMRoundCornerImageView) {
        super(0);
        this.f109943d = str;
        this.f109944e = mMRoundCornerImageView;
    }

    @Override // di5.a
    public Object invoke() {
        ah0.v.V(new e9(this.f109944e, com.tencent.mm.sdk.platformtools.x.G(this.f109943d)));
        return oh5.f0.f319900a;
    }
}
