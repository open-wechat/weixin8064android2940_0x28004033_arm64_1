package ir0;

import android.content.res.Resources;
import com.tencent.mm.mj_publisher.finder.widgets.NoScrollViewPager;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashMap;
import ph5.n0;

/* loaded from: classes6.dex */
public final class a implements ea.d {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f272062d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ NoScrollViewPager f272063e;

    public a(c cVar, NoScrollViewPager noScrollViewPager) {
        this.f272062d = cVar;
        this.f272063e = noScrollViewPager;
    }

    @Override // ea.c
    public void W1(ea.i tab) {
        kotlin.jvm.internal.o.g(tab, "tab");
    }

    @Override // ea.c
    public void j1(ea.i tab) throws Resources.NotFoundException {
        d0 d0Var;
        kotlin.jvm.internal.o.g(tab, "tab");
        c cVar = this.f272062d;
        f0 f0Var = cVar.f272076g;
        if (f0Var != null) {
            int i16 = tab.f219939e;
            try {
                e0 e0Var = (e0) ((LinkedHashMap) f0Var.f272111h).get(Long.valueOf(((hi3.q) f0Var.f272108e.get(i16)).f261971a));
                if (e0Var != null && (d0Var = e0Var.f272100a) != null) {
                    d0Var.a();
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.TemplateTabPagerAdapter", "selectTabAt: tab is invalid at: " + i16 + ", exception: " + e16, null);
            }
        }
        if (((hi3.q) n0.Y(cVar.f272078i, tab.f219939e)) != null) {
            this.f272063e.setCurrentItem(tab.f219939e, false);
        }
    }

    @Override // ea.c
    public void m2(ea.i tab) {
        d0 d0Var;
        kotlin.jvm.internal.o.g(tab, "tab");
        f0 f0Var = this.f272062d.f272076g;
        if (f0Var != null) {
            int i16 = tab.f219939e;
            try {
                e0 e0Var = (e0) ((LinkedHashMap) f0Var.f272111h).get(Long.valueOf(((hi3.q) f0Var.f272108e.get(i16)).f261971a));
                if (e0Var == null || (d0Var = e0Var.f272100a) == null) {
                    return;
                }
                d0Var.b();
            } catch (Exception e16) {
                m2.e("MicroMsg.TemplateTabPagerAdapter", "unselectTabAt: tab is invalid at: " + i16 + ", exception: " + e16, null);
            }
        }
    }
}
