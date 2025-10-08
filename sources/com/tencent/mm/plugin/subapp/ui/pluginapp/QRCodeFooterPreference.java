package com.tencent.mm.plugin.subapp.ui.pluginapp;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.g5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.base.preference.Preference;
import di5.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import nt0.n8;
import nt0.w1;
import wk5.n0;
import x24.k0;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\b\u0004\u0010\u000b\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/plugin/subapp/ui/pluginapp/QRCodeFooterPreference;", "Lcom/tencent/mm/ui/base/preference/Preference;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class QRCodeFooterPreference extends Preference {
    public ImageView K;
    public TextView L;
    public View M;
    public FrameLayout N;
    public View.OnClickListener P;
    public a Q;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public QRCodeFooterPreference(Context context) {
        this(context, null);
        o.g(context, "context");
    }

    public static final float T(QRCodeFooterPreference qRCodeFooterPreference) {
        TextView textView = qRCodeFooterPreference.L;
        if (textView == null) {
            return 0.0f;
        }
        int iH = n0.H(textView.getText().toString(), ':', 0, false, 6, null);
        SpannableString spannableString = new SpannableString(textView.getText());
        int i16 = iH + 2;
        spannableString.setSpan(new BackgroundColorSpan(qRCodeFooterPreference.f186180d.getResources().getColor(R.color.agr)), i16, textView.getText().length(), 33);
        textView.setText(spannableString);
        return textView.getPaint().measureText(n0.q0(spannableString.subSequence(i16, spannableString.length()).toString()).toString());
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        this.K = (ImageView) view.findViewById(R.id.svi);
        this.L = (TextView) view.findViewById(R.id.svg);
        this.M = view.findViewById(R.id.svh);
        this.N = (FrameLayout) view.findViewById(R.id.svf);
        long jK = w1.k();
        StringBuilder sb6 = new StringBuilder();
        long j16 = 2 & jK;
        sb6.append(j16);
        sb6.append(",extstatus:");
        sb6.append(jK);
        m2.j("MicroMsg.QRCodeFooterPreference", sb6.toString(), null);
        if (j16 != 0) {
            m2.j("MicroMsg.QRCodeFooterPreference", "hide find_friends_bottom_qr_code_info", null);
            View viewFindViewById = view.findViewById(R.id.sve);
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList.add(4);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/subapp/ui/pluginapp/QRCodeFooterPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/subapp/ui/pluginapp/QRCodeFooterPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            TextView textView = this.L;
            if (textView == null) {
                return;
            }
            textView.setVisibility(4);
            return;
        }
        m2.j("MicroMsg.QRCodeFooterPreference", "setUpViewsShowing", null);
        h0 h0Var = new h0();
        h0Var.f292782d = "";
        h0 h0Var2 = new h0();
        h0Var2.f292782d = "";
        String strS = w1.s();
        String strD = w1.d();
        String strH = g5.h((String) n8.b().q().l(6, null));
        boolean zK0 = x8.K0(strD);
        Context context = this.f186180d;
        if (!zK0) {
            String string = context.getString(R.string.ndg, strD);
            o.f(string, "getString(...)");
            h0Var.f292782d = string;
            o.d(strD);
            h0Var2.f292782d = strD;
        } else if (!d3.y3(strS)) {
            String string2 = context.getString(R.string.ndg, strS);
            o.f(string2, "getString(...)");
            h0Var.f292782d = string2;
            o.d(strS);
            h0Var2.f292782d = strS;
        } else if (!x8.K0(strH)) {
            String string3 = context.getString(R.string.ndh, g5.e(strH));
            o.f(string3, "getString(...)");
            h0Var.f292782d = string3;
            h0Var2.f292782d = strH;
        }
        TextView textView2 = this.L;
        if (textView2 != null) {
            textView2.setText((CharSequence) h0Var.f292782d);
        }
        TextView textView3 = this.L;
        if (textView3 != null) {
            textView3.setOnLongClickListener(new k0(this, h0Var2, h0Var));
        }
        a aVar = this.Q;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public QRCodeFooterPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QRCodeFooterPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.G = R.layout.e_l;
    }
}
