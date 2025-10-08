package jk2;

import android.widget.TextView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import pp2.v5;

/* loaded from: classes2.dex */
public final class o extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ v5 f280597d;

    /* renamed from: e */
    public final /* synthetic */ m0 f280598e;

    /* renamed from: f */
    public final /* synthetic */ di5.l f280599f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(v5 v5Var, m0 m0Var, di5.l lVar) {
        super(2);
        this.f280597d = v5Var;
        this.f280598e = m0Var;
        this.f280599f = lVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        TextView textView = (TextView) obj;
        WeImageView floatIv = (WeImageView) obj2;
        kotlin.jvm.internal.o.g(floatIv, "floatIv");
        if (textView != null) {
            textView.setAlpha(0.0f);
        }
        v5 v5Var = this.f280597d;
        v5Var.getClass();
        this.f280598e.ga(floatIv, v5Var);
        this.f280599f.invoke(pn2.f0.f329013a.f(floatIv, (48 & 2) != 0 ? 1.0f : 1.4f, (48 & 4) != 0 ? null : v5Var.f329608i, (48 & 8) != 0 ? false : true, (48 & 16) != 0 ? 0.0f : 0.0f, (48 & 32) != 0 ? 500L : 0L));
        return oh5.f0.f319900a;
    }
}
