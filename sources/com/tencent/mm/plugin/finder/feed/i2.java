package com.tencent.mm.plugin.finder.feed;

import android.content.res.Resources;
import com.tencent.mm.autogen.events.FinderTopicEvent;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class i2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hi2.v1 f101108d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l2 f101109e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(hi2.v1 v1Var, l2 l2Var) {
        super(0);
        this.f101108d = v1Var;
        this.f101109e = l2Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        hi2.u1 u1Var = (hi2.u1) this.f101108d;
        hi2.e1 e1Var = u1Var.f261891a;
        f22.b bVar = e1Var instanceof f22.b ? (f22.b) e1Var : null;
        l2 l2Var = this.f101109e;
        if (bVar != null) {
            b2 b2Var = l2Var.f102685f;
            kotlin.jvm.internal.o.e(b2Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.FinderCampaignFeedUIContract.TopicFeedViewCallback");
            q2 q2Var = (q2) b2Var;
            vr2 vr2Var = bVar.f225724k;
            int i16 = bVar.f261749g;
            String str = bVar.f261750h;
            long j16 = q2Var.f102928p;
            if (j16 == 0) {
                if (vr2Var != null) {
                    j16 = vr2Var.getLong(1);
                }
                q2Var.f102928p = j16;
            }
            if (q2Var.f102925m == 7 && q2Var.f102929q <= 2) {
                if (q2Var.e() instanceof l2) {
                    ((l2) q2Var.e()).f101392n.f101365a = vr2Var;
                }
                FinderTopicEvent finderTopicEvent = new FinderTopicEvent();
                int i17 = q2Var.f102925m;
                dl.nd ndVar = finderTopicEvent.f51680g;
                ndVar.f213661a = i17;
                ndVar.f213662b = i16;
                ndVar.f213663c = str;
                finderTopicEvent.e();
            }
        }
        hi2.e1 e1Var2 = u1Var.f261891a;
        kotlin.jvm.internal.o.e(e1Var2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.newloader.CgiLoaderData<com.tencent.mm.plugin.finder.model.RVFeed>");
        l2.c(l2Var, (hi2.a) e1Var2);
        return oh5.f0.f319900a;
    }
}
