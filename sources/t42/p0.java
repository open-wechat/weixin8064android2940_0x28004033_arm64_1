package t42;

import android.graphics.Rect;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.kj;
import com.tencent.mm.ui.lj;

/* loaded from: classes2.dex */
public final class p0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f361147d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f361148e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kj f361149f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f1 f361150g;

    public p0(c75.s0 s0Var, TextView textView, kj kjVar, f1 f1Var) {
        this.f361147d = s0Var;
        this.f361148e = textView;
        this.f361149f = kjVar;
        this.f361150g = f1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c75.s0 s0Var = this.f361147d;
        int dimension = (int) s0Var.f20431e.getResources().getDimension(R.dimen.f36511cs);
        Rect rect = new Rect();
        TextView textView = this.f361148e;
        textView.getHitRect(rect);
        rect.top -= dimension;
        rect.bottom += dimension;
        rect.right += (int) s0Var.f20431e.getResources().getDimension(R.dimen.f36518cz);
        this.f361149f.a(new lj(rect, textView));
        com.tencent.mm.sdk.platformtools.m2.j(this.f361150g.f360899v, "countDownTv Rect: " + rect, null);
    }
}
