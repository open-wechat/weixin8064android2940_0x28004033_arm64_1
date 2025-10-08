package sb2;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.style.ForegroundColorSpan;
import android.text.style.LeadingMarginSpan;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.lk;

/* loaded from: classes3.dex */
public final class f extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public static final f f354479d = new f();

    public f() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        CharSequence content = (CharSequence) obj;
        int iIntValue = ((Number) obj2).intValue();
        kotlin.jvm.internal.o.g(content, "content");
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = a3.f181960a;
        ((w90.e) xVar).getClass();
        com.tencent.mm.pluginsdk.ui.span.d0 d0Var = new com.tencent.mm.pluginsdk.ui.span.d0(com.tencent.mm.pluginsdk.ui.span.a0.i(context, content));
        h hVar = k.f354506i;
        Drawable drawableA = ud2.u.a(ud2.v.f372356f, hVar.b(), 0.0f, 0.0f, 6, null);
        String strB = hVar.b();
        float f16 = ud2.w.f372362k;
        d0Var.b(new ud2.v(drawableA, new ud2.w(strB, f16, f16, a3.f181960a.getResources().getColor(R.color.BW_100_Alpha_0_3), ud2.w.f372360i, a3.f181960a.getResources().getColor(R.color.ab0), ud2.w.f372361j, 0.0f, 128, null)), 0, hVar.b().length() + 0, 33);
        String string = d0Var.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        int iH = wk5.n0.H(string, '\n', 0, false, 6, null);
        if (iH != -1) {
            d0Var.b(new ForegroundColorSpan(Color.parseColor("#80ffffff")), iH, d0Var.toString().length(), 33);
        }
        if (iIntValue > 1) {
            d0Var.b(new LeadingMarginSpan.Standard(0, lk.a(a3.f181960a, 11)), 0, d0Var.length(), 33);
        }
        return d0Var;
    }
}
