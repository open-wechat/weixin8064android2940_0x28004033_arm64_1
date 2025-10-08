package b43;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.utils.w2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w9;
import java.util.ArrayList;
import s65.a1;

/* loaded from: classes6.dex */
public final class z extends q {

    /* renamed from: a, reason: collision with root package name */
    public final Context f11925a;

    /* renamed from: b, reason: collision with root package name */
    public final String f11926b;

    /* renamed from: c, reason: collision with root package name */
    public final String f11927c;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f11928d;

    /* renamed from: e, reason: collision with root package name */
    public FrameLayout f11929e;

    /* renamed from: f, reason: collision with root package name */
    public WebView f11930f;

    /* renamed from: g, reason: collision with root package name */
    public d f11931g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f11932h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f11933i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f11934j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f11935k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f11936l;

    public z(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f11925a = context;
        this.f11926b = "WAGameVConsole.html";
        this.f11927c = "wagame://" + w9.a(R.string.fyj) + "/WAGameVConsole.html";
        this.f11928d = oh5.h.a(r.f11905d);
        this.f11932h = new ArrayList();
    }

    public static final void c(z zVar, String str) {
        WebView webView = zVar.f11930f;
        if (webView != null) {
            webView.evaluateJavascript("console._log('" + w2.a(str) + "')", null);
        }
    }

    @Override // b43.q
    public void a(FrameLayout container) {
        kotlin.jvm.internal.o.g(container, "container");
        this.f11929e = container;
        if (this.f11933i) {
            d(container);
        }
    }

    @Override // b43.q
    public void b() {
        FrameLayout frameLayout;
        WebView webView = this.f11930f;
        if (webView != null) {
            FrameLayout frameLayout2 = this.f11929e;
            if (frameLayout2 != null) {
                frameLayout2.removeView(webView);
            }
            webView.destroy();
        }
        d dVar = this.f11931g;
        if (dVar != null && (frameLayout = this.f11929e) != null) {
            frameLayout.removeView(dVar);
        }
        this.f11930f = null;
        this.f11931g = null;
        this.f11932h.clear();
        this.f11934j = false;
        this.f11935k = false;
        this.f11936l = false;
    }

    public final void d(FrameLayout frameLayout) {
        frameLayout.setClipChildren(false);
        if (this.f11930f == null) {
            WebView webView = new WebView(this.f11925a);
            webView.getSettings().setJavaScriptEnabled(true);
            webView.setTranslationY(100000.0f);
            webView.setVisibility(8);
            webView.setWebViewClient(new y(this));
            webView.loadUrl(this.f11927c);
            this.f11930f = webView;
            d dVar = new d(this.f11925a, -16776961);
            dVar.setOnClickListener(new View.OnClickListener() { // from class: b43.x
                @Override // android.view.View.OnClickListener
                public final void onClick(View p06) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(p06);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/plugin/magicbrush/util/MBInspectorImpl$setupButton$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                    kotlin.jvm.internal.o.g(p06, "p0");
                    z zVar = this.f11922d;
                    zVar.f11936l = !zVar.f11936l;
                    m2.j("MBInspectorImpl", "onClick: isShow?" + zVar.f11936l, null);
                    WebView webView2 = zVar.f11930f;
                    kotlin.jvm.internal.o.d(webView2);
                    if (zVar.f11936l) {
                        if (!zVar.f11935k) {
                            zVar.f11935k = true;
                            a1.f(new s(zVar));
                        }
                        webView2.setVisibility(0);
                        webView2.setTranslationY(zVar.e());
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                        valueAnimatorOfFloat.addUpdateListener(new t(webView2, zVar));
                        valueAnimatorOfFloat.start();
                    } else {
                        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        valueAnimatorOfFloat2.addUpdateListener(new u(webView2, zVar));
                        valueAnimatorOfFloat2.start();
                    }
                    ie0.a.h(this, "com/tencent/mm/plugin/magicbrush/util/MBInspectorImpl$setupButton$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
            this.f11931g = dVar;
        }
        float f16 = a3.f181964e.getDisplayMetrics().density;
        ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        WebView webView2 = this.f11930f;
        if ((webView2 != null ? webView2.getParent() : null) != null) {
            WebView webView3 = this.f11930f;
            ViewGroup viewGroup = (ViewGroup) (webView3 != null ? webView3.getParent() : null);
            if (viewGroup != null) {
                viewGroup.removeView(this.f11930f);
            }
        }
        frameLayout.addView(this.f11930f, layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 8388693;
        layoutParams2.bottomMargin = (int) (85 * f16);
        layoutParams2.rightMargin = (int) (15 * f16);
        d dVar2 = this.f11931g;
        if ((dVar2 != null ? dVar2.getParent() : null) != null) {
            d dVar3 = this.f11931g;
            ViewGroup viewGroup2 = (ViewGroup) (dVar3 != null ? dVar3.getParent() : null);
            if (viewGroup2 != null) {
                viewGroup2.removeView(this.f11931g);
            }
        }
        frameLayout.addView(this.f11931g, layoutParams2);
    }

    public final float e() {
        return ((Number) ((oh5.n) this.f11928d).getValue()).floatValue();
    }
}
