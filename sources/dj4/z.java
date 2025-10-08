package dj4;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI;
import com.tencent.mm.sdk.platformtools.f8;
import java.lang.ref.WeakReference;

/* loaded from: classes13.dex */
public class z extends f8 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f212035h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ej4.a f212036i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f212037j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ c0 f212038k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(c0 c0Var, long j16, Boolean bool, int i16, ej4.a aVar, boolean z16) {
        super(j16, bool);
        this.f212038k = c0Var;
        this.f212035h = i16;
        this.f212036i = aVar;
        this.f212037j = z16;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        b0 b0VarE;
        WeakReference weakReference;
        View view;
        ViewGroup viewGroupC;
        c0 c0Var = this.f212038k;
        int i16 = c0Var.f211983d;
        int i17 = this.f212035h;
        boolean z16 = false;
        if (i17 != i16 && (b0VarE = c0Var.e(i17)) != null && (weakReference = b0VarE.f211971a) != null && (view = (View) weakReference.get()) != null) {
            c0Var.f211984e = i17;
            int i18 = b0VarE.f211973c;
            ViewGroup viewGroupC2 = c0Var.c(i18);
            b0 b0VarE2 = c0Var.e(i18);
            if (b0VarE2 != null && (viewGroupC = c0Var.c(b0VarE2.f211973c)) != null) {
                View view2 = (View) weakReference.get();
                if (view2 != null) {
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    layoutParams.width = -1;
                    layoutParams.height = -1;
                    view2.setLayoutParams(layoutParams);
                }
                c0Var.f211984e = b0VarE2.f211972b;
                b0VarE = b0VarE2;
                viewGroupC2 = viewGroupC;
            }
            if (viewGroupC2 != null) {
                view = (View) b0VarE.f211971a.get();
                viewGroupC2.addView(c0Var.f211986g, viewGroupC2.indexOfChild(view));
                viewGroupC2.removeView(view);
            }
            c0Var.f211985f = new float[]{view.getX(), view.getY(), view.getWidth(), view.getHeight(), b0VarE.f211974d};
            BaseSearchWebViewUI baseSearchWebViewUI = (BaseSearchWebViewUI) c0Var.f211988i;
            baseSearchWebViewUI.t9();
            baseSearchWebViewUI.H3 = view;
            ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(-1, -1);
            ViewGroup viewGroup = (ViewGroup) baseSearchWebViewUI.getWindow().getDecorView();
            viewGroup.addView(view, layoutParams2);
            view.setX(0.0f);
            view.setY(0.0f);
            if (eo.h.a(19)) {
                viewGroup.setSystemUiVisibility(2);
            } else {
                viewGroup.setSystemUiVisibility(4098);
            }
            baseSearchWebViewUI.getWindow().addFlags(1024);
            if (this.f212037j) {
                baseSearchWebViewUI.setRequestedOrientation(0);
            }
            c0Var.f211983d = i17;
            c0Var.f211987h = this.f212036i;
            z16 = true;
        }
        return Boolean.valueOf(z16);
    }
}
