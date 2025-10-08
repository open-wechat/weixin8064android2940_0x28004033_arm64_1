package f82;

import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import y00.y0;

/* loaded from: classes4.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f227215d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d15.v f227216e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f227217f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(y0 y0Var, d15.v vVar, long j16) {
        super(0);
        this.f227215d = y0Var;
        this.f227216e = vVar;
        this.f227217f = j16;
    }

    @Override // di5.a
    public Object invoke() {
        y0 y0Var = this.f227215d;
        if ((y0Var != null ? y0Var.f428607d : -1) != -1) {
            d15.v vVar = this.f227216e;
            d15.g gVar = vVar.f207550a;
            Window window = gVar.f207481c;
            if (window == null) {
                window = gVar.f207480b;
            }
            if (window != null) {
                View view = new View(window.getContext());
                view.setBackgroundColor(y0Var != null ? y0Var.f428607d : 0);
                View decorView = window.getDecorView();
                FrameLayout frameLayout = decorView instanceof FrameLayout ? (FrameLayout) decorView : null;
                if (frameLayout != null) {
                    frameLayout.addView(view, new FrameLayout.LayoutParams(-1, -1));
                }
                vVar.f207553d = view;
            }
        }
        up2.e eVar = up2.g.f374700a;
        if (eVar != null) {
            eVar.i(this.f227217f);
        }
        return oh5.f0.f319900a;
    }
}
