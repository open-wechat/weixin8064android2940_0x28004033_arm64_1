package d9;

import android.text.Layout;

/* loaded from: classes12.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public String f209131a;

    /* renamed from: b, reason: collision with root package name */
    public int f209132b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f209133c;

    /* renamed from: d, reason: collision with root package name */
    public int f209134d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f209135e;

    /* renamed from: f, reason: collision with root package name */
    public int f209136f = -1;

    /* renamed from: g, reason: collision with root package name */
    public int f209137g = -1;

    /* renamed from: h, reason: collision with root package name */
    public int f209138h = -1;

    /* renamed from: i, reason: collision with root package name */
    public int f209139i = -1;

    /* renamed from: j, reason: collision with root package name */
    public int f209140j = -1;

    /* renamed from: k, reason: collision with root package name */
    public float f209141k;

    /* renamed from: l, reason: collision with root package name */
    public String f209142l;

    /* renamed from: m, reason: collision with root package name */
    public Layout.Alignment f209143m;

    public e a(e eVar) {
        if (eVar != null) {
            if (!this.f209133c && eVar.f209133c) {
                this.f209132b = eVar.f209132b;
                this.f209133c = true;
            }
            if (this.f209138h == -1) {
                this.f209138h = eVar.f209138h;
            }
            if (this.f209139i == -1) {
                this.f209139i = eVar.f209139i;
            }
            if (this.f209131a == null) {
                this.f209131a = eVar.f209131a;
            }
            if (this.f209136f == -1) {
                this.f209136f = eVar.f209136f;
            }
            if (this.f209137g == -1) {
                this.f209137g = eVar.f209137g;
            }
            if (this.f209143m == null) {
                this.f209143m = eVar.f209143m;
            }
            if (this.f209140j == -1) {
                this.f209140j = eVar.f209140j;
                this.f209141k = eVar.f209141k;
            }
            if (!this.f209135e && eVar.f209135e) {
                this.f209134d = eVar.f209134d;
                this.f209135e = true;
            }
        }
        return this;
    }
}
