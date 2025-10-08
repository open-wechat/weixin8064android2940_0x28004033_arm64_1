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

/* loaded from: classes9.dex */
public class s extends o0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t f349149c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(t tVar) {
        super(tVar);
        this.f349149c = tVar;
    }

    @Override // rs2.o0, js2.f
    public void b(Context context, js2.e eVar, js2.g gVar, Object... objArr) {
        t tVar = (t) gVar;
        n0 n0Var = (n0) eVar;
        e3.h(n0Var.f349101a, this.f349149c.f283906d);
        if (x8.K0(tVar.f349119q.f233147g)) {
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(n0Var.f349103c, tVar.f349119q.f233145e);
        } else {
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(n0Var.f349103c, tVar.f349119q.f233147g);
        }
        e3.a(tVar.C, n0Var.f349104d);
        e3.a(tVar.f349123u, n0Var.f349105e);
        e3.a(tVar.f349125w, n0Var.f349108h);
    }

    @Override // rs2.o0, js2.f
    public View c(Context context, ViewGroup viewGroup, View view) {
        View viewInflate;
        n0 n0Var = this.f349149c.f349128z;
        if (p0.A) {
            m2.j("FTSConvTalkerMessageDataItem", "fts multi_msg_show_details enabled", null);
            viewInflate = LayoutInflater.from(context).inflate(R.layout.e7m, viewGroup, false);
            n0Var.f349102b = viewInflate.findViewById(R.id.mem);
            n0Var.f349106f = (TextView) viewInflate.findViewById(R.id.rte);
        } else {
            m2.j("FTSConvTalkerMessageDataItem", "fts multi_msg_show_details disabled", null);
            viewInflate = LayoutInflater.from(context).inflate(R.layout.bcg, viewGroup, false);
        }
        n0Var.f349103c = (ImageView) viewInflate.findViewById(R.id.a_4);
        n0Var.f349104d = (TextView) viewInflate.findViewById(R.id.kbq);
        n0Var.f349105e = (TextView) viewInflate.findViewById(R.id.jue);
        n0Var.f349101a = viewInflate.findViewById(R.id.d0v);
        n0Var.f349108h = (TextView) viewInflate.findViewById(R.id.o7z);
        n0Var.f349103c.getLayoutParams().width = is4.a.h(context, R.dimen.it);
        n0Var.f349103c.getLayoutParams().height = is4.a.h(context, R.dimen.it);
        viewInflate.setTag(n0Var);
        return viewInflate;
    }
}
