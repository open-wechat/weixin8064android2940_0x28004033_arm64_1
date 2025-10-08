package androidx.recyclerview.widget;

/* loaded from: classes14.dex */
public class e3 {

    /* renamed from: a, reason: collision with root package name */
    public int f7697a = -1;

    /* renamed from: b, reason: collision with root package name */
    public int f7698b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f7699c = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f7700d = 1;

    /* renamed from: e, reason: collision with root package name */
    public int f7701e = 0;

    /* renamed from: f, reason: collision with root package name */
    public boolean f7702f = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f7703g = false;

    /* renamed from: h, reason: collision with root package name */
    public boolean f7704h = false;

    /* renamed from: i, reason: collision with root package name */
    public boolean f7705i = false;

    /* renamed from: j, reason: collision with root package name */
    public boolean f7706j = false;

    /* renamed from: k, reason: collision with root package name */
    public boolean f7707k = false;

    /* renamed from: l, reason: collision with root package name */
    public int f7708l;

    /* renamed from: m, reason: collision with root package name */
    public long f7709m;

    /* renamed from: n, reason: collision with root package name */
    public int f7710n;

    public void a(int i16) {
        if ((this.f7700d & i16) != 0) {
            return;
        }
        throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i16) + " but it is " + Integer.toBinaryString(this.f7700d));
    }

    public int b() {
        return this.f7703g ? this.f7698b - this.f7699c : this.f7701e;
    }

    public String toString() {
        return "State{mTargetPosition=" + this.f7697a + ", mData=null, mItemCount=" + this.f7701e + ", mIsMeasuring=" + this.f7705i + ", mPreviousLayoutItemCount=" + this.f7698b + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f7699c + ", mStructureChanged=" + this.f7702f + ", mInPreLayout=" + this.f7703g + ", mRunSimpleAnimations=" + this.f7706j + ", mRunPredictiveAnimations=" + this.f7707k + '}';
    }
}
