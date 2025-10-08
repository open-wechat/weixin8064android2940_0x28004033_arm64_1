package androidx.recyclerview.widget;

import android.view.animation.Interpolator;
import android.widget.OverScroller;
import java.util.WeakHashMap;

/* loaded from: classes14.dex */
public class g3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public int f7752d;

    /* renamed from: e, reason: collision with root package name */
    public int f7753e;

    /* renamed from: f, reason: collision with root package name */
    public OverScroller f7754f;

    /* renamed from: g, reason: collision with root package name */
    public Interpolator f7755g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f7756h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f7757i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f7758m;

    public g3(RecyclerView recyclerView) {
        this.f7758m = recyclerView;
        Interpolator interpolator = RecyclerView.T1;
        this.f7755g = interpolator;
        this.f7756h = false;
        this.f7757i = false;
        this.f7754f = new OverScroller(recyclerView.getContext(), interpolator);
    }

    public final int a(int i16, int i17, int i18, int i19) {
        int iRound;
        int iAbs = Math.abs(i16);
        int iAbs2 = Math.abs(i17);
        boolean z16 = iAbs > iAbs2;
        int iSqrt = (int) Math.sqrt((i18 * i18) + (i19 * i19));
        int iSqrt2 = (int) Math.sqrt((i16 * i16) + (i17 * i17));
        RecyclerView recyclerView = this.f7758m;
        int width = z16 ? recyclerView.getWidth() : recyclerView.getHeight();
        int i26 = width / 2;
        float f16 = width;
        float f17 = i26;
        float fSin = f17 + (((float) Math.sin((Math.min(1.0f, (iSqrt2 * 1.0f) / f16) - 0.5f) * 0.47123894f)) * f17);
        if (iSqrt > 0) {
            iRound = Math.round(Math.abs(fSin / iSqrt) * 1000.0f) * 4;
        } else {
            if (!z16) {
                iAbs = iAbs2;
            }
            iRound = (int) (((iAbs / f16) + 1.0f) * 300.0f);
        }
        return Math.min(iRound, 2000);
    }

    public void b() {
        if (this.f7756h) {
            this.f7757i = true;
            return;
        }
        RecyclerView recyclerView = this.f7758m;
        recyclerView.removeCallbacks(this);
        WeakHashMap weakHashMap = g4.o1.f235921a;
        g4.x0.m(recyclerView, this);
    }

    public void c(int i16, int i17, int i18, Interpolator interpolator) {
        Interpolator interpolator2 = this.f7755g;
        RecyclerView recyclerView = this.f7758m;
        if (interpolator2 != interpolator) {
            this.f7755g = interpolator;
            this.f7754f = new OverScroller(recyclerView.getContext(), interpolator);
        }
        recyclerView.setScrollState(2);
        this.f7753e = 0;
        this.f7752d = 0;
        this.f7754f.startScroll(0, 0, i16, i17, i18);
        b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e4  */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v8 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            Method dump skipped, instructions count: 436
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.g3.run():void");
    }
}
