package com.tencent.mm.plugin.appbrand.pip;

import android.graphics.Point;

/* loaded from: classes8.dex */
public final class w0 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x0 f82466d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Point f82467e;

    public w0(x0 x0Var, Point point) {
        this.f82466d = x0Var;
        this.f82467e = point;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        this.f82466d.f82470b = this.f82467e;
    }
}
