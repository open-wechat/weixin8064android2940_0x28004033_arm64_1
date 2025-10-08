package r55;

import android.content.Context;
import android.content.res.Resources;
import android.text.Spannable;
import android.text.TextPaint;
import android.util.Pair;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.kk;
import com.tencent.mm.ui.lk;
import com.tencent.neattextview.textview.view.NeatTextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes7.dex */
public class t {
    public final ViewTreeObserver.OnScrollChangedListener A;
    public final ViewTreeObserver.OnPreDrawListener B;
    public final ViewTreeObserver.OnGlobalLayoutListener C;
    public final View.OnTouchListener D;
    public boolean E;
    public boolean F;
    public boolean G;
    public final int N;
    public q R;
    public ArrayList S;

    /* renamed from: a, reason: collision with root package name */
    public n f342659a;

    /* renamed from: b, reason: collision with root package name */
    public n f342660b;

    /* renamed from: d, reason: collision with root package name */
    public p f342662d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f342663e;

    /* renamed from: f, reason: collision with root package name */
    public final View f342664f;

    /* renamed from: g, reason: collision with root package name */
    public final r f342665g;

    /* renamed from: k, reason: collision with root package name */
    public final View.OnClickListener f342669k;

    /* renamed from: l, reason: collision with root package name */
    public final View.OnTouchListener f342670l;

    /* renamed from: n, reason: collision with root package name */
    public int f342672n;

    /* renamed from: o, reason: collision with root package name */
    public Spannable f342673o;

    /* renamed from: p, reason: collision with root package name */
    public final o55.r f342674p;

    /* renamed from: q, reason: collision with root package name */
    public int f342675q;

    /* renamed from: r, reason: collision with root package name */
    public int f342676r;

    /* renamed from: s, reason: collision with root package name */
    public int f342677s;

    /* renamed from: t, reason: collision with root package name */
    public final int f342678t;

    /* renamed from: u, reason: collision with root package name */
    public final int f342679u;

    /* renamed from: v, reason: collision with root package name */
    public final int f342680v;

    /* renamed from: w, reason: collision with root package name */
    public tw4.g f342681w;

    /* renamed from: x, reason: collision with root package name */
    public final int f342682x;

    /* renamed from: y, reason: collision with root package name */
    public int f342683y;

    /* renamed from: z, reason: collision with root package name */
    public final View.OnAttachStateChangeListener f342684z;

    /* renamed from: c, reason: collision with root package name */
    public final s f342661c = new s(this);

    /* renamed from: h, reason: collision with root package name */
    public boolean f342666h = false;

    /* renamed from: i, reason: collision with root package name */
    public boolean f342667i = false;

    /* renamed from: j, reason: collision with root package name */
    public boolean f342668j = false;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList f342671m = new ArrayList();
    public boolean H = true;
    public boolean I = true;

    /* renamed from: J, reason: collision with root package name */
    public boolean f342658J = true;
    public boolean K = false;
    public boolean L = false;
    public final int[] M = new int[2];
    public final Runnable O = new d(this);
    public final Runnable P = new e(this);
    public final int[] Q = new int[2];

    public t(m mVar) {
        this.f342675q = 0;
        this.E = false;
        this.F = true;
        this.G = false;
        this.N = 0;
        View view = mVar.f342627a;
        this.f342664f = view;
        r rVar = mVar.f342628b;
        this.f342665g = rVar;
        this.f342669k = mVar.f342629c;
        this.f342670l = mVar.f342630d;
        this.f342674p = mVar.f342631e;
        this.f342675q = mVar.f342635i;
        this.N = mVar.f342636j;
        Context context = view.getContext();
        this.f342663e = context;
        this.f342678t = mVar.f342633g;
        this.f342679u = mVar.f342632f;
        boolean z16 = view instanceof NeatTextView;
        this.f342682x = z16 ? ((NeatTextView) view).getLineHeight() : view instanceof TextView ? ((TextView) view).getLineHeight() : 0;
        if (this.f342680v == 0) {
            this.f342680v = (int) (z16 ? ((NeatTextView) view).getTextSize() : view instanceof TextView ? ((TextView) view).getTextSize() : 0.0f);
        } else {
            this.f342680v = lk.a(context, mVar.f342634h);
        }
        f fVar = new f(this);
        this.f342684z = fVar;
        g gVar = new g(this);
        this.B = gVar;
        h hVar = new h(this);
        this.A = hVar;
        i iVar = new i(this);
        this.C = iVar;
        j jVar = new j(this);
        this.D = jVar;
        Objects.toString(view.getContext());
        Objects.toString(view.getViewTreeObserver());
        if (!this.F) {
            kk.a("SelectableTextHelper", "not destroy, isReInit: %s.", Boolean.valueOf(this.E));
            this.E = true;
            return;
        }
        kk.a("SelectableTextHelper", "not init yet, need to init.", new Object[0]);
        this.E = false;
        this.F = false;
        this.G = false;
        if (rVar == null) {
            CharSequence charSequenceM = u.m(view);
            TextView.BufferType bufferType = TextView.BufferType.SPANNABLE;
            if (z16) {
                ((NeatTextView) view).c(charSequenceM, bufferType, null);
            } else if (view instanceof TextView) {
                ((TextView) view).setText(charSequenceM, bufferType);
            }
        }
        g();
        view.setOnLongClickListener(new k(this));
        view.setOnTouchListener(jVar);
        view.setOnClickListener(new l(this));
        view.addOnAttachStateChangeListener(fVar);
        view.getViewTreeObserver().addOnPreDrawListener(gVar);
        view.getViewTreeObserver().addOnScrollChangedListener(hVar);
        view.getViewTreeObserver().addOnGlobalLayoutListener(iVar);
        view.getViewTreeObserver().addOnGlobalLayoutListener(new a(this));
    }

