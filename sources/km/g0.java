package km;

import android.view.MenuItem;
import tw4.t4;

/* loaded from: classes7.dex */
public class g0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f291367d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f291368e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f291369f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f291370g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f291371h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f291372i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f291373m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f291374n;

    public g0(i0 i0Var, boolean z16, int i16, String str, int i17, int i18, String str2, String str3) {
        this.f291367d = i0Var;
        this.f291368e = z16;
        this.f291369f = i16;
        this.f291370g = str;
        this.f291371h = i17;
        this.f291372i = i18;
        this.f291373m = str2;
        this.f291374n = str3;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        i0 i0Var;
        if (menuItem.getItemId() != 0 || (i0Var = this.f291367d) == null) {
            return;
        }
        boolean z16 = this.f291368e;
        if (z16) {
            i0Var.a();
        } else {
            i0Var.b();
        }
        int i17 = this.f291369f;
        if (i17 == 2) {
            k0.c(this.f291370g, 2, this.f291371h, z16 ? 1 : 2, this.f291372i, this.f291373m, this.f291374n);
        } else if (i17 == 1) {
            k0.b(this.f291370g, this.f291371h, 3, 2, this.f291373m, this.f291374n);
        }
    }
}
