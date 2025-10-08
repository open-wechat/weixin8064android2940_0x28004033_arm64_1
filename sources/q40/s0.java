package q40;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.v1;
import pp2.f5;

@cv4.b
/* loaded from: classes.dex */
public final class s0 extends bv4.w implements r40.h0 {
    public void aa(Context context, r40.l0 actionInfo) {
        ViewGroup.LayoutParams layoutParams;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(actionInfo, "actionInfo");
        v1 v1Var = new v1(context);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bso, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        ((f5) bv4.n0.c(f5.class)).getClass();
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.pe(viewInflate, "poi_info_from_qqmap_guide");
        aVar.Xd(viewInflate, null);
        aVar.ae(viewInflate, 0 | 32, 27051);
        View viewFindViewById = viewInflate.findViewById(R.id.c9x);
        kotlin.jvm.internal.o.e(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.bys);
        View viewFindViewById3 = viewInflate.findViewById(R.id.h5n);
        View viewFindViewById4 = viewInflate.findViewById(R.id.obc);
        kotlin.jvm.internal.o.e(viewFindViewById4, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView2 = (TextView) viewFindViewById4;
        viewFindViewById2.setOnClickListener(new q0(v1Var));
        textView.setOnClickListener(new r0(v1Var, this, context, actionInfo));
        float fQ = is4.a.q(context);
        if (!(fQ == 1.0f) && (layoutParams = viewFindViewById3.getLayoutParams()) != null) {
            int dimension = (int) (context.getResources().getDimension(R.dimen.df) * fQ);
            layoutParams.width = dimension;
            layoutParams.height = dimension;
            viewFindViewById3.setLayoutParams(layoutParams);
        }
        oj.o0(textView2.getPaint(), 0.8f);
        oj.o0(textView.getPaint(), 0.8f);
        v1Var.k(viewInflate);
        v1Var.q();
    }
}
