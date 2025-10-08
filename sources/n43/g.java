package n43;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import l43.p;
import l43.r;
import oh5.n;

/* loaded from: classes3.dex */
public abstract class g extends d implements h {

    /* renamed from: s */
    public final p f308680s;

    /* renamed from: t */
    public final oh5.g f308681t;

    /* renamed from: u */
    public final e f308682u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(p apiCenter, String logLabel) {
        super(apiCenter, logLabel);
        o.g(apiCenter, "apiCenter");
        o.g(logLabel, "logLabel");
        this.f308680s = apiCenter;
        this.f308681t = oh5.h.a(new f(this));
        this.f308682u = new e(this);
    }

    @Override // l43.e, l43.n
    public p C() {
        return this.f308680s;
    }

    public void S() {
        View viewG = G();
        e eVar = this.f308682u;
        viewG.removeCallbacks(eVar);
        eVar.f308688d = false;
        G().postDelayed(eVar, 5000L);
    }

    public void T() {
        e eVar = this.f308682u;
        eVar.f308688d = true;
        G().removeCallbacks(eVar);
    }

    public void U(boolean z16) {
    }

    public final void V() {
        I("resetImpl", new Object[0]);
        W();
        G().clearAnimation();
    }

    public void W() {
        View viewG = G();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewG, arrayList.toArray(), "com/tencent/mm/plugin/media/common/BottomBarOperationLayer", "show", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewG.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewG, "com/tencent/mm/plugin/media/common/BottomBarOperationLayer", "show", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // l43.e, l43.l
    public void b(r bindContext) {
        o.g(bindContext, "bindContext");
        super.b(bindContext);
        V();
    }

    @Override // l43.l
    public void e(float f16) {
        if (f16 > 0.0f) {
            View viewG = G();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList);
            ie0.a.d(viewG, arrayList.toArray(), "com/tencent/mm/plugin/media/common/BottomBarOperationLayer", "onPageVerticalExit", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewG.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(viewG, "com/tencent/mm/plugin/media/common/BottomBarOperationLayer", "onPageVerticalExit", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
    }

    @Override // l43.e, l43.l
    public void h() {
        this.f295707n = false;
        K("onUnSelected", new Object[0]);
        V();
    }

    @Override // l43.l
    public void p(float f16) {
        View viewG = G();
        float fMax = Math.max(1.0f - ((1.0f - f16) * 2), 0.0f);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(fMax));
        Collections.reverse(arrayList);
        ie0.a.d(viewG, arrayList.toArray(), "com/tencent/mm/plugin/media/common/BottomBarOperationLayer", "onPageHorizontalScroll", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewG.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(viewG, "com/tencent/mm/plugin/media/common/BottomBarOperationLayer", "onPageHorizontalScroll", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        if (f16 == 1.0f) {
            S();
        } else {
            T();
        }
    }

    @Override // l43.e, l43.l
    public void recycle() {
        super.recycle();
        T();
    }

    @Override // l43.e, l43.l
    public void s(View parentView) throws Resources.NotFoundException, ClassNotFoundException {
        o.g(parentView, "parentView");
        super.s(parentView);
        new h53.b().a(G());
    }

    public void t() {
        if (G().getVisibility() == 0) {
            U(false);
        } else {
            U(true);
        }
        ((h53.h) ((n) this.f308681t).getValue()).b();
    }

    @Override // l43.e, h53.c
    public void u() throws Resources.NotFoundException, ClassNotFoundException {
        new h53.b().a(G());
    }

    @Override // l43.e, h53.c
    public void v() throws Resources.NotFoundException, ClassNotFoundException {
        new h53.b().b(G());
    }
}
