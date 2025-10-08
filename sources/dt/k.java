package dt;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.gk;
import vr.s1;

/* loaded from: classes7.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xn4.c0 f215877d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(xn4.c0 c0Var) {
        super(1);
        this.f215877d = c0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        CharSequence charSequenceDa;
        TextView it = (TextView) obj;
        kotlin.jvm.internal.o.g(it, "it");
        bv4.m mVarC = bv4.n0.c(s1.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        xn4.c0 c0Var = this.f215877d;
        String displayName = c0Var.getDisplayName();
        int type = c0Var.getType();
        String strR = wk5.i0.r(wk5.i0.t(c0Var.getContent(), "&lt;", "<", false, 4, null), "&gt;", ">", false);
        int i16 = l73.i.f296399a;
        Context context = it.getContext();
        int currentTextColor = it.getCurrentTextColor();
        float textSize = it.getPaint().getTextSize();
        StringBuilder sb6 = new StringBuilder();
        ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
        sb6.append((CharSequence) com.tencent.mm.pluginsdk.ui.span.a0.j(context, displayName, textSize));
        sb6.append("\uff1a");
        String strJ = l73.i.j(context, type, strR, false);
        qn4.c cVar = new qn4.c();
        cVar.fromXml(strR);
        if (x8.K0(strJ)) {
            Drawable drawableH = l73.i.h(context, type, cVar);
            gk.f(drawableH, currentTextColor);
            charSequenceDa = sb6;
            if (drawableH != null) {
                charSequenceDa = ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).da(context, sb6, drawableH, true);
            }
        } else {
            Drawable drawableH2 = l73.i.h(context, type, cVar);
            gk.f(drawableH2, currentTextColor);
            if (drawableH2 != null) {
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
                SpannableString spannableStringJ = com.tencent.mm.pluginsdk.ui.span.a0.j(context, strJ, textSize);
                ((w90.e) xVar).getClass();
                charSequenceDa = com.tencent.mm.pluginsdk.ui.span.a0.b(context, sb6, spannableStringJ, drawableH2, true, true);
            } else {
                ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
                sb6.append((CharSequence) com.tencent.mm.pluginsdk.ui.span.a0.j(context, strJ, textSize));
                charSequenceDa = sb6;
            }
        }
        it.setText(charSequenceDa);
        return oh5.f0.f319900a;
    }
}
