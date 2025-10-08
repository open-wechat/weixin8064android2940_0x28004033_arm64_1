package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class fs extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ js f100902d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fs(js jsVar) {
        super(0);
        this.f100902d = jsVar;
    }

    @Override // di5.a
    public Object invoke() {
        js jsVar = this.f100902d;
        if (!jsVar.f101265n) {
            jsVar.f101265n = true;
            ah0.v.K("LbsPresenter_requestLbs", true, new es(jsVar));
        }
        return oh5.f0.f319900a;
    }
}
