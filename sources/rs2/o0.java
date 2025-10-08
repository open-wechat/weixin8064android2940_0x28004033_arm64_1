package rs2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fts.ui.e3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import gl.n8;
import ox0.i2;
import r53.i3;

/* loaded from: classes9.dex */
public class o0 extends js2.f {

    /* renamed from: b */
    public final /* synthetic */ p0 f349116b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(p0 p0Var) {
        super(p0Var);
        this.f349116b = p0Var;
    }

    @Override // js2.f
    public void b(Context context, js2.e eVar, js2.g gVar, Object... objArr) {
        int i16;
        p0 p0Var = (p0) gVar;
        n0 n0Var = (n0) eVar;
        View view = n0Var.f349101a;
        p0 p0Var2 = this.f349116b;
        e3.h(view, p0Var2.f283906d);
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(n0Var.f349103c, p0Var.f349121s);
        e3.c(p0Var.f349123u, n0Var.f349105e, is4.a.f(context, R.dimen.b3) * is4.a.m(context));
        if (p0.A) {
            e3.c(p0Var.f349124v, n0Var.f349106f, is4.a.f(context, R.dimen.b3) * is4.a.m(context));
        }
        e3.c(p0Var.f349125w, n0Var.f349108h, is4.a.f(context, R.dimen.f9) * is4.a.m(context));
        TextView textView = n0Var.f349107g;
        if (textView != null) {
            textView.setVisibility(8);
        }
        ImageView imageView = n0Var.f349109i;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        if (nt0.b2.P(p0Var.f349121s)) {
            e3.c(((i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).Fa(context, p0Var.f349122t), n0Var.f349104d, is4.a.f(context, R.dimen.ia) * is4.a.m(context));
        } else if (d3.d4(p0Var.f349121s) || d3.g4(p0Var.f349121s)) {
            rg0.j1.i();
            d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().n(p0Var.f349121s, true);
            if (!x8.K0(((i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).Na(d3VarN.V0(), d3VarN.O0()))) {
                p0Var2.f349126x = "@" + ((i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).Na(d3VarN.V0(), d3VarN.O0());
            }
            e3.c(p0Var.f349122t, n0Var.f349104d, is4.a.f(context, R.dimen.ia) * is4.a.m(context));
            n8 n8VarGa = ((ox0.t1) ((mx0.y) bv4.n0.c(mx0.y.class))).ga(p0Var.f349121s);
            ImageView imageView2 = n0Var.f349109i;
            if (imageView2 == null || n8VarGa == null || !((i16 = n8VarGa.field_kefuType) == 2 || i16 == 3)) {
                e3.c(p0Var2.f349126x, n0Var.f349107g, is4.a.f(context, R.dimen.h2) * is4.a.m(context));
            } else {
                imageView2.setVisibility(0);
            }
        } else {
            e3.c(p0Var.f349122t, n0Var.f349104d, is4.a.f(context, R.dimen.ia) * is4.a.m(context));
        }
        if (n0Var.f349110j != null) {
            if (!((bw.j) ((bw.g1) bv4.n0.c(bw.g1.class))).ga(p0Var2.f349121s)) {
                n0Var.f349110j.setVisibility(8);
                return;
            }
            n0Var.f349110j.setVisibility(0);
            p0Var2.f349126x = "";
            String strBa = ((bw.j) ((bw.g1) bv4.n0.c(bw.g1.class))).Ba(p0Var2.f349121s);
            String strYa = ((bw.j) ((bw.g1) bv4.n0.c(bw.g1.class))).ya(p0Var2.f349121s);
            if (!x8.K0(strBa) && !x8.K0(strYa)) {
                p0Var2.f349126x = ((i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).Na(strBa, strYa);
            }
            if (x8.K0(p0Var2.f349126x)) {
                return;
            }
            if ("3552365301".equals(strBa)) {
                p0Var2.f349126x = "@" + p0Var2.f349126x;
            }
            e3.c(p0Var2.f349126x, n0Var.f349107g, is4.a.f(context, R.dimen.h2) * is4.a.m(context));
        }
    }

    @Override // js2.f
    public View c(Context context, ViewGroup viewGroup, View view) {
        View viewInflate;
        n0 n0Var = this.f349116b.f349128z;
        if (p0.A) {
            m2.j("FTSMessageDataItem", "fts multi_msg_show_details enabled", null);
            viewInflate = LayoutInflater.from(context).inflate(R.layout.e7m, viewGroup, false);
            n0Var.f349102b = viewInflate.findViewById(R.id.mem);
            n0Var.f349106f = (TextView) viewInflate.findViewById(R.id.rte);
        } else {
            m2.j("FTSMessageDataItem", "fts multi_msg_show_details disabled", null);
            viewInflate = LayoutInflater.from(context).inflate(R.layout.bcg, viewGroup, false);
        }
        n0Var.f349103c = (ImageView) viewInflate.findViewById(R.id.a_4);
        n0Var.f349104d = (TextView) viewInflate.findViewById(R.id.kbq);
        n0Var.f349105e = (TextView) viewInflate.findViewById(R.id.jue);
        n0Var.f349108h = (TextView) viewInflate.findViewById(R.id.o7z);
        n0Var.f349107g = (TextView) viewInflate.findViewById(R.id.hhi);
        n0Var.f349101a = viewInflate.findViewById(R.id.d0v);
        n0Var.f349109i = (ImageView) viewInflate.findViewById(R.id.hhr);
        n0Var.f349110j = (ImageView) viewInflate.findViewById(R.id.sj1);
        viewInflate.setTag(n0Var);
        return viewInflate;
    }

    @Override // js2.f
    public boolean d(Context context, View view, js2.g gVar, Object... objArr) {
        return ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Na(this.f349116b.f283903a).b(context, view, gVar, objArr);
    }
}
