package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes.dex */
public final class gc extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xc f126448d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderObject f126449e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f126450f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gc(xc xcVar, FinderObject finderObject, long j16) {
        super(0);
        this.f126448d = xcVar;
        this.f126449e = finderObject;
        this.f126450f = j16;
    }

    @Override // di5.a
    public Object invoke() {
        Activity context = this.f126448d.getContext();
        int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
        b4Var.f198353c = "start fetch feed:" + ah0.v.t(this.f126449e.getId()) + " comment:" + ah0.v.t(this.f126450f);
        b4Var.c();
        return oh5.f0.f319900a;
    }
}
