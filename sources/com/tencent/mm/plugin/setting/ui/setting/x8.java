package com.tencent.mm.plugin.setting.ui.setting;

import android.content.res.Resources;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;

/* loaded from: classes6.dex */
public final class x8 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public String f152184d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f152185e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f152186f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x8(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f152184d = "";
        this.f152186f = oh5.h.a(new v8(this));
    }

    public static final void I3(x8 x8Var) {
        String strJ3;
        if (x8Var.f152185e) {
            strJ3 = x8Var.f152184d;
        } else {
            String str = x8Var.f152184d;
            if (str == null) {
                str = "";
            }
            strJ3 = x8Var.J3(str);
        }
        int i16 = x8Var.f152185e ? R.string.o78 : R.string.o7k;
        hl.m2 m2VarK3 = x8Var.K3();
        if (m2VarK3.f262802b == null) {
            m2VarK3.f262802b = (TextView) m2VarK3.f262801a.findViewById(R.id.sfh);
        }
        m2VarK3.f262802b.setText(strJ3);
        hl.m2 m2VarK32 = x8Var.K3();
        if (m2VarK32.f262803c == null) {
            m2VarK32.f262803c = (TextView) m2VarK32.f262801a.findViewById(R.id.tvl);
        }
        TextView textView = m2VarK32.f262803c;
        kotlin.jvm.internal.o.d(textView);
        x8Var.L3(textView, i16, new w8(x8Var));
    }

    public final String J3(String str) {
        int iH = wk5.n0.H(str, '@', 0, false, 6, null);
        if (iH <= 1) {
            return str;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str.charAt(0));
        sb6.append("****");
        sb6.append(str.charAt(iH - 1));
        sb6.append('@');
        String strSubstring = str.substring(iH + 1);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        sb6.append(strSubstring);
        return sb6.toString();
    }

    public final hl.m2 K3() {
        return (hl.m2) ((oh5.n) this.f152186f).getValue();
    }

    public final void L3(TextView textView, int i16, di5.a aVar) throws Resources.NotFoundException {
        String string = getString(i16);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
        spannableStringBuilder.setSpan(new t8(aVar), 0, string.length(), 18);
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        textView.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0(baseMvvmActivityC3 != null ? baseMvvmActivityC3.getContext() : null));
        textView.setClickable(true);
        textView.setText(spannableStringBuilder);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.eb8;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        this.f152184d = getIntent().getStringExtra("BINDED_EMAIL");
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 != null) {
            baseMvvmActivityC3.setMMTitle("");
        }
        BaseMvvmActivity baseMvvmActivityC32 = C3();
        if (baseMvvmActivityC32 != null) {
            baseMvvmActivityC32.setActionbarColor(getColor(R.color.aaw));
        }
        BaseMvvmActivity baseMvvmActivityC33 = C3();
        if (baseMvvmActivityC33 != null) {
            baseMvvmActivityC33.setBackBtn(new p8(this), R.raw.actionbar_icon_dark_back);
        }
        hl.m2 m2VarK3 = K3();
        if (m2VarK3.f262802b == null) {
            m2VarK3.f262802b = (TextView) m2VarK3.f262801a.findViewById(R.id.sfh);
        }
        TextView textView = m2VarK3.f262802b;
        String str = this.f152184d;
        textView.setText(J3(str != null ? str : ""));
        textView.setTextAlignment(4);
        textView.setMaxLines(2);
        textView.setBreakStrategy(0);
        textView.getViewTreeObserver().addOnGlobalLayoutListener(new q8(textView));
        hl.m2 m2VarK32 = K3();
        if (m2VarK32.f262803c == null) {
            m2VarK32.f262803c = (TextView) m2VarK32.f262801a.findViewById(R.id.tvl);
        }
        TextView textView2 = m2VarK32.f262803c;
        kotlin.jvm.internal.o.d(textView2);
        L3(textView2, R.string.o7k, new r8(this));
        hl.m2 m2VarK33 = K3();
        if (m2VarK33.f262804d == null) {
            m2VarK33.f262804d = (Button) m2VarK33.f262801a.findViewById(R.id.kao);
        }
        m2VarK33.f262804d.setOnClickListener(new s8(this));
    }
}
