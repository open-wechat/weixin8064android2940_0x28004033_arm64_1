package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class gf extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vf f106743d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qb2.fd f106744e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gf(vf vfVar, qb2.fd fdVar) {
        super(0);
        this.f106743d = vfVar;
        this.f106744e = fdVar;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveCommentPlugin", "#showStickTopTitleMsg contentTv unFoldListener click", null);
        vf.u1(this.f106743d, this.f106744e);
        return oh5.f0.f319900a;
    }
}
