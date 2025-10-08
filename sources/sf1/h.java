package sf1;

import tq4.rh;

/* loaded from: classes11.dex */
public class h implements ma5.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ rh f355226a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f355227b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f355228c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f355229d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f355230e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f355231f;

    public h(f fVar, rh rhVar, String str, int i16, String str2, String str3, int i17) {
        this.f355226a = rhVar;
        this.f355227b = str;
        this.f355228c = i16;
        this.f355229d = str2;
        this.f355230e = str3;
        this.f355231f = i17;
    }

    @Override // ma5.b
    public void a(Object obj) {
        ((tf1.j) obj).onRegResponse(this.f355226a, this.f355227b, this.f355228c, this.f355229d, this.f355230e, this.f355231f);
    }
}
