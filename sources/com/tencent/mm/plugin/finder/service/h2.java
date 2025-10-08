package com.tencent.mm.plugin.finder.service;

import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.wz0;

/* loaded from: classes2.dex */
public final class h2 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m2 f118623a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f118624b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f118625c;

    public h2(m2 m2Var, int i16, int i17) {
        this.f118623a = m2Var;
        this.f118624b = i16;
        this.f118625c = i17;
    }

    @Override // a65.a
    public Object call(Object obj) {
        FinderObject finderObject;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("FinderFeedDetailService", "preloadFeed cgiGetFeedCommentDetailWithFeedId errCode:" + fVar.f66521b + ", errType:" + fVar.f66520a, null);
        wz0 wz0Var = (wz0) fVar.f66523d;
        if (wz0Var != null && (finderObject = (FinderObject) wz0Var.getCustom(2)) != null) {
            this.f118623a.da(finderObject, this.f118624b, this.f118625c);
        }
        return oh5.f0.f319900a;
    }
}
