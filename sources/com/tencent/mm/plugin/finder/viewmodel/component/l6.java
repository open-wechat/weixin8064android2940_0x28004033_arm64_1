package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.ld0;

/* loaded from: classes2.dex */
public final class l6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wq4.sm f126982d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ld0 f126983e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f126984f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l6(wq4.sm smVar, ld0 ld0Var, BaseFinderFeed baseFinderFeed) {
        super(0);
        this.f126982d = smVar;
        this.f126983e = ld0Var;
        this.f126984f = baseFinderFeed;
    }

    @Override // di5.a
    public Object invoke() {
        ld0 ld0Var = this.f126983e;
        Integer numValueOf = Integer.valueOf(ld0Var.getLikeFlag());
        wq4.sm smVar = this.f126982d;
        smVar.set(9, numValueOf);
        int likeCount = ld0Var.getLikeCount();
        if (likeCount < 0) {
            likeCount = 0;
        }
        smVar.set(8, Integer.valueOf(likeCount));
        com.tencent.mm.sdk.platformtools.m2.j("FinderBulletUIC", "likeBulletComment " + j42.w.e(this.f126984f, true) + " onLikeSucceed:like_flag:" + smVar.getInteger(9) + ", like_count:" + smVar.getInteger(8), null);
        return oh5.f0.f319900a;
    }
}
