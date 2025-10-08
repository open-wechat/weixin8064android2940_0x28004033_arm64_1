package n75;

import android.animation.ValueAnimator;
import android.view.animation.Interpolator;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final WxRefreshLayout f309347a;

    /* renamed from: b, reason: collision with root package name */
    public final a f309348b;

    /* renamed from: c, reason: collision with root package name */
    public g75.b f309349c;

    /* renamed from: d, reason: collision with root package name */
    public Runnable f309350d;

    /* renamed from: e, reason: collision with root package name */
    public ValueAnimator f309351e;

    public f(WxRefreshLayout layout, a stateCenter) {
        o.g(layout, "layout");
        o.g(stateCenter, "stateCenter");
        this.f309347a = layout;
        this.f309348b = stateCenter;
    }

    public final ValueAnimator a(int i16, int i17, Interpolator interpolator, int i18) {
        g75.b bVar = this.f309349c;
        if (bVar == null) {
            o.o("cValues");
            throw null;
        }
        if (bVar.f236617b == i16) {
            return null;
        }
        b();
        this.f309350d = null;
        int[] iArr = new int[2];
        g75.b bVar2 = this.f309349c;
        if (bVar2 == null) {
            o.o("cValues");
            throw null;
        }
        iArr[0] = bVar2.f236617b;
        iArr[1] = i16;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iArr);
        valueAnimatorOfInt.setDuration(i18);
        valueAnimatorOfInt.setInterpolator(interpolator);
        valueAnimatorOfInt.addListener(new d(this));
        valueAnimatorOfInt.addUpdateListener(new e(this));
        valueAnimatorOfInt.setStartDelay(i17);
        valueAnimatorOfInt.start();
        this.f309351e = valueAnimatorOfInt;
        return valueAnimatorOfInt;
    }

    public final void b() {
        ValueAnimator valueAnimator = this.f309351e;
        if (valueAnimator != null) {
            valueAnimator.setDuration(0L);
            valueAnimator.cancel();
            this.f309351e = null;
        }
    }

    public final boolean c(int i16) {
        if (i16 == 0) {
            ValueAnimator valueAnimator = this.f309351e;
            if (valueAnimator != null) {
                a aVar = this.f309348b;
                m75.b bVar = aVar.f309330b;
                if (!bVar.f303052h) {
                    if (!(bVar == m75.b.f303043v)) {
                        if (!(bVar == m75.b.f303035n)) {
                            if (bVar == m75.b.f303038q) {
                                aVar.e(m75.b.f303039r);
                            } else {
                                if (bVar == m75.b.f303040s) {
                                    aVar.e(m75.b.f303041t);
                                }
                            }
                            valueAnimator.setDuration(0L);
                            valueAnimator.cancel();
                            this.f309351e = null;
                        }
                    }
                }
                return true;
            }
            this.f309350d = null;
        }
        return this.f309351e != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(float r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: n75.f.d(float, boolean):void");
    }
}
