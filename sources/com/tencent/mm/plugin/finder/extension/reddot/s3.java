package com.tencent.mm.plugin.finder.extension.reddot;

/* loaded from: classes9.dex */
public final class s3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r4 f100118d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s3(r4 r4Var) {
        super(0);
        this.f100118d = r4Var;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotFreqCtrlInfoStorage", "deleteAll result=" + this.f100118d.f100025b.f100266d.delete("FinderRedDotFreqControl", "", null), null);
        return oh5.f0.f319900a;
    }
}
