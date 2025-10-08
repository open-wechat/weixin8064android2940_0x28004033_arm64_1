package py0;

import android.content.Context;

/* loaded from: classes14.dex */
public class f extends d {

    /* renamed from: d, reason: collision with root package name */
    public int f331809d;

    /* renamed from: e, reason: collision with root package name */
    public int f331810e;

    /* renamed from: f, reason: collision with root package name */
    public qy0.a f331811f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f331812g;

    /* renamed from: h, reason: collision with root package name */
    public int f331813h;

    /* renamed from: i, reason: collision with root package name */
    public final Context f331814i;

    public f(int i16, int i17, Context context) {
        super(i16, i17);
        this.f331814i = context;
        qy0.a aVar = this.f331811f;
        this.f331811f = aVar;
        if (aVar == null) {
            this.f331811f = new e(this);
        }
        this.f331809d = i16;
        this.f331810e = i17;
    }

    @Override // py0.d, qy0.b
    public String a(int i16) {
        return (i16 == 0 && this.f331812g) ? this.f331814i.getString(this.f331813h) : super.a(i16);
    }

    @Override // py0.d, qy0.b
    /* renamed from: b */
    public Integer getItem(int i16) {
        if (i16 < 0 || i16 >= getItemsCount()) {
            return null;
        }
        return this.f331812g ? Integer.valueOf((this.f331809d + i16) - 1) : Integer.valueOf(this.f331809d + i16);
    }

    @Override // py0.d
    public int c() {
        return this.f331810e;
    }

    @Override // py0.d
    public int d() {
        return this.f331809d;
    }

    @Override // py0.d, qy0.b
    public int getItemsCount() {
        return (this.f331812g ? (this.f331810e - this.f331809d) + 1 : this.f331810e - this.f331809d) + 1;
    }
}
