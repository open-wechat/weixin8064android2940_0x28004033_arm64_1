package com.tencent.mm.plugin.finder.live.widget;

import android.app.Activity;
import android.content.Context;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;

/* loaded from: classes.dex */
public final class fe extends d0 {
    public final Activity H;
    public final tb2.e I;

    /* renamed from: J, reason: collision with root package name */
    public di5.p f111805J;
    public View K;
    public View L;
    public View M;
    public TextView N;
    public TextView P;
    public EditText Q;
    public TextView R;
    public View S;
    public boolean T;
    public String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fe(Activity activity, tb2.e eVar) {
        super(activity, false, null, 0.0f, 12, null);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.H = activity;
        this.I = eVar;
        this.U = "";
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void A(View root) {
        ViewGroup.LayoutParams layoutParams;
        kotlin.jvm.internal.o.g(root, "root");
        this.K = root;
        this.L = root.findViewById(R.id.cgs);
        this.M = root.findViewById(R.id.dqn);
        this.N = (TextView) root.findViewById(R.id.dso);
        this.P = (TextView) root.findViewById(R.id.dsl);
        this.Q = (EditText) root.findViewById(R.id.k3n);
        this.R = (TextView) root.findViewById(R.id.c_x);
        this.S = root.findViewById(R.id.jpu);
        md2.k4.f304092a.Y2(this.Q, null, 6, 3, (48 & 16) != 0, (48 & 32) != 0 ? com.tencent.mm.ui.tools.o3.MODE_CHINESE_AS_2 : null, new ae(this));
        EditText editText = this.Q;
        if (editText != null) {
            editText.setOnFocusChangeListener(new be(this, editText));
        }
        View view = this.M;
        if (view != null) {
            view.setOnClickListener(new ce(this));
        }
        TextView textView = this.R;
        if (textView != null) {
            textView.setOnClickListener(new de(this));
        }
        TextView textView2 = this.N;
        if (textView2 != null) {
            com.tencent.mm.ui.oj.n0(textView2.getPaint());
        }
        EditText editText2 = this.Q;
        if (editText2 != null) {
            com.tencent.mm.ui.oj.n0(editText2.getPaint());
        }
        TextView textView3 = this.R;
        if (textView3 != null) {
            com.tencent.mm.ui.oj.n0(textView3.getPaint());
        }
        EditText editText3 = this.Q;
        String strValueOf = String.valueOf(editText3 != null ? editText3.getHint() : null);
        this.U = strValueOf;
        S(!(strValueOf.length() == 0));
        TextView textView4 = this.P;
        if (textView4 != null) {
            CharSequence text = textView4.getText();
            Context context = this.f111497e;
            String string = context.getString(R.string.dde);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            kotlin.jvm.internal.o.d(text);
            int I = wk5.n0.I(text, string, 0, false, 6, null);
            int length = string.length() + I;
            ee eeVar = new ee(this);
            SpannableString spannableString = new SpannableString(text);
            spannableString.setSpan(eeVar, I, length, 33);
            textView4.setText(spannableString);
            textView4.setHighlightColor(context.getResources().getColor(R.color.a9e));
            textView4.setMovementMethod(LinkMovementMethod.getInstance());
        }
        if (this.H.getResources().getConfiguration().orientation == 2) {
            View view2 = this.S;
            layoutParams = view2 != null ? view2.getLayoutParams() : null;
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = 0;
            return;
        }
        TextView textView5 = this.R;
        layoutParams = textView5 != null ? textView5.getLayoutParams() : null;
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin += com.tencent.mm.ui.ok.e(com.tencent.mm.sdk.platformtools.a3.f181960a);
    }

    public final void Q() {
        LiveMutableData liveMutableData;
        Context context;
        EditText editText = this.Q;
        if (editText != null) {
            editText.clearFocus();
        }
        InputMethodManager inputMethodManager = (InputMethodManager) ((editText == null || (context = editText.getContext()) == null) ? null : context.getSystemService("input_method"));
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(editText != null ? editText.getWindowToken() : null, 0);
        }
        d0.h(this, false, 1, null);
        if (this.T) {
            tb2.e eVar = this.I;
            if (eVar != null && (liveMutableData = ((zd2.k2) eVar.a(zd2.k2.class)).f443866f) != null) {
                liveMutableData.postValue(new zd2.i2(true, 0, 2, null));
            }
            this.T = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void R() throws android.content.res.Resources.NotFoundException {
        /*
            r6 = this;
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 7
            r5 = 0
            r0 = r6
            com.tencent.mm.plugin.finder.live.widget.d0.J(r0, r1, r2, r3, r4, r5)
            java.lang.String r0 = "2"
            qb2.nc r1 = qb2.nc.f334681a
            java.lang.Class<zd2.v0> r2 = zd2.v0.class
            androidx.lifecycle.c1 r1 = r1.i(r2)
            zd2.v0 r1 = (zd2.v0) r1
            if (r1 == 0) goto L1f
            boolean r1 = r1.W4()
            r2 = 1
            if (r1 != r2) goto L1f
            goto L20
        L1f:
            r2 = 0
        L20:
            r1 = 0
            java.lang.Class<yc2.h0> r3 = yc2.h0.class
            if (r2 == 0) goto L31
            bv4.m r2 = bv4.n0.c(r3)
            yc2.h0 r2 = (yc2.h0) r2
            yc2.i4 r3 = yc2.i4.Q
            r2.Mb(r3, r0, r1)
            goto L3e
        L31:
            bv4.m r2 = bv4.n0.c(r3)
            yc2.h0 r2 = (yc2.h0) r2
            yc2.a1 r3 = yc2.a1.f433727e
            r3 = 27
            r2.Na(r3, r0, r1)
        L3e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.fe.R():void");
    }

    public final void S(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveFansBuildWidget", "updateConfirmBtn canConfirm:" + z16, null);
        TextView textView = this.R;
        if (textView == null) {
            return;
        }
        textView.setEnabled(z16);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int n() {
        return R.layout.aqa;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int q() {
        return 8;
    }
}
