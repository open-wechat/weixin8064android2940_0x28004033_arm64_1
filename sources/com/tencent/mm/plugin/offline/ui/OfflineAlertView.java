package com.tencent.mm.plugin.offline.ui;

import android.content.Context;
import android.os.CountDownTimer;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.ui.d7;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class OfflineAlertView extends LinearLayout {

    /* renamed from: n */
    public static final /* synthetic */ int f143688n = 0;

    /* renamed from: d */
    public int f143689d;

    /* renamed from: e */
    public View f143690e;

    /* renamed from: f */
    public ViewGroup f143691f;

    /* renamed from: g */
    public boolean f143692g;

    /* renamed from: h */
    public z f143693h;

    /* renamed from: i */
    public CountDownTimer f143694i;

    /* renamed from: m */
    public com.tencent.mm.pluginsdk.ui.span.x f143695m;

    public OfflineAlertView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f143689d = 0;
        this.f143690e = null;
        this.f143691f = null;
        this.f143692g = true;
        this.f143693h = null;
        c();
    }

    public void a() {
        ViewGroup viewGroup = this.f143691f;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        setVisibility(8);
        z zVar = this.f143693h;
        if (zVar != null) {
            i1 i1Var = (i1) zVar;
            i1Var.getClass();
            int i16 = WalletOfflineCoinPurseUI.f143701v2;
            WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = i1Var.f143835a;
            walletOfflineCoinPurseUI.getClass();
            ((e3) walletOfflineCoinPurseUI.component(e3.class)).B3();
        }
        CountDownTimer countDownTimer = this.f143694i;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        if (this.f143695m != null) {
            ((w90.e) ((x90.u) bv4.n0.c(x90.u.class))).ma(this.f143695m);
        }
        this.f143689d = 0;
        this.f143692g = true;
    }

    public final rf4.q0 b(rf4.r0 r0Var, String str) {
        Iterator it = ((ArrayList) r0Var.f345111f).iterator();
        while (it.hasNext()) {
            rf4.q0 q0Var = (rf4.q0) it.next();
            if (q0Var.f345101d.equals(str)) {
                return q0Var;
            }
        }
        return null;
    }

    public final void c() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.d78, this);
        this.f143690e = viewInflate;
        ViewGroup viewGroup = (ViewGroup) viewInflate.findViewById(R.id.khb);
        this.f143691f = viewGroup;
        viewGroup.setOnTouchListener(new p(this));
    }

    public boolean d(int i16) {
        int i17;
        if (!e() || i16 == (i17 = this.f143689d) || i16 == 1) {
            return true;
        }
        if (i16 == 2 && (i17 == 3 || i17 == 4 || i17 == 5)) {
            return true;
        }
        if ((i16 == 5 && i17 == 4) || i16 == 6 || i16 == 7) {
            return true;
        }
        if (i16 == 8 && (i17 == 5 || i17 == 4 || i17 == 2)) {
            return true;
        }
        return i16 == 3 ? i17 != 1 : i16 == 9 && (i17 == 4 || i17 == 5 || i17 == 2);
    }

    public boolean e() {
        return getVisibility() == 0;
    }

    public final void f(View view, View.OnClickListener onClickListener, int i16) {
        this.f143689d = i16;
        setVisibility(0);
        this.f143691f.removeAllViews();
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.d7j, this.f143691f, false);
        if (i16 == 6) {
            ((TextView) viewInflate.findViewById(R.id.s7)).setText(R.string.he0);
        } else if ((i16 == 3 || i16 == 1) && cv0.c.f((String) rg0.j1.u().d().l(274436, null))) {
            ((TextView) viewInflate.findViewById(R.id.s7)).setText(R.string.hea);
        }
        ViewGroup viewGroup = (ViewGroup) viewInflate.findViewById(R.id.m9c);
        if (viewGroup != null) {
            TextView textView = (TextView) viewInflate.findViewById(R.id.m9d);
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.m9b);
            ImageView imageView2 = (ImageView) viewInflate.findViewById(R.id.m9a);
            textView.setMaxWidth(((((is4.a.B(getContext()) - (is4.a.h(getContext(), R.dimen.cz) * 2)) - (is4.a.h(getContext(), R.dimen.cn) * 2)) - is4.a.h(getContext(), R.dimen.cn)) - is4.a.h(getContext(), R.dimen.dv)) - is4.a.h(getContext(), R.dimen.bl));
            viewGroup.post(new x(this, textView, imageView, imageView2));
            viewGroup.setForeground(getResources().getDrawable(R.drawable.ati));
            viewGroup.setOnClickListener(new y(this, view));
            com.tencent.mm.wallet_core.ui.r1.k(viewGroup, is4.a.h(getContext(), R.dimen.c9));
        }
        this.f143691f.addView(viewInflate);
        CheckBox checkBox = (CheckBox) viewInflate.findViewById(R.id.kip);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.kir);
        Button button = (Button) this.f143690e.findViewById(R.id.h5h);
        ViewGroup viewGroup2 = (ViewGroup) viewInflate.findViewById(R.id.kiq);
        viewGroup2.setVisibility(0);
        if (js4.d.b()) {
            checkBox.setBackgroundResource(R.drawable.ath);
        }
        com.tencent.mm.wallet_core.ui.r1.k(checkBox, 50);
        checkBox.setChecked(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String string = getContext().getString(R.string.he1);
        spannableStringBuilder.append((CharSequence) string);
        spannableStringBuilder.append((CharSequence) getContext().getString(R.string.he2));
        spannableStringBuilder.setSpan(new d7(7, new f(this)), string.length(), spannableStringBuilder.length(), 18);
        textView2.setText(spannableStringBuilder);
        textView2.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0(getContext()));
        textView2.setClickable(true);
        button.setSelected(false);
        button.setOnClickListener(new g(this, checkBox, onClickListener, viewGroup2, button));
        this.f143692g = false;
        view.post(new h(this, textView2, checkBox, view));
    }

    public void setBlurDockerView(ViewGroup viewGroup) {
    }

    public void setDialogState(z zVar) {
        this.f143693h = zVar;
    }

    public OfflineAlertView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f143689d = 0;
        this.f143690e = null;
        this.f143691f = null;
        this.f143692g = true;
        this.f143693h = null;
        c();
    }
}
