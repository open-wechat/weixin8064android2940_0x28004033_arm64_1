package com.tencent.mm.plugin.finder.feed.ui;

import wq4.ty0;

/* loaded from: classes7.dex */
public final class vm extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f104830d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f104831e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qp2.f f104832f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ OccupyFinderUI34 f104833g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vm(String str, String str2, qp2.f fVar, OccupyFinderUI34 occupyFinderUI34) {
        super(1);
        this.f104830d = str;
        this.f104831e = str2;
        this.f104832f = fVar;
        this.f104833g = occupyFinderUI34;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ty0 it = (ty0) obj;
        kotlin.jvm.internal.o.g(it, "it");
        com.tencent.mm.sdk.platformtools.m2.j("FinderGameBind", "appid: " + this.f104830d + ", openId: " + this.f104831e, null);
        this.f104832f.b();
        OccupyFinderUI34 occupyFinderUI34 = this.f104833g;
        occupyFinderUI34.finish();
        occupyFinderUI34.T6(0, null);
        return oh5.f0.f319900a;
    }
}
