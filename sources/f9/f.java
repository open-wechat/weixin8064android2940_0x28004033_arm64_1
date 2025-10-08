package f9;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import java.util.Objects;

/* loaded from: classes15.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public long f227415a;

    /* renamed from: b, reason: collision with root package name */
    public long f227416b;

    /* renamed from: c, reason: collision with root package name */
    public SpannableStringBuilder f227417c;

    /* renamed from: d, reason: collision with root package name */
    public Layout.Alignment f227418d;

    /* renamed from: e, reason: collision with root package name */
    public float f227419e;

    /* renamed from: f, reason: collision with root package name */
    public int f227420f;

    /* renamed from: g, reason: collision with root package name */
    public int f227421g;

    /* renamed from: h, reason: collision with root package name */
    public float f227422h;

    /* renamed from: i, reason: collision with root package name */
    public int f227423i;

    /* renamed from: j, reason: collision with root package name */
    public float f227424j;

    public f() {
        b();
    }

    public g a() {
        if (this.f227422h != Float.MIN_VALUE && this.f227423i == Integer.MIN_VALUE) {
            Layout.Alignment alignment = this.f227418d;
            if (alignment == null) {
                this.f227423i = Integer.MIN_VALUE;
            } else {
                int i16 = e.f227414a[alignment.ordinal()];
                if (i16 == 1) {
                    this.f227423i = 0;
                } else if (i16 == 2) {
                    this.f227423i = 1;
                } else if (i16 != 3) {
                    Objects.toString(this.f227418d);
                    this.f227423i = 0;
                } else {
                    this.f227423i = 2;
                }
            }
        }
        return new g(this.f227415a, this.f227416b, this.f227417c, this.f227418d, this.f227419e, this.f227420f, this.f227421g, this.f227422h, this.f227423i, this.f227424j);
    }

    public void b() {
        this.f227415a = 0L;
        this.f227416b = 0L;
        this.f227417c = null;
        this.f227418d = null;
        this.f227419e = Float.MIN_VALUE;
        this.f227420f = Integer.MIN_VALUE;
        this.f227421g = Integer.MIN_VALUE;
        this.f227422h = Float.MIN_VALUE;
        this.f227423i = Integer.MIN_VALUE;
        this.f227424j = Float.MIN_VALUE;
    }
}
