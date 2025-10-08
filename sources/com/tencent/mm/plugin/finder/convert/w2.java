package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.view.FinderCommentAdVideoView;
import com.tencent.mm.plugin.mmplayer.player.view.MMVideoFrameLayout;

/* loaded from: classes2.dex */
public final class w2 extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ FinderCommentAdVideoView f99137a;

    /* renamed from: b */
    public final /* synthetic */ long f99138b;

    /* renamed from: c */
    public final /* synthetic */ c75.s0 f99139c;

    /* renamed from: d */
    public final /* synthetic */ sf2.y0 f99140d;

    public w2(FinderCommentAdVideoView finderCommentAdVideoView, long j16, c75.s0 s0Var, sf2.y0 y0Var) {
        this.f99137a = finderCommentAdVideoView;
        this.f99138b = j16;
        this.f99139c = s0Var;
        this.f99140d = y0Var;
    }

    @Override // s65.n0
    public boolean getAdditionalCondition(View target) {
        kotlin.jvm.internal.o.g(target, "target");
        Context context = target.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        com.tencent.mm.plugin.finder.viewmodel.component.xa xaVar = (com.tencent.mm.plugin.finder.viewmodel.component.xa) zVar.a((AppCompatActivity) context).e(com.tencent.mm.plugin.finder.viewmodel.component.xa.class);
        int iB3 = xaVar != null ? xaVar.B3() : -1;
        Context context2 = this.f99139c.f20431e;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        d05.z zVar2 = d05.z.f207384a;
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        androidx.lifecycle.c1 c1VarA = zVar2.a((AppCompatActivity) context2).a(fk2.r.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        return (iB3 == -1 || iB3 == 1) && ((fk2.r) c1VarA).f230575f;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        sf2.y0 y0Var = this.f99140d;
        c75.s0 s0Var = this.f99139c;
        FinderCommentAdVideoView finderCommentAdVideoView = this.f99137a;
        if (!z16) {
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(fk2.r.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            ((fk2.r) c1VarA).J3(y0Var.f355659d.field_feedId, y0Var);
            j63.o player = finderCommentAdVideoView.getPlayer();
            if (player != null ? player.isPlaying() : false) {
                finderCommentAdVideoView.q();
                return;
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderFeedCommentConvert", "onViewExposed: ad video view is not playing, do not pause", null);
                return;
            }
        }
        finderCommentAdVideoView.getMediaReporter().e(this.f99138b);
        Context context2 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        d05.z zVar2 = d05.z.f207384a;
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        androidx.lifecycle.c1 c1VarA2 = zVar2.a((AppCompatActivity) context2).a(fk2.r.class);
        kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
        ((fk2.r) c1VarA2).G3(y0Var.f355659d.field_feedId, y0Var);
        finderCommentAdVideoView.setMute(true);
        if (finderCommentAdVideoView.getPlayerState() == 6) {
            MMVideoFrameLayout.r(this.f99137a, null, 0L, 3, null);
        } else {
            finderCommentAdVideoView.curStartPlayTime = nt0.kc.c();
            finderCommentAdVideoView.getPlayer().a(true);
            MMVideoFrameLayout.r(this.f99137a, null, 0L, 3, null);
        }
        s0Var.f20434h = Boolean.TRUE;
    }
}
