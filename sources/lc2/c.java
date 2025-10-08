package lc2;

import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.w2;
import com.tencent.mm.ui.tools.tb;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import wq4.kr2;

/* loaded from: classes.dex */
public final class c extends q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ e f297448d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar) {
        super(1);
        this.f297448d = eVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.plugin.finder.extension.reddot.a it = (com.tencent.mm.plugin.finder.extension.reddot.a) obj;
        o.g(it, "it");
        e eVar = this.f297448d;
        eVar.getClass();
        if (it.f99557a) {
            kr2 kr2Var = it.f99558b;
            int i16 = kr2Var != null ? kr2Var.f403373e : 0;
            if ((kr2Var != null ? kr2Var.f403372d : 0) == 2) {
                TextView textView = eVar.f297451g;
                if (textView == null) {
                    o.o("numRedTv");
                    throw null;
                }
                textView.setVisibility(0);
                TextView textView2 = eVar.f297451g;
                if (textView2 == null) {
                    o.o("numRedTv");
                    throw null;
                }
                textView2.setText(w2.a(i16));
                TextView textView3 = eVar.f297451g;
                if (textView3 == null) {
                    o.o("numRedTv");
                    throw null;
                }
                ViewGroup viewGroup = eVar.f297456d;
                textView3.setBackgroundResource(tb.b(viewGroup.getContext(), i16));
                TextView textView4 = eVar.f297451g;
                if (textView4 == null) {
                    o.o("numRedTv");
                    throw null;
                }
                textView4.setTextSize(0, is4.a.f(viewGroup.getContext(), R.dimen.ad3) * is4.a.m(viewGroup.getContext()));
            } else {
                TextView textView5 = eVar.f297451g;
                if (textView5 == null) {
                    o.o("numRedTv");
                    throw null;
                }
                textView5.setVisibility(8);
            }
            xc2.e eVar2 = xc2.e.f422337a;
            xc2.b[] bVarArr = xc2.b.f422332d;
            String strValueOf = String.valueOf(14);
            xc2.a[] aVarArr = xc2.a.f422331d;
            eVar2.n(strValueOf, "LiveMentionLeft", 1);
        } else {
            TextView textView6 = eVar.f297451g;
            if (textView6 == null) {
                o.o("numRedTv");
                throw null;
            }
            textView6.setVisibility(8);
        }
        return f0.f319900a;
    }
}
