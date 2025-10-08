package com.tencent.mm.xcompat.recyclerview.widget;

/* loaded from: classes14.dex */
public class u1 {

    /* renamed from: a, reason: collision with root package name */
    public int f201268a = -1;

    /* renamed from: b, reason: collision with root package name */
    public int f201269b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f201270c = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f201271d = 1;

    /* renamed from: e, reason: collision with root package name */
    public int f201272e = 0;

    /* renamed from: f, reason: collision with root package name */
    public boolean f201273f = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f201274g = false;

    /* renamed from: h, reason: collision with root package name */
    public boolean f201275h = false;

    /* renamed from: i, reason: collision with root package name */
    public boolean f201276i = false;

    /* renamed from: j, reason: collision with root package name */
    public boolean f201277j = false;

    /* renamed from: k, reason: collision with root package name */
    public boolean f201278k = false;

    /* renamed from: l, reason: collision with root package name */
    public int f201279l;

    /* renamed from: m, reason: collision with root package name */
    public long f201280m;

    /* renamed from: n, reason: collision with root package name */
    public int f201281n;

    public void a(int i16) {
        if ((this.f201271d & i16) != 0) {
            return;
        }
        throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i16) + " but it is " + Integer.toBinaryString(this.f201271d));
    }

    public int b() {
        return this.f201274g ? this.f201269b - this.f201270c : this.f201272e;
    }

    public String toString() {
        return "State{mTargetPosition=" + this.f201268a + ", mData=null, mItemCount=" + this.f201272e + ", mIsMeasuring=" + this.f201276i + ", mPreviousLayoutItemCount=" + this.f201269b + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f201270c + ", mStructureChanged=" + this.f201273f + ", mInPreLayout=" + this.f201274g + ", mRunSimpleAnimations=" + this.f201277j + ", mRunPredictiveAnimations=" + this.f201278k + '}';
    }
}
