package cb1;

import android.graphics.drawable.Drawable;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.Map;

/* loaded from: classes8.dex */
public final class l2 implements w0 {

    /* renamed from: f, reason: collision with root package name */
    public final e f21599f;

    /* renamed from: h, reason: collision with root package name */
    public Map f21601h;

    /* renamed from: m, reason: collision with root package name */
    public final int f21603m;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ r2 f21605o;

    /* renamed from: d, reason: collision with root package name */
    public Drawable f21597d = null;

    /* renamed from: e, reason: collision with root package name */
    public CharSequence f21598e = null;

    /* renamed from: g, reason: collision with root package name */
    public String f21600g = "";

    /* renamed from: i, reason: collision with root package name */
    public int f21602i = Integer.MIN_VALUE;

    /* renamed from: n, reason: collision with root package name */
    public Runnable f21604n = null;

    public l2(r2 r2Var, e eVar, int i16) {
        this.f21605o = r2Var;
        this.f21603m = 0;
        this.f21599f = eVar;
        this.f21603m = i16;
    }

    public final boolean a() {
        return this.f21605o.f21662d.peekFirst() == this;
    }

    @Override // cb1.w0
    public void b(CharSequence charSequence) {
        this.f21605o.m(new n2(this, charSequence));
    }

    @Override // cb1.w0
    public void c(Drawable drawable) {
        this.f21605o.m(new m2(this, drawable));
    }

    @Override // cb1.w0
    public void dismiss() {
        this.f21605o.m(new q2(this));
    }

    @Override // cb1.w0
    public void e(final Map map) {
        this.f21605o.m(new Runnable() { // from class: cb1.l2$$d
            @Override // java.lang.Runnable
            public final void run() {
                l2 l2Var = this.f21611d;
                Map map2 = map;
                l2Var.f21601h = map2;
                if (l2Var.a()) {
                    g gVar = (g) l2Var.f21605o;
                    gVar.getClass();
                    gVar.f21544i = ((a) map2.get("key_type")).ordinal();
                    if (!gVar.p()) {
                        gVar.f21541f.e(map2);
                    }
                    long jLongValue = ((Long) map2.get("key_show_duration")).longValue();
                    l2$$c l2__c = new l2$$c(l2Var);
                    l2Var.f21604n = l2__c;
                    x3.i(l2__c, jLongValue);
                }
            }
        });
    }

    @Override // cb1.w0
    public void f(int i16, boolean z16) {
        this.f21605o.m(new p2(this, i16, z16));
    }

    @Override // cb1.w0
    public void j(final boolean z16) {
        this.f21605o.m(new Runnable() { // from class: cb1.l2$$b
            @Override // java.lang.Runnable
            public final void run() {
                g gVar = (g) this.f21608d.f21605o;
                if (gVar.p()) {
                    return;
                }
                gVar.f21541f.j(z16);
            }
        });
    }
}
