package com.tencent.mm.plugin.finder.feed;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes2.dex */
public final class my extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f102668d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qy f102669e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ oh5.l f102670f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l75.a f102671g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.f f102672h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f102673i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f102674m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ List f102675n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ CopyOnWriteArrayList f102676o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public my(boolean z16, qy qyVar, oh5.l lVar, l75.a aVar, com.tencent.mm.plugin.finder.feed.model.f fVar, boolean z17, boolean z18, List list, CopyOnWriteArrayList copyOnWriteArrayList) {
        super(0);
        this.f102668d = z16;
        this.f102669e = qyVar;
        this.f102670f = lVar;
        this.f102671g = aVar;
        this.f102672h = fVar;
        this.f102673i = z17;
        this.f102674m = z18;
        this.f102675n = list;
        this.f102676o = copyOnWriteArrayList;
    }

    @Override // di5.a
    public Object invoke() {
        if (this.f102668d) {
            qy qyVar = this.f102669e;
            com.tencent.mm.sdk.platformtools.m2.j(qyVar.f103019f, "requestRefresh after request lbs suc,loc:" + this.f102670f, null);
            c75.n0 n0VarC0 = qyVar.f103015b.C0();
            this.f102669e.k(this.f102671g, this.f102672h, n0VarC0 != null ? n0VarC0.getItemCount() - n0VarC0.X() : 0, this.f102673i, this.f102674m, this.f102675n, this.f102676o);
        } else {
            qy.g(this.f102669e, "requestLbsFail", -3, ay.f100440e, sf2.h5.f355389e, 0L, 16, null);
        }
        return oh5.f0.f319900a;
    }
}
