package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class bk extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zk f100528d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bk(zk zkVar) {
        super(0);
        this.f100528d = zkVar;
    }

    @Override // di5.a
    public Object invoke() {
        zk zkVar = this.f100528d;
        zkVar.e().f101566d = zkVar.f105450v;
        zkVar.e().d(zkVar.f105452x);
        zkVar.e().requestRefresh();
        zkVar.g().g(true);
        return oh5.f0.f319900a;
    }
}
