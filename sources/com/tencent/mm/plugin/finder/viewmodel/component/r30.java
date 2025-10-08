package com.tencent.mm.plugin.finder.viewmodel.component;

import android.text.SpannableString;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMFragmentActivity;
import org.json.JSONException;
import wq4.kr2;

/* loaded from: classes2.dex */
public final class r30 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f127603d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f127604e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f127605f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ t40 f127606g;

    public r30(TextView textView, TextView textView2, TextView textView3, t40 t40Var) {
        this.f127603d = textView;
        this.f127604e = textView2;
        this.f127605f = textView3;
        this.f127606g = t40Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) throws JSONException {
        String str;
        kr2 kr2Var;
        kr2 kr2Var2;
        com.tencent.mm.plugin.finder.extension.reddot.ra raVar;
        com.tencent.mm.plugin.finder.extension.reddot.j9 j9Var = (com.tencent.mm.plugin.finder.extension.reddot.j9) obj;
        StringBuilder sb6 = new StringBuilder("[wxMessageEntrance] red=");
        sb6.append(j9Var != null && j9Var.f99557a);
        sb6.append(" ctrlType=");
        sb6.append((j9Var == null || (raVar = j9Var.f99559c) == null) ? null : Integer.valueOf(raVar.field_ctrInfo.f404135e));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SelfUIC", sb6.toString(), null);
        String str2 = (j9Var == null || (kr2Var2 = j9Var.f99558b) == null) ? null : kr2Var2.f403391z;
        if (!(str2 == null || str2.length() == 0)) {
            if (!kotlin.jvm.internal.o.b((j9Var == null || (kr2Var = j9Var.f99558b) == null) ? null : kr2Var.f403391z, k12.b.f285577e.m0())) {
                StringBuilder sb7 = new StringBuilder("return show this reddot ");
                sb7.append(j9Var != null ? j9Var.f99559c : null);
                com.tencent.mm.sdk.platformtools.m2.s("Finder.SelfUIC", sb7.toString(), null);
                return;
            }
        }
        boolean z16 = j9Var != null && j9Var.f99557a;
        TextView textView = this.f127604e;
        TextView textView2 = this.f127605f;
        TextView textView3 = this.f127603d;
        if (!z16) {
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            if (textView != null) {
                textView.setVisibility(8);
            }
            if (textView2 == null) {
                return;
            }
            textView2.setVisibility(8);
            return;
        }
        kr2 kr2Var3 = j9Var.f99558b;
        int i16 = kr2Var3 != null ? kr2Var3.f403373e : 0;
        int i17 = kr2Var3 != null ? kr2Var3.f403372d : 0;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SelfUIC", "wxMessageEntrance count:" + i16 + ",showType:" + i17, null);
        t40 t40Var = this.f127606g;
        if (i17 == 2) {
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            if (textView3 != null) {
                textView3.setText(com.tencent.mm.plugin.finder.assist.w2.a(i16));
            }
            textView3.setBackgroundResource(com.tencent.mm.ui.tools.tb.b(t40Var.getContext(), i16));
            textView3.setTextSize(0, is4.a.f(t40Var.getContext(), R.dimen.f37437ad3) * is4.a.m(t40Var.getContext()));
            if (textView != null) {
                textView.setVisibility(8);
            }
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
        } else if (i17 == 27) {
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            if (textView != null) {
                textView.setVisibility(0);
            }
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            bv4.m mVarC = bv4.n0.c(pp2.w5.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.w5 w5Var = (pp2.w5) mVarC;
            kr2 kr2Var4 = j9Var.f99558b;
            if (kr2Var4 == null || (str = kr2Var4.f403374f) == null) {
                str = "";
            }
            SpannableString spannableStringL2 = pp2.w5.L2(w5Var, str, (int) (textView2 != null ? textView2.getTextSize() : 0.0f), false, 4, null);
            if (textView2 != null) {
                textView2.setText(spannableStringL2);
            }
        }
        kr2 kr2VarG0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().G0("WxMessageEntry");
        com.tencent.mm.plugin.finder.extension.reddot.ra raVarI0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().I0("WxMessageEntry");
        if (kr2VarG0 == null || raVarI0 == null || kotlin.jvm.internal.o.b(raVarI0.field_tipsId, t40Var.Q)) {
            return;
        }
        String field_tipsId = raVarI0.field_tipsId;
        kotlin.jvm.internal.o.f(field_tipsId, "field_tipsId");
        t40Var.Q = field_tipsId;
        fk2.q2 q2Var = fk2.q2.f230565a;
        AppCompatActivity context = t40Var.getActivity();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
        fk2.q2.i(q2Var, "4", raVarI0, kr2VarG0, 1, jzVar != null ? jzVar.J3() : null, 0, null, 0, 0, 480, null);
    }
}
