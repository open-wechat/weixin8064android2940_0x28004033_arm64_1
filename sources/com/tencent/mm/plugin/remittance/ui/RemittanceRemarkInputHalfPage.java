package com.tencent.mm.plugin.remittance.ui;

import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.utils.WcPayTextApppearanceSpan;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u000b\u000fB)\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u00a2\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0003\u001a\u00020\u0002H\u0007J\b\u0010\u0004\u001a\u00020\u0002H\u0007\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/plugin/remittance/ui/RemittanceRemarkInputHalfPage;", "Landroidx/lifecycle/x;", "Loh5/f0;", "onActivityResume", "onActivityPause", "Lcom/tencent/mm/ui/MMActivity;", "context", "", "maxLimitLength", "", "placeorderReserves", "Lcom/tencent/mm/plugin/remittance/ui/f7;", "entryScene", "<init>", "(Lcom/tencent/mm/ui/MMActivity;ILjava/lang/String;Lcom/tencent/mm/plugin/remittance/ui/f7;)V", "com/tencent/mm/plugin/remittance/ui/g7", "plugin-wxpay_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class RemittanceRemarkInputHalfPage implements androidx.lifecycle.x {

    /* renamed from: d */
    public final MMActivity f148247d;

    /* renamed from: e */
    public final int f148248e;

    /* renamed from: f */
    public final String f148249f;

    /* renamed from: g */
    public final f7 f148250g;

    /* renamed from: h */
    public com.tencent.mm.ui.widget.dialog.o3 f148251h;

    /* renamed from: i */
    public final com.tencent.mm.ui.tools.z3 f148252i;

    /* renamed from: m */
    public int f148253m;

    /* renamed from: n */
    public String f148254n;

    public RemittanceRemarkInputHalfPage(MMActivity context, int i16, String str, f7 entryScene) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(entryScene, "entryScene");
        this.f148247d = context;
        this.f148248e = i16;
        this.f148249f = str;
        this.f148250g = entryScene;
        com.tencent.mm.ui.tools.z3 z3Var = new com.tencent.mm.ui.tools.z3(context);
        this.f148252i = z3Var;
        context.getLifecycle().a(this);
        z3Var.f197543b = new e7(this);
    }

    public final void a(String str, String str2, g7 callback) {
        f7 f7Var;
        int i16;
        boolean z16;
        kotlin.jvm.internal.o.g(callback, "callback");
        com.tencent.mm.ui.widget.dialog.o3 o3Var = this.f148251h;
        if (o3Var != null) {
            o3Var.z();
        }
        this.f148251h = new com.tencent.mm.ui.widget.dialog.o3(this.f148247d, 1, 2, false);
        ArrayList arrayList = new ArrayList();
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        com.tencent.mm.ui.widget.dialog.o3 o3Var2 = this.f148251h;
        if (o3Var2 != null) {
            if (eo.h.c(36)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceRemarkInputHalfPage", "[showDialog] version >= 16", null);
                o3Var2.y(16);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceRemarkInputHalfPage", "[showDialog] version < 16", null);
                o3Var2.y(48);
            }
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f148247d);
            View view = o3Var2.f198538g;
            kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type android.view.ViewGroup");
            View viewInflate = layoutInflaterFrom.inflate(R.layout.cee, (ViewGroup) view, false);
            kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) viewInflate;
            View viewFindViewById = viewGroup.findViewById(R.id.lwr);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            MMEditText mMEditText = (MMEditText) viewFindViewById;
            View viewFindViewById2 = viewGroup.findViewById(R.id.lwq);
            kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
            WeImageView weImageView = (WeImageView) viewFindViewById2;
            TextView textView = (TextView) viewGroup.findViewById(R.id.lws);
            View viewFindViewById3 = viewGroup.findViewById(R.id.lw_);
            kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
            LinearLayout linearLayout = (LinearLayout) viewFindViewById3;
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                mMEditText.setHint(str2);
            }
            o3Var2.f198535d.setOnKeyListener(new l7(o3Var2, this, mMEditText));
            com.tencent.mm.wallet_core.ui.r1.k(weImageView, is4.a.b(this.f148247d, 20));
            f7 f7Var2 = this.f148250g;
            f7 f7Var3 = f7.f148410d;
            if (f7Var2 == f7Var3) {
                f7Var = f7Var3;
                i16 = 0;
                linearLayout.setPadding(is4.a.b(this.f148247d, 0), is4.a.b(this.f148247d, 0), is4.a.b(this.f148247d, 6), is4.a.b(this.f148247d, 0));
                z16 = true;
            } else {
                f7Var = f7Var3;
                i16 = 0;
                z16 = false;
            }
            if (z16) {
                weImageView.setVisibility(i16);
                weImageView.setForeground(this.f148247d.getDrawable(R.drawable.ax3));
            } else {
                weImageView.setVisibility(8);
            }
            kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
            h0Var.f292782d = "";
            int length = str != null ? str.length() : 0;
            if (length > this.f148248e) {
                o3Var2.b(false);
                textView.setTextColor(this.f148247d.getResources().getColor(R.color.ac));
                textView.setVisibility(0);
            } else {
                o3Var2.b(true);
                textView.setVisibility(4);
            }
            weImageView.setOnClickListener(new o7(this, mMEditText, c0Var, h0Var, arrayList));
            String str3 = String.format("%s/%s", Arrays.copyOf(new Object[]{Integer.valueOf(length), Integer.valueOf(this.f148248e)}, 2));
            kotlin.jvm.internal.o.f(str3, "format(...)");
            textView.setText(str3);
            mMEditText.addTextChangedListener(new p7(textView, this, o3Var2, new kotlin.jvm.internal.c0(), c0Var, arrayList));
            if (!(str == null || str.length() == 0)) {
                mMEditText.setText(str);
                mMEditText.setSelection(str.length());
            }
            o3Var2.j(viewGroup);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            String str4 = this.f148254n;
            if (str4 == null || str4.length() == 0) {
                spannableStringBuilder.append((CharSequence) this.f148247d.getString(R.string.aeq));
            } else {
                spannableStringBuilder.append((CharSequence) this.f148254n);
            }
            spannableStringBuilder.setSpan(new WcPayTextApppearanceSpan(null, 0, 0, null, null), 0, spannableStringBuilder.length(), 18);
            o3Var2.q(spannableStringBuilder);
            com.tencent.mm.wallet_core.ui.r1.d(o3Var2.C);
            o3Var2.m(this.f148247d.getString(R.string.sg), this.f148247d.getString(R.string.x1));
            q7 q7Var = new q7(callback, h0Var, this, mMEditText, o3Var2);
            r7 r7Var = new r7(callback, mMEditText, h0Var, this, o3Var2, arrayList);
            o3Var2.D = q7Var;
            o3Var2.E = r7Var;
            com.tencent.mm.ui.tools.z3 z3Var = this.f148252i;
            if (z3Var != null) {
                z3Var.e();
            }
            o3Var2.A();
            rd5.u0 u0Var = rd5.t0.f344539d;
            s7 s7Var = new s7(mMEditText, weImageView);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(s7Var, 50L, false);
            if (this.f148250g == f7Var) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22750, 1, this.f148249f);
            }
        }
    }

    @androidx.lifecycle.l0(androidx.lifecycle.m.ON_PAUSE)
    public final void onActivityPause() {
        com.tencent.mm.ui.tools.z3 z3Var = this.f148252i;
        if (z3Var != null) {
            z3Var.d();
        }
    }

    @androidx.lifecycle.l0(androidx.lifecycle.m.ON_RESUME)
    public final void onActivityResume() {
        com.tencent.mm.ui.tools.z3 z3Var = this.f148252i;
        if (z3Var != null) {
            z3Var.e();
        }
    }
}
