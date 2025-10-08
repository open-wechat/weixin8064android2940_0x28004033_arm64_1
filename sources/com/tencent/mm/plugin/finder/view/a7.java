package com.tencent.mm.plugin.finder.view;

import android.widget.ImageView;

/* loaded from: classes3.dex */
public final class a7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCommentFooter f123786d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f123787e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a7(FinderCommentFooter finderCommentFooter, boolean z16) {
        super(0);
        this.f123786d = finderCommentFooter;
        this.f123787e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        FinderCommentFooter finderCommentFooter = this.f123786d;
        ImageView switchSceneAvatar = finderCommentFooter.getSwitchSceneAvatar();
        boolean z16 = this.f123787e;
        FinderCommentFooter.z(z16, finderCommentFooter, switchSceneAvatar);
        FinderCommentFooter.A(z16, finderCommentFooter, finderCommentFooter.getSwitchSceneAvatar());
        return oh5.f0.f319900a;
    }
}
