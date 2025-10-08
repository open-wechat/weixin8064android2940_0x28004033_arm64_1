package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class dt extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ lt f100738d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dt(lt ltVar) {
        super(0);
        this.f100738d = ltVar;
    }

    @Override // di5.a
    public Object invoke() {
        lt ltVar = this.f100738d;
        if (!ltVar.f101458n) {
            ltVar.f101458n = true;
            ah0.v.K("LbsPresenter_requestLbs", true, new ct(ltVar));
        }
        return oh5.f0.f319900a;
    }
}
