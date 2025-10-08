package com.tencent.mm.plugin.ball.ui;

import android.graphics.Point;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes13.dex */
public class z implements wh1.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ fi1.b f87957a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Point f87958b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ wh1.w f87959c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Point f87960d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f87961e;

    public z(fi1.b bVar, Point point, wh1.w wVar, Point point2, float f16) {
        this.f87957a = bVar;
        this.f87958b = point;
        this.f87959c = wVar;
        this.f87960d = point2;
        this.f87961e = f16;
    }

    public void a(boolean z16) {
        if (z16) {
            x3.h(new y(this));
        } else {
            m2.j("MicroMsg.FloatBallSwipeTransformationHelper", "doTransform, convertToTranslucent not complete", null);
            x3.h(new x(this));
        }
    }
}
