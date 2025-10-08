package com.tencent.mm.plugin.sns.storage;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class n1 {

    /* renamed from: a, reason: collision with root package name */
    public final float f156340a;

    /* renamed from: b, reason: collision with root package name */
    public final m1 f156341b;

    /* renamed from: c, reason: collision with root package name */
    public final m1 f156342c;

    /* renamed from: d, reason: collision with root package name */
    public final m1 f156343d;

    /* renamed from: e, reason: collision with root package name */
    public final m1 f156344e;

    /* renamed from: f, reason: collision with root package name */
    public final m1 f156345f;

    public n1(float f16, m1 breakState, m1 stopState, m1 likeState, m1 commentState, m1 m1Var) {
        kotlin.jvm.internal.o.g(breakState, "breakState");
        kotlin.jvm.internal.o.g(stopState, "stopState");
        kotlin.jvm.internal.o.g(likeState, "likeState");
        kotlin.jvm.internal.o.g(commentState, "commentState");
        this.f156340a = f16;
        this.f156341b = breakState;
        this.f156342c = stopState;
        this.f156343d = likeState;
        this.f156344e = commentState;
        this.f156345f = m1Var;
    }

    public final m1 a() {
        SnsMethodCalculate.markStartTimeMs("getBreakState", "com.tencent.mm.plugin.sns.storage.PlayStateInfo");
        SnsMethodCalculate.markEndTimeMs("getBreakState", "com.tencent.mm.plugin.sns.storage.PlayStateInfo");
        return this.f156341b;
    }

    public final m1 b() {
        SnsMethodCalculate.markStartTimeMs("getCancelLikeState", "com.tencent.mm.plugin.sns.storage.PlayStateInfo");
        SnsMethodCalculate.markEndTimeMs("getCancelLikeState", "com.tencent.mm.plugin.sns.storage.PlayStateInfo");
        return this.f156345f;
    }

    public final m1 c() {
        SnsMethodCalculate.markStartTimeMs("getStopState", "com.tencent.mm.plugin.sns.storage.PlayStateInfo");
        SnsMethodCalculate.markEndTimeMs("getStopState", "com.tencent.mm.plugin.sns.storage.PlayStateInfo");
        return this.f156342c;
    }
}