    public final int a(int i16, boolean z16) {
        ArrayList arrayList = this.S;
        if (arrayList == null) {
            return i16;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            o oVar = (o) it.next();
            int i17 = oVar.f342653a;
            if (i16 >= i17 && i16 < oVar.f342654b) {
                return z16 ? i17 : oVar.f342654b;
            }
        }
        return i16;
    }

    public void b() {
        View view = this.f342664f;
        Objects.toString(view.getContext());
        Objects.toString(view.getViewTreeObserver());
        this.E = false;
        this.F = true;
        this.G = false;
        view.removeCallbacks(this.O);
        view.getViewTreeObserver().removeOnScrollChangedListener(this.A);
        view.getViewTreeObserver().removeOnPreDrawListener(this.B);
        view.getViewTreeObserver().removeOnGlobalLayoutListener(this.C);
        view.removeOnAttachStateChangeListener(this.f342684z);
        this.H = true;
        this.I = true;
        f();
        h();
        this.f342659a = null;
        this.f342660b = null;
        r rVar = this.f342665g;
        if (rVar != null) {
            rVar.a();
        }
    }

    public Pair c() {
        s sVar = this.f342661c;
        return new Pair(Integer.valueOf(sVar.f342655a), Integer.valueOf(sVar.f342656b));
    }

    public void d() {
        n nVar = this.f342659a;
        if (nVar != null) {
            nVar.f342637d.dismiss();
        }
        n nVar2 = this.f342660b;
        if (nVar2 != null) {
            nVar2.f342637d.dismiss();
        }
        this.f342668j = false;
    }

    public void e() {
        o55.r rVar = this.f342674p;
        if (rVar != null) {
            rVar.a();
        }
    }

    public void f() {
        d();
        e();
        r rVar = this.f342665g;
        if (rVar != null) {
            rVar.a();
        }
        this.f342668j = false;
    }

    public final void g() {
        n nVar = new n(this, true);
        this.f342659a = nVar;
        if (this.f342665g != null) {
            nVar.f342637d.setOutsideTouchable(true);
            n nVar2 = this.f342659a;
            nVar2.f342637d.setTouchInterceptor(new b(this));
            n nVar3 = this.f342659a;
            nVar3.f342637d.setOnDismissListener(new c(this));
        }
        this.f342660b = new n(this, false);
    }

    public void h() {
        tw4.g gVar;
        this.f342661c.f342657c = null;
        Spannable spannable = this.f342673o;
        if (spannable == null || (gVar = this.f342681w) == null) {
            return;
        }
        spannable.removeSpan(gVar);
        this.f342681w = null;
    }

    public void i(int i16, int i17) throws Resources.NotFoundException {
        int i18;
        boolean z16 = this.f342668j;
        s sVar = this.f342661c;
        if (z16) {
            kk.c("SelectableTextHelper", "is illegalSelect! startPos: %s. endPos:%s", Integer.valueOf(i16), Integer.valueOf(i17));
        } else {
            if (i16 != -1) {
                sVar.f342655a = a(i16, true);
            }
            if (i17 != -1) {
                sVar.f342656b = a(i17, false);
            }
        }
        int i19 = sVar.f342655a;
        if (i19 >= 0) {
            View view = this.f342664f;
            if (i19 <= u.m(view).length() && (i18 = sVar.f342656b) >= 0 && i18 <= u.m(view).length()) {
                int i26 = sVar.f342655a;
                int i27 = sVar.f342656b;
                if (i26 > i27) {
                    sVar.f342655a = i27;
                    sVar.f342656b = i26;
                }
                Spannable spannable = this.f342673o;
                if (spannable != null) {
                    sVar.f342657c = spannable.subSequence(sVar.f342655a, sVar.f342656b).toString();
                    tw4.g gVar = this.f342681w;
                    if (gVar != null) {
                        int i28 = sVar.f342655a;
                        int i29 = sVar.f342656b;
                        gVar.f367626f = i28;
                        gVar.f367627g = i29;
                    } else {
                        this.f342681w = new tw4.g(view, this.f342663e.getResources().getColor(this.f342678t), sVar.f342655a, sVar.f342656b);
                    }
                    this.f342673o.setSpan(this.f342681w, u.f(view, u.d(view, sVar.f342655a)), sVar.f342656b, 17);
                    p pVar = this.f342662d;
                    if (pVar != null) {
                        pVar.a(sVar.f342657c);
                    }
                }
            }
        }
    }

