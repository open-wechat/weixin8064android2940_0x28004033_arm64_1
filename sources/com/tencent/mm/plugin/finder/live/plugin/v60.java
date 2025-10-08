package com.tencent.mm.plugin.finder.live.plugin;

import android.view.MotionEvent;

/* loaded from: classes3.dex */
public final class v60 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y60 f108646d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MotionEvent f108647e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v60(y60 y60Var, MotionEvent motionEvent) {
        super(0);
        this.f108646d = y60Var;
        this.f108647e = motionEvent;
    }

    @Override // di5.a
    public Object invoke() {
        y60 y60Var = this.f108646d;
        if (!y60Var.f109101z) {
            y60.z1(y60Var, null, this.f108647e, 1, null);
        }
        y60Var.v1();
        return oh5.f0.f319900a;
    }
}
