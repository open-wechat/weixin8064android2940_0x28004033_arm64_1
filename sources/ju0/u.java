package ju0;

/* loaded from: classes7.dex */
public class u implements yw0.p {

    /* renamed from: d, reason: collision with root package name */
    public boolean f284269d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f284270e;

    /* renamed from: f, reason: collision with root package name */
    public String f284271f = "";

    /* renamed from: g, reason: collision with root package name */
    public t f284272g = t.f284265d;

    /* renamed from: h, reason: collision with root package name */
    public int f284273h;

    public final void a(boolean z16) {
        if (!z16) {
            this.f284270e = false;
            this.f284271f = "";
        } else {
            if (this.f284270e) {
                return;
            }
            this.f284270e = true;
            this.f284271f = this.f284272g == t.f284266e ? "\u539f\u89c6\u9891" : "\u5df2\u5b8c\u6210";
        }
    }

    public Object clone() {
        return super.clone();
    }
}
