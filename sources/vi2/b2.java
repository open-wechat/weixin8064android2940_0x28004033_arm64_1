package vi2;

import android.content.res.Resources;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.view.rj;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.button.WeButton;
import com.tencent.neattextview.textview.view.NeatTextView;

/* loaded from: classes2.dex */
public final class b2 implements yo4.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p2 f382199a;

    public b2(p2 p2Var) {
        this.f382199a = p2Var;
    }

    @Override // yo4.g
    public final void a() throws Resources.NotFoundException {
        p2 p2Var = this.f382199a;
        p2Var.f382338g = true;
        if (1 == ((Number) p2Var.f382349u.getValue()).intValue()) {
            String string = p2Var.getActivity().getResources().getString(R.string.f47290ng0);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            hp2.j.f264186a.a(p2Var.getActivity(), ph5.b0.c(new hp2.f(2, R.color.Red_100, R.string.css, new g2(p2Var), null, 16, null)), string);
            return;
        }
        if (p2Var.K3()) {
            p2.B3(p2Var);
            return;
        }
        if (!p2Var.F3() || !p2Var.L3()) {
            int iIntValue = ((Number) ((o32.g) ((oh5.n) a20.N6).getValue()).p()).intValue();
            if (iIntValue == 1) {
                p2.B3(p2Var);
                return;
            }
            if (iIntValue == 2) {
                d05.e.launch$default(p2Var, null, null, new y1(p2Var, null), 3, null);
                return;
            }
            b32.j1 j1Var = p2Var.f382335d;
            if (j1Var == null) {
                kotlin.jvm.internal.o.o("locationWidget");
                throw null;
            }
            um2.b bVar = j1Var instanceof um2.b ? (um2.b) j1Var : null;
            if (bVar != null) {
                bVar.b();
                return;
            }
            return;
        }
        View viewInflate = ad.b(p2Var.getContext()).inflate(R.layout.bsu, (ViewGroup) null, false);
        TextView textView = (TextView) viewInflate.findViewById(R.id.qxk);
        if (textView != null) {
            sj.a(textView);
        }
        NeatTextView neatTextView = (NeatTextView) viewInflate.findViewById(R.id.qxh);
        if (neatTextView != null) {
            String string2 = p2Var.getContext().getResources().getString(R.string.eod);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            String string3 = p2Var.getContext().getResources().getString(R.string.eoe, string2);
            kotlin.jvm.internal.o.f(string3, "getString(...)");
            SpannableString spannableString = new SpannableString(string3);
            int I = wk5.n0.I(string3, string2, 0, false, 6, null);
            spannableString.setSpan(new rj(string3, p2Var.getContext().getResources().getColor(R.color.Link_100), p2Var.getContext().getResources().getColor(R.color.a9e), false, false, new h2(p2Var)), I, string2.length() + I, 17);
            neatTextView.b(spannableString);
        }
        CheckBox checkBox = (CheckBox) viewInflate.findViewById(R.id.hrk);
        ((FrameLayout) viewInflate.findViewById(R.id.f41503qt1)).setOnClickListener(new i2(checkBox));
        WeButton weButton = (WeButton) viewInflate.findViewById(R.id.b0e);
        WeButton weButton2 = (WeButton) viewInflate.findViewById(R.id.b0f);
        weButton.setText(p2Var.getContext().getResources().getString(R.string.cju));
        sj.a(weButton);
        weButton2.setText(p2Var.getContext().getResources().getString(R.string.f47327h95));
        sj.a(weButton2);
        weButton2.setOnClickListener(new j2(checkBox, p2Var));
        p2Var.O3(viewInflate, "groupbuy_share_plan_describe", 32);
        p2Var.O3(weButton2, "join_groupbuy_share_plan", 8);
        com.tencent.mm.ui.widget.dialog.v1 v1Var = new com.tencent.mm.ui.widget.dialog.v1(p2Var.getActivity());
        v1Var.k(viewInflate);
        weButton.setOnClickListener(new k2(v1Var));
        View viewFindViewById = viewInflate.findViewById(R.id.pnq);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new l2(v1Var));
        }
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.qxi);
        kotlin.jvm.internal.o.d(textView2);
        sj.a(textView2);
        textView2.setOnClickListener(new m2(v1Var, p2Var));
        v1Var.q();
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_POST_STORE_PROMOTE_DIALOG_SHOW_COUNT_INT_SYNC;
        rg0.j1.u().d().x(y2Var, Integer.valueOf(r2VarD.r(y2Var, 0) + 1));
    }
}