    public void j(Boolean bool) {
        this.f342666h = bool.booleanValue();
    }

    public void k() {
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.f342663e.getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return;
        }
        if (this.f342659a == null || this.f342660b == null) {
            g();
        }
        l(this.f342659a);
        l(this.f342660b);
    }

    public final void l(n nVar) {
        int iK;
        int iB;
        if (nVar == null) {
            return;
        }
        boolean z16 = nVar.f342643m;
        s sVar = this.f342661c;
        int i16 = z16 ? sVar.f342655a : sVar.f342656b;
        if (sVar.f342655a != sVar.f342656b && i16 >= 0) {
            View view = this.f342664f;
            if (i16 > u.m(view).length()) {
                return;
            }
            TextPaint textPaintJ = u.j(view);
            if (textPaintJ != null) {
                iB = u.b(view, u.d(view, i16)) + ((int) textPaintJ.getFontMetrics().descent);
                iK = (int) u.k(view, i16);
            } else {
                iK = 0;
                iB = 0;
            }
            t tVar = nVar.f342652v;
            tVar.f342664f.getLocationInWindow(nVar.f342647q);
            boolean z17 = nVar.f342643m;
            int i17 = z17 ? nVar.f342640g : 0;
            if (!z17) {
                int[] iArrE = nVar.e(iK, iB);
                int i18 = iArrE[0] + nVar.f342642i;
                iB = iArrE[1];
                iK = i18;
            }
            try {
                nVar.f342637d.showAtLocation(tVar.f342664f, 0, (iK - i17) + nVar.a(), iB + nVar.b());
            } catch (Exception e16) {
                kk.b("SelectableTextHelper", "error! message: %s.", e16.getMessage());
            }
        }
    }

    public void m() throws Resources.NotFoundException {
        o55.r rVar = this.f342674p;
        if (rVar != null) {
            int[] iArr = new int[2];
            View view = this.f342664f;
            view.getLocationInWindow(iArr);
            s sVar = this.f342661c;
            int i16 = sVar.f342656b;
            int length = u.m(view).length();
            if (i16 >= length) {
                i16 = length - 1;
            }
            float fK = u.k(view, sVar.f342655a);
            float fK2 = u.k(view, i16);
            if (u.d(view, sVar.f342656b) > u.d(view, sVar.f342655a) || fK2 <= fK) {
                fK2 = u.h(view, u.d(view, sVar.f342655a));
            }
            if (this.f342675q == 0) {
                this.f342675q = iArr[0] + view.getPaddingLeft();
            }
            int iL = ((int) ((fK + fK2) / 2.0f)) + this.f342675q;
            int iG = u.g(view, u.d(view, sVar.f342655a)) + iArr[1];
            Context context = this.f342663e;
            int dimensionPixelSize = iG + context.getResources().getDimensionPixelSize(R.dimen.u_);
            kk.a("SelectableTextHelper", "dancy test posX:%s, startline:%s, endline:%s, leftpadding:%s", Integer.valueOf(iL), Integer.valueOf(u.d(view, sVar.f342655a)), Integer.valueOf(u.d(view, sVar.f342656b)), Integer.valueOf(this.f342675q));
            if (iL <= 0) {
                iL = 16;
            }
            if (dimensionPixelSize < 0) {
                dimensionPixelSize = 16;
            }
            if (iL > u.l(context)) {
                iL = u.l(context) - 16;
            }
            int i17 = this.N;
            if (i17 != 0) {
                dimensionPixelSize += i17;
            }
            rVar.n(iL, dimensionPixelSize);
        }
        r rVar2 = this.f342665g;
        if (rVar2 != null) {
            rVar2.b();
        }
    }

    public void n() {
        r rVar = this.f342665g;
        if (rVar != null) {
            rVar.f(this.f342664f);
        }
    }

    public final void o(int i16, int i17) throws Resources.NotFoundException {
        h();
        View view = this.f342664f;
        if (u.m(view) instanceof Spannable) {
            this.f342673o = (Spannable) u.m(view);
        }
        if (this.f342673o != null && i16 < u.m(view).length()) {
            i(i16, i17);
            return;
        }
        s sVar = this.f342661c;
        sVar.f342655a = 0;
        sVar.f342656b = 0;
    }
}
