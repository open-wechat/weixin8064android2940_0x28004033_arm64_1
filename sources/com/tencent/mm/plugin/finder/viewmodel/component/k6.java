package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.ld0;

/* loaded from: classes2.dex */
public final class k6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wq4.sm f126872d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ld0 f126873e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f126874f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f126875g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f126876h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f126877i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k6(wq4.sm smVar, ld0 ld0Var, BaseFinderFeed baseFinderFeed, int i16, int i17, String str) {
        super(0);
        this.f126872d = smVar;
        this.f126873e = ld0Var;
        this.f126874f = baseFinderFeed;
        this.f126875g = i16;
        this.f126876h = i17;
        this.f126877i = str;
    }

    @Override // di5.a
    public Object invoke() {
        ld0 ld0Var = this.f126873e;
        Integer numValueOf = Integer.valueOf(ld0Var.getLikeFlag());
        wq4.sm smVar = this.f126872d;
        smVar.set(9, numValueOf);
        int likeCount = ld0Var.getLikeCount();
        if (likeCount < 0) {
            likeCount = 0;
        }
        smVar.set(8, Integer.valueOf(likeCount));
        com.tencent.mm.sdk.platformtools.m2.j("FinderBulletUIC", "likeBulletComment " + j42.w.e(this.f126874f, true) + " onLikeFail: errType = " + this.f126875g + ", errCode = " + this.f126876h + ", errMsg = " + this.f126877i + " like_flag:" + smVar.getInteger(9) + ", like_count:" + smVar.getInteger(8), null);
        return oh5.f0.f319900a;
    }
}
