package oe2;

import android.view.animation.AlphaAnimation;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;

/* loaded from: classes15.dex */
public final class g2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final g2 f318947d = new g2();

    public g2() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        ij0.f fVar = new ij0.f();
        fVar.f270468b = true;
        fVar.f270467a = true;
        fVar.f270474h = R.color.f35353u;
        a20 a20Var = a20.f118939a;
        fVar.f270472f = ((Number) a20Var.p().p()).intValue();
        fVar.f270471e = ((Number) a20Var.q().p()).intValue();
        fVar.f270476j = new AlphaAnimation(0.0f, 1.0f);
        return fVar.a();
    }
}
