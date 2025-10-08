package q55;

import android.os.SystemClock;
import com.tencent.mm.ui.widget.sortlist.DragSortListView;

/* loaded from: classes12.dex */
public abstract class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public long f333423d;

    /* renamed from: e, reason: collision with root package name */
    public final float f333424e;

    /* renamed from: f, reason: collision with root package name */
    public final float f333425f;

    /* renamed from: g, reason: collision with root package name */
    public final float f333426g;

    /* renamed from: h, reason: collision with root package name */
    public final float f333427h;

    /* renamed from: i, reason: collision with root package name */
    public final float f333428i;

    /* renamed from: m, reason: collision with root package name */
    public final float f333429m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f333430n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ DragSortListView f333431o;

    public t(DragSortListView dragSortListView, float f16, int i16, e eVar) {
        this.f333431o = dragSortListView;
        this.f333425f = f16;
        this.f333424e = i16;
        float f17 = 1.0f - f16;
        float f18 = 1.0f / ((f16 * 2.0f) * f17);
        this.f333429m = f18;
        this.f333426g = f18;
        this.f333427h = f16 / ((f16 - 1.0f) * 2.0f);
        this.f333428i = 1.0f / f17;
    }

    public abstract void a();

    public abstract void b(float f16, float f17);

    @Override // java.lang.Runnable
    public void run() {
        float f16;
        if (this.f333430n) {
            return;
        }
        float fUptimeMillis = (SystemClock.uptimeMillis() - this.f333423d) / this.f333424e;
        if (fUptimeMillis >= 1.0f) {
            b(1.0f, 1.0f);
            a();
            return;
        }
        float f17 = this.f333425f;
        if (fUptimeMillis < f17) {
            f16 = this.f333426g * fUptimeMillis * fUptimeMillis;
        } else if (fUptimeMillis < 1.0f - f17) {
            f16 = (this.f333428i * fUptimeMillis) + this.f333427h;
        } else {
            float f18 = fUptimeMillis - 1.0f;
            f16 = 1.0f - ((this.f333429m * f18) * f18);
        }
        b(fUptimeMillis, f16);
        this.f333431o.post(this);
    }
}
