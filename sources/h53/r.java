package h53;

import androidx.viewpager.widget.ViewPager;

/* loaded from: classes3.dex */
public final class r implements ViewPager.OnPageChangeListener {

    /* renamed from: o, reason: collision with root package name */
    public static final q f259188o = new q(null);

    /* renamed from: d, reason: collision with root package name */
    public final e f259189d;

    /* renamed from: e, reason: collision with root package name */
    public int f259190e;

    /* renamed from: f, reason: collision with root package name */
    public int f259191f;

    /* renamed from: g, reason: collision with root package name */
    public int f259192g;

    /* renamed from: h, reason: collision with root package name */
    public float f259193h;

    /* renamed from: i, reason: collision with root package name */
    public int f259194i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f259195m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f259196n;

    public r(e listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f259189d = listener;
        this.f259190e = -1;
        this.f259191f = -1;
        this.f259192g = -1;
        this.f259196n = true;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
        if (i16 == 2) {
            this.f259195m = true;
        }
        if (i16 == 0) {
            this.f259190e = -1;
        }
        if (i16 == 1) {
            this.f259195m = true;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
        int i18;
        this.f259194i = i17;
        if (this.f259195m) {
            float f17 = this.f259193h;
            if (f17 > 0.0f) {
                if (f16 > f17) {
                    this.f259196n = true;
                } else {
                    this.f259196n = false;
                }
                this.f259195m = false;
            }
        }
        this.f259193h = f16;
        int i19 = this.f259191f;
        if (i19 < 0) {
            return;
        }
        if (this.f259190e < 0) {
            this.f259190e = i19;
        }
        e eVar = this.f259189d;
        if (i17 != 0 || (i18 = this.f259192g) == -1) {
            eVar.W0(this.f259190e);
            eVar.W0(this.f259196n ? this.f259190e + 1 : this.f259190e - 1);
        } else {
            eVar.a1(i18);
            eVar.W0(this.f259192g);
            eVar.W0(this.f259191f);
            this.f259190e = -1;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) {
        this.f259192g = this.f259191f;
        this.f259191f = i16;
        this.f259189d.onPageSelected(i16);
    }
}
