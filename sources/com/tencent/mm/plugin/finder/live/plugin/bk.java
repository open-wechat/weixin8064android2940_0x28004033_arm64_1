package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;

/* loaded from: classes3.dex */
public final class bk extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rk f106112d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z52.h f106113e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bk(rk rkVar, z52.h hVar) {
        super(0);
        this.f106112d = rkVar;
        this.f106113e = hVar;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        rk rkVar = this.f106112d;
        y62.th thVar = (y62.th) rkVar.T0(y62.th.class);
        if (thVar != null) {
            thVar.W3(this.f106113e, rkVar.x1().f287143j);
        }
        return oh5.f0.f319900a;
    }
}
