package rs2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class o1 extends o0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p1 f349117c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(p1 p1Var) {
        super(p1Var);
        this.f349117c = p1Var;
    }

    @Override // rs2.o0, js2.f
    public View c(Context context, ViewGroup viewGroup, View view) {
        View viewInflate;
        n0 n0Var = this.f349117c.f349128z;
        if (p0.A) {
            m2.j("FTSTalkerMessageDataItem", "fts multi_msg_show_details enabled", null);
            viewInflate = LayoutInflater.from(context).inflate(R.layout.e7m, viewGroup, false);
            n0Var.f349102b = viewInflate.findViewById(R.id.mem);
            n0Var.f349106f = (TextView) viewInflate.findViewById(R.id.rte);
        } else {
            m2.j("FTSTalkerMessageDataItem", "fts multi_msg_show_details disabled", null);
            viewInflate = LayoutInflater.from(context).inflate(R.layout.bcg, viewGroup, false);
        }
        n0Var.f349103c = (ImageView) viewInflate.findViewById(R.id.a_4);
        n0Var.f349104d = (TextView) viewInflate.findViewById(R.id.kbq);
        n0Var.f349105e = (TextView) viewInflate.findViewById(R.id.jue);
        n0Var.f349101a = viewInflate.findViewById(R.id.d0v);
        n0Var.f349108h = (TextView) viewInflate.findViewById(R.id.o7z);
        n0Var.f349103c.getLayoutParams().width = is4.a.h(context, R.dimen.it);
        n0Var.f349103c.getLayoutParams().height = is4.a.h(context, R.dimen.it);
        n0Var.f349107g = (TextView) viewInflate.findViewById(R.id.hhi);
        n0Var.f349109i = (ImageView) viewInflate.findViewById(R.id.hhr);
        viewInflate.setTag(n0Var);
        return viewInflate;
    }

    @Override // rs2.o0, js2.f
    public boolean d(Context context, View view, js2.g gVar, Object... objArr) {
        return ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Na(this.f349117c.f283903a).b(context, view, gVar, objArr);
    }
}
