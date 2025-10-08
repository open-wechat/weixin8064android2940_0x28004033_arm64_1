package com.tencent.mm.plugin.finder.live.widget;

import wq4.d21;

/* loaded from: classes3.dex */
public final class ln implements rb2.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ mn f112431a;

    public ln(mn mnVar) {
        this.f112431a = mnVar;
    }

    @Override // rb2.f0
    public void a(int i16, int i17, String str, d21 resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicRecommAnchorsCardPanelWidget", "doGetMicCandidateList resp.contacts:" + resp.getList(1).size(), null);
        mn mnVar = this.f112431a;
        mnVar.f112525s.clear();
        if (resp.getList(1) != null) {
            mnVar.f112525s.addAll(resp.getList(1));
            ah0.v.V(new kn(mnVar));
        }
    }
}
