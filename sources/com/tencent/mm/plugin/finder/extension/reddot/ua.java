package com.tencent.mm.plugin.finder.extension.reddot;

/* loaded from: classes9.dex */
public final class ua extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ht4.l0 f100166d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xa f100167e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ua(ht4.l0 l0Var, xa xaVar) {
        super(0);
        this.f100166d = l0Var;
        this.f100167e = xaVar;
    }

    @Override // di5.a
    public Object invoke() {
        xa xaVar = this.f100167e;
        try {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotFreqCtrlInfo", "[delete] ret=" + this.f100166d.delete((ht4.f0) xaVar, true, new String[0]) + ' ' + xaVar, null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.RedDotFreqCtrlInfo", e16.getMessage(), null);
        }
        return oh5.f0.f319900a;
    }
}
