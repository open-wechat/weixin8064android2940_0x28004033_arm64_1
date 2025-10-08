package rs2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fts.ui.e3;

/* loaded from: classes9.dex */
public class c0 extends js2.f {

    /* renamed from: b */
    public final /* synthetic */ d0 f348990b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(d0 d0Var) {
        super(d0Var);
        this.f348990b = d0Var;
    }

    @Override // js2.f
    public void b(Context context, js2.e eVar, js2.g gVar, Object... objArr) {
        b0 b0Var = (b0) eVar;
        View view = b0Var.f348975a;
        d0 d0Var = this.f348990b;
        e3.g(view, d0Var.f283906d);
        e3.a(d0Var.f349005r, b0Var.f348977c);
        e3.a(d0Var.f349006s, b0Var.f348978d);
        e3.i(context, b0Var.f348976b, null, ((d0) gVar).f349007t, R.raw.fts_default_img, true, 0, 0);
    }

    @Override // js2.f
    public View c(Context context, ViewGroup viewGroup, View view) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bbw, viewGroup, false);
        b0 b0Var = this.f348990b.f349010w;
        b0Var.f348976b = (ImageView) viewInflate.findViewById(R.id.a_4);
        b0Var.f348977c = (TextView) viewInflate.findViewById(R.id.odf);
        b0Var.f348978d = (TextView) viewInflate.findViewById(R.id.cut);
        b0Var.f348975a = viewInflate.findViewById(R.id.mem);
        viewInflate.setTag(b0Var);
        return viewInflate;
    }

    @Override // js2.f
    public boolean d(Context context, View view, js2.g gVar, Object... objArr) {
        return ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Na(this.f348990b.f283903a).b(context, view, gVar, objArr);
    }
}
