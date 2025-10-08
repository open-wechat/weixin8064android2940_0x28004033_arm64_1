package rv2;

import android.view.View;
import android.widget.FrameLayout;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class d2 extends com.tencent.mm.plugin.webview.luggage.w1 {

    /* renamed from: u, reason: collision with root package name */
    public c2 f349785u;

    @Override // com.tencent.mm.plugin.webview.luggage.w1
    public void b() {
        super.b();
        c2 c2Var = this.f349785u;
        if (c2Var != null) {
            w2 w2Var = ((p2) c2Var).f349924a;
            if (w2Var.f350011n == 0) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - w2Var.f350011n;
            w2Var.f350011n = 0L;
            HashMap map = new HashMap();
            map.put("loading_time", Long.valueOf(jCurrentTimeMillis));
            w2Var.b(501, 41, map);
            w2Var.f350009i.f();
        }
    }

    @Override // com.tencent.mm.plugin.webview.luggage.w1
    public void d(int i16) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f172611d.getLayoutParams();
        layoutParams.topMargin = i16 - this.f172611d.getHeight();
        this.f172611d.setLayoutParams(layoutParams);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.w1
    public void e() {
        c2 c2Var = this.f349785u;
        if (c2Var != null) {
            p2 p2Var = (p2) c2Var;
            p2Var.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            w2 w2Var = p2Var.f349924a;
            w2Var.f350011n = jCurrentTimeMillis;
            w2Var.f350009i.e();
            w2Var.postDelayed(new o2(p2Var), 400L);
        }
    }

    @Override // com.tencent.mm.plugin.webview.luggage.w1
    public void f(View view, View view2) {
        super.f(view, view2);
        setPullDownBackgroundColor(-1);
    }

    public void setOnPullDownListener(c2 c2Var) {
        this.f349785u = c2Var;
    }
}
