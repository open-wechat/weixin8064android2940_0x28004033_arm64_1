package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.view.FinderEmojiView;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;

/* loaded from: classes2.dex */
public final class y9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderEmojiView f128380d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ca f128381e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y9(FinderEmojiView finderEmojiView, ca caVar) {
        super(0);
        this.f128380d = finderEmojiView;
        this.f128381e = caVar;
    }

    @Override // di5.a
    public Object invoke() {
        this.f128380d.setAlpha(1.0f);
        ca caVar = this.f128381e;
        FinderCommentInfo finderCommentInfo = caVar.f125965i;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DescCommentContentUIC", "runNext showingCommentInfo=".concat(ah0.v.t(finderCommentInfo != null ? finderCommentInfo.getCommentId() : -1L)), null);
        ah0.v.B(caVar.Q3());
        caVar.Q3().run();
        return oh5.f0.f319900a;
    }
}
