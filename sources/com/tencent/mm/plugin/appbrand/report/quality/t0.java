package com.tencent.mm.plugin.appbrand.report.quality;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.appbrand.page.h7;
import java.util.concurrent.Executor;

/* loaded from: classes8.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h7 f83265d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b1 f83266e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f83267f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j0 f83268g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(h7 h7Var, b1 b1Var, h0 h0Var, j0 j0Var) {
        super(1);
        this.f83265d = h7Var;
        this.f83266e = b1Var;
        this.f83267f = h0Var;
        this.f83268g = j0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            (this.f83265d.T1().R ? (Executor) ((oh5.n) this.f83266e.f83073g).getValue() : (Executor) ((oh5.n) this.f83266e.f83074h).getValue()).execute(new s0(this.f83266e, this.f83265d, this.f83267f, bitmap, this.f83268g));
        }
        return oh5.f0.f319900a;
    }
}
