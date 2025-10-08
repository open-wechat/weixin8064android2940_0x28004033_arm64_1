package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;

/* loaded from: classes2.dex */
public final class i90 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xm2.o9 f126630d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderVideoRecycler f126631e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f126632f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f126633g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i90(xm2.o9 o9Var, FinderVideoRecycler finderVideoRecycler, long j16, String str) {
        super(0);
        this.f126630d = o9Var;
        this.f126631e = finderVideoRecycler;
        this.f126632f = j16;
        this.f126633g = str;
    }

    @Override // di5.a
    public Object invoke() {
        xm2.o9 o9Var = this.f126630d;
        if (o9Var instanceof FinderThumbPlayerProxy) {
            ((FinderThumbPlayerProxy) o9Var).setOnPlayerStopListener(new g90(this.f126631e, o9Var, this.f126632f, this.f126633g));
            this.f126630d.c();
        } else {
            o9Var.c();
            FinderVideoRecycler finderVideoRecycler = this.f126631e;
            finderVideoRecycler.f125666h.post(new h90(finderVideoRecycler, this.f126630d, this.f126632f, this.f126633g));
        }
        return oh5.f0.f319900a;
    }
}
