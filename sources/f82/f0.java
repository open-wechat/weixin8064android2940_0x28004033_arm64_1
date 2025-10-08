package f82;

import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import com.tencent.mm.sdk.platformtools.m2;
import y00.y0;

/* loaded from: classes3.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f227224d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d15.v f227225e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f227226f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f227227g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(y0 y0Var, d15.v vVar, di5.a aVar, long j16) {
        super(0);
        this.f227224d = y0Var;
        this.f227225e = vVar;
        this.f227226f = aVar;
        this.f227227g = j16;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j("FinderLiveSurfaceViewService", "handlePlayerInPlaying==frameShow", null);
        y0 y0Var = this.f227224d;
        if ((y0Var != null ? y0Var.f428607d : -1) != -1) {
            d15.v vVar = this.f227225e;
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
        di5.a aVar = this.f227226f;
        if (aVar != null) {
            aVar.invoke();
        }
        up2.e eVar = up2.g.f374700a;
        if (eVar != null) {
            eVar.i(this.f227227g);
        }
        return oh5.f0.f319900a;
    }
}
