package j52;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.widget.RoundCornerConstraintLayout;
import tw4.u7;
import wq4.al1;

/* loaded from: classes.dex */
public final class x0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f277289a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f277290b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v1 f277291c;

    public x0(kotlin.jvm.internal.h0 h0Var, kotlin.jvm.internal.h0 h0Var2, v1 v1Var) {
        this.f277289a = h0Var;
        this.f277290b = h0Var2;
        this.f277291c = v1Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = (com.tencent.mm.ui.widget.dialog.r3) this.f277289a.f292782d;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        kotlinx.coroutines.o2.a((kotlinx.coroutines.q2) this.f277290b.f292782d, null, 1, null);
        int i16 = fVar.f66520a;
        v1 v1Var = this.f277291c;
        if (i16 == 0 && fVar.f66521b == 0) {
            long j16 = v1Var.H;
            long j17 = ((al1) fVar.f66523d).getLong(1);
            boolean z16 = j17 > j16;
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) v1Var.getContext(), 1, false);
            View viewInflate = View.inflate(v1Var.getContext(), R.layout.arw, null);
            kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type com.tencent.mm.ui.widget.RoundCornerConstraintLayout");
            RoundCornerConstraintLayout roundCornerConstraintLayout = (RoundCornerConstraintLayout) viewInflate;
            roundCornerConstraintLayout.C(lk.a(v1Var.getContext(), 12), lk.a(v1Var.getContext(), 12), 0.0f, 0.0f);
            roundCornerConstraintLayout.findViewById(R.id.f2a).setOnClickListener(new k1(i1Var));
            ((TextView) roundCornerConstraintLayout.findViewById(R.id.f1o)).setText(String.valueOf(j17));
            ((TextView) roundCornerConstraintLayout.findViewById(R.id.f1x)).setVisibility(z16 ? 0 : 8);
            ((TextView) roundCornerConstraintLayout.findViewById(R.id.f1x)).setOnClickListener(new l1(v1Var));
            ((TextView) roundCornerConstraintLayout.findViewById(R.id.f2c)).setText(z16 ? v1Var.getActivity().getString(R.string.dii) : v1Var.getActivity().getString(R.string.dih));
            ((TextView) roundCornerConstraintLayout.findViewById(R.id.f41209f30)).setText(z16 ? String.valueOf(j16) : String.valueOf(j16 - j17));
            TextView textView = (TextView) roundCornerConstraintLayout.findViewById(R.id.f1r);
            textView.setText(z16 ? v1Var.getActivity().getString(R.string.dix) : v1Var.getActivity().getString(R.string.diy));
            textView.setOnClickListener(new q1(i1Var, z16, v1Var, textView));
            i1Var.f198461i = new r1(i1Var, roundCornerConstraintLayout);
            i1Var.e(true);
            i1Var.u();
        } else {
            u7.m(v1Var.getActivity(), v1Var.getActivity().getString(R.string.dig));
        }
        return oh5.f0.f319900a;
    }
}
