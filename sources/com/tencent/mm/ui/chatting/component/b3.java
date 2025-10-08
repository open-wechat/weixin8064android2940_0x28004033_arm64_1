package com.tencent.mm.ui.chatting.component;

import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.LinkedList;
import wq4.jp1;

/* loaded from: classes9.dex */
public final class b3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jp1 f187026d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f187027e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f187028f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j3 f187029g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f187030h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3(jp1 jp1Var, kotlin.jvm.internal.f0 f0Var, kotlin.jvm.internal.h0 h0Var, j3 j3Var, kotlin.jvm.internal.h0 h0Var2) {
        super(0);
        this.f187026d = jp1Var;
        this.f187027e = f0Var;
        this.f187028f = h0Var;
        this.f187029g = j3Var;
        this.f187030h = h0Var2;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.sdk.platformtools.m2.j("ChattingFinderLiveNotifyComponent", "onLiveFinish: update end ui, liveId=" + this.f187026d.getLong(0) + ", autoPlayIndex=" + this.f187027e.f292775d + ", feedId=" + ah0.v.t(((FinderObject) this.f187028f.f292782d).getId()), null);
        ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).getClass();
        v52.g2 g2Var = v52.g2.f378474a;
        v52.g2.f378475b.clear();
        ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).getClass();
        LinkedList linkedList = new LinkedList();
        linkedList.add(this.f187030h.f292782d);
        g2Var.a(linkedList);
        this.f187029g.k0(true);
        return oh5.f0.f319900a;
    }
}
