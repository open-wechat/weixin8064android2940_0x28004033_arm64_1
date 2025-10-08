package com.tencent.mm.plugin.finder.extension.reddot;

/* loaded from: classes3.dex */
public final class wa extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ht4.l0 f100193d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xa f100194e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f100195f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ xa f100196g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f100197h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wa(ht4.l0 l0Var, xa xaVar, String str, xa xaVar2, long j16) {
        super(0);
        this.f100193d = l0Var;
        this.f100194e = xaVar;
        this.f100195f = str;
        this.f100196g = xaVar2;
        this.f100197h = j16;
    }

    @Override // di5.a
    public Object invoke() {
        try {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotFreqCtrlInfo", this.f100195f + " [store] ret=" + this.f100193d.replace(this.f100194e) + ' ' + this.f100196g + " cost=" + (System.currentTimeMillis() - this.f100197h), null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.RedDotFreqCtrlInfo", e16.getMessage(), null);
        }
        return oh5.f0.f319900a;
    }
}
