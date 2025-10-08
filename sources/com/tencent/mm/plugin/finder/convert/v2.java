package com.tencent.mm.plugin.finder.convert;

import android.widget.ImageView;
import com.tencent.mm.plugin.finder.view.FinderCommentAdVideoView;

/* loaded from: classes2.dex */
public final class v2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCommentAdVideoView f99056d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f99057e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f99058f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ sf2.y0 f99059g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2(FinderCommentAdVideoView finderCommentAdVideoView, ImageView imageView, c75.s0 s0Var, sf2.y0 y0Var) {
        super(0);
        this.f99056d = finderCommentAdVideoView;
        this.f99057e = imageView;
        this.f99058f = s0Var;
        this.f99059g = y0Var;
    }

    @Override // di5.a
    public Object invoke() {
        FinderCommentAdVideoView finderCommentAdVideoView = this.f99056d;
        finderCommentAdVideoView.setMute(true);
        finderCommentAdVideoView.setOnFirstFrameRendered(new s2(this.f99057e));
        c75.s0 s0Var = this.f99058f;
        sf2.y0 y0Var = this.f99059g;
        finderCommentAdVideoView.setOnVideoReplay(new t2(s0Var, y0Var));
        finderCommentAdVideoView.setOnProgressChange(new u2(new kotlin.jvm.internal.c0(), s0Var, y0Var));
        return oh5.f0.f319900a;
    }
}
