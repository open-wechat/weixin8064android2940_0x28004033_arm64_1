package m61;

import android.widget.RelativeLayout;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.appbrand.utils.u4;
import com.tencent.mm.plugin.appbrand.widget.input.j2;

/* loaded from: classes6.dex */
public final class o implements j2 {

    /* renamed from: d, reason: collision with root package name */
    public final wd1.b f302822d;

    /* renamed from: e, reason: collision with root package name */
    public final t8 f302823e;

    /* renamed from: f, reason: collision with root package name */
    public int f302824f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f302825g = false;

    /* renamed from: h, reason: collision with root package name */
    public int f302826h = -1;

    public o(wd1.b bVar, t8 t8Var, i iVar) {
        this.f302822d = bVar;
        this.f302823e = t8Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.j2
    public void a(boolean z16) {
        if (z16 == this.f302825g) {
            return;
        }
        this.f302825g = z16;
        b(z16, this.f302824f);
    }

    public final void b(boolean z16, int i16) {
        wd1.b bVar = this.f302822d;
        if (!z16) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) bVar.getContentView().getLayoutParams();
            layoutParams.addRule(14);
            layoutParams.removeRule(12);
            layoutParams.addRule(13);
            layoutParams.bottomMargin = 0;
            bVar.getContentView().setLayoutParams(layoutParams);
            return;
        }
        if (i16 > 0) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) bVar.getContentView().getLayoutParams();
            layoutParams2.removeRule(13);
            layoutParams2.addRule(12);
            layoutParams2.addRule(14);
            int i17 = this.f302826h;
            if (i17 <= 0) {
                p5 p5VarL0 = this.f302823e.l0();
                if (p5VarL0 == null) {
                    i17 = this.f302826h;
                } else {
                    int i18 = u4.a(p5VarL0)[1];
                    nb1.e navigationBar = p5VarL0.Y.getNavigationBar();
                    int height = ((((i18 + i16) - p5VarL0.H.getHeight()) - (navigationBar != null ? navigationBar.f309619a : 0)) - bVar.getContentView().getHeight()) / 2;
                    this.f302826h = height;
                    if (height <= i16) {
                        this.f302826h = i16 + 12;
                    }
                    i17 = this.f302826h;
                }
            }
            layoutParams2.bottomMargin = i17;
            bVar.getContentView().setLayoutParams(layoutParams2);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.j2
    public void d(int i16) {
        if (this.f302824f != i16 && this.f302825g) {
            b(true, i16);
        }
        this.f302824f = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.j2
    public int getHeight() {
        return this.f302824f;
    }
}
