package sf1;

import tq4.jg;
import tq4.kg;

/* loaded from: classes11.dex */
public class g implements ma5.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ jg f355223a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kg f355224b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f355225c;

    public g(f fVar, jg jgVar, kg kgVar, boolean z16) {
        this.f355223a = jgVar;
        this.f355224b = kgVar;
        this.f355225c = z16;
    }

    @Override // ma5.b
    public void a(Object obj) {
        ((tf1.j) obj).onAuthResponse(this.f355223a, this.f355224b, this.f355225c);
    }
}
