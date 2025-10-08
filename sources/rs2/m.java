package rs2;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fts.ui.e3;

/* loaded from: classes9.dex */
public class m extends js2.f {

    /* renamed from: b */
    public final /* synthetic */ o f349087b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(o oVar) {
        super(oVar);
        this.f349087b = oVar;
    }

    @Override // js2.f
    public void b(Context context, js2.e eVar, js2.g gVar, Object... objArr) {
        ImageSpan imageSpanYa;
        n nVar = (n) eVar;
        o oVar = this.f349087b;
        e3.b(oVar.f349047q, nVar.f349097b);
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(nVar.f349098c, oVar.f349111v);
        ja0.k0 k0Var = (ja0.k0) bv4.n0.c(ja0.k0.class);
        String str = oVar.f349111v;
        CharSequence displayName = oVar.f349112w;
        float fH = is4.a.h(context, R.dimen.cz);
        ia0.f1 f1Var = (ia0.f1) k0Var;
        f1Var.getClass();
        kotlin.jvm.internal.o.g(displayName, "displayName");
        if (!(str == null || str.length() == 0)) {
            if (!(displayName.length() == 0)) {
                s44.c cVar = s44.c.DEFAULT;
                if (f1Var.Ca(cVar, str) && (imageSpanYa = f1Var.ya(null, str, cVar, fH)) != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(displayName);
                    spannableStringBuilder.append((CharSequence) " ");
                    spannableStringBuilder.setSpan(imageSpanYa, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 34);
                    displayName = spannableStringBuilder;
                }
            }
        }
        e3.a(displayName, nVar.f349100e);
        nVar.f349096a.setBackgroundResource(R.drawable.q2);
        nVar.f349096a.setOnClickListener(new l(this, context));
    }

    @Override // js2.f
    public View c(Context context, ViewGroup viewGroup, View view) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bby, viewGroup, false);
        n nVar = this.f349087b.f349115z;
        nVar.f349096a = viewInflate.findViewById(R.id.gzi);
        nVar.f349097b = (TextView) viewInflate.findViewById(R.id.gzf);
        nVar.f349099d = viewInflate.findViewById(R.id.knz);
        nVar.f349098c = (ImageView) viewInflate.findViewById(R.id.a_4);
        nVar.f349100e = (TextView) viewInflate.findViewById(R.id.kbq);
        viewInflate.setTag(nVar);
        return viewInflate;
    }

    @Override // js2.f
    public boolean d(Context context, View view, js2.g gVar, Object... objArr) {
        return false;
    }
}
