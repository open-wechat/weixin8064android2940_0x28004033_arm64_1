package oe2;

import android.view.animation.AlphaAnimation;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;

/* loaded from: classes3.dex */
public final class i3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final i3 f318968d = new i3();

    public i3() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        ij0.f fVar = new ij0.f();
        fVar.f270468b = true;
        fVar.f270467a = true;
        fVar.f270474h = R.color.BW_BG_19;
        a20 a20Var = a20.f118939a;
        fVar.f270472f = a20Var.M0();
        fVar.f270471e = a20Var.N0();
        fVar.f270476j = new AlphaAnimation(0.0f, 1.0f);
        return fVar.a();
    }
}
