package com.tencent.mm.ui.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.kk;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class g0 extends Dialog implements DialogInterface {
    public ViewGroup A;
    public LinearLayout B;
    public ViewGroup C;
    public View D;
    public boolean E;
    public boolean F;
    public Animation G;
    public Animation H;
    public Animation I;

    /* renamed from: J */
    public Animation f198400J;
    public d0 K;
    public DialogInterface.OnDismissListener L;
    public i M;

    /* renamed from: d */
    public final Context f198401d;

    /* renamed from: e */
    public LinearLayout f198402e;

    /* renamed from: f */
    public LinearLayout f198403f;

    /* renamed from: g */
    public Button f198404g;

    /* renamed from: h */
    public Button f198405h;

    /* renamed from: i */
    public TextView f198406i;

    /* renamed from: m */
    public TextView f198407m;

    /* renamed from: n */
    public TextView f198408n;

    /* renamed from: o */
    public TextView f198409o;

    /* renamed from: p */
    public TextView f198410p;

    /* renamed from: q */
    public TextView f198411q;

    /* renamed from: r */
    public EditText f198412r;

    /* renamed from: s */
    public CheckBox f198413s;

    /* renamed from: t */
    public ImageView f198414t;

    /* renamed from: u */
    public ImageView f198415u;

    /* renamed from: v */
    public View f198416v;

    /* renamed from: w */
    public View f198417w;

    /* renamed from: x */
    public LinearLayout f198418x;

    /* renamed from: y */
    public ViewStub f198419y;

    /* renamed from: z */
    public LinearLayout f198420z;

    public g0(Context context) {
        super(context, R.style.wd);
        this.E = false;
        this.F = false;
        this.f198401d = context;
        j(context);
    }

    public static void b(g0 g0Var, Animation animation) {
        LinearLayout linearLayout = g0Var.f198420z;
        if (linearLayout != null) {
            linearLayout.startAnimation(animation);
        }
        LinearLayout linearLayout2 = g0Var.B;
        if (linearLayout2 != null) {
            linearLayout2.startAnimation(animation);
        }
        TextView textView = g0Var.f198411q;
        if (textView != null && g0Var.E) {
            textView.startAnimation(animation);
        }
        EditText editText = g0Var.f198412r;
        if (editText != null) {
            if (g0Var.F) {
                editText.startAnimation(animation);
            } else {
                editText.setVisibility(8);
            }
        }
    }

    public static void d(g0 g0Var, a aVar) {
        View viewInflate = View.inflate(g0Var.f198401d, R.layout.zy, null);
        g0Var.f198405h = (Button) viewInflate.findViewById(R.id.mm_alert_cancel_btn);
        Button button = (Button) viewInflate.findViewById(R.id.mm_alert_ok_btn);
        g0Var.f198404g = button;
        button.setVisibility(0);
        g0Var.f198404g.setText(aVar.f198338v);
        int i16 = aVar.W;
        if (i16 != 0) {
            g0Var.f198404g.setTextColor(i16);
        }
        g0Var.f198404g.setOnClickListener(new y(g0Var, aVar));
        g0Var.f198405h.setVisibility(0);
        g0Var.f198405h.setText(aVar.f198339w);
        int i17 = aVar.V;
        if (i17 != 0) {
            g0Var.f198405h.setTextColor(i17);
        }
        g0Var.f198405h.setOnClickListener(new z(g0Var, aVar));
        g0Var.q(viewInflate, new LinearLayout.LayoutParams(-1, -1));
    }

    private void j(Context context) {
        Context context2 = this.f198401d;
        LinearLayout linearLayout = (LinearLayout) View.inflate(context2, R.layout.bxt, null);
        this.f198402e = linearLayout;
        this.f198403f = (LinearLayout) linearLayout.findViewById(R.id.s4);
        this.f198404g = (Button) this.f198402e.findViewById(R.id.mm_alert_ok_btn);
        this.f198405h = (Button) this.f198402e.findViewById(R.id.mm_alert_cancel_btn);
        this.f198406i = (TextView) this.f198402e.findViewById(R.id.jlo);
        this.f198407m = (TextView) this.f198402e.findViewById(R.id.jlq);
        this.f198408n = (TextView) this.f198402e.findViewById(R.id.jlg);
        this.f198409o = (TextView) this.f198402e.findViewById(R.id.jll);
        this.f198410p = (TextView) this.f198402e.findViewById(R.id.jlk);
        this.f198411q = (TextView) this.f198402e.findViewById(R.id.c_f);
        this.f198412r = (EditText) this.f198402e.findViewById(R.id.c_l);
        this.f198413s = (CheckBox) this.f198402e.findViewById(R.id.c__);
        this.f198414t = (ImageView) this.f198402e.findViewById(R.id.jlj);
        this.f198415u = (ImageView) this.f198402e.findViewById(R.id.d0v);
        this.f198418x = (LinearLayout) this.f198402e.findViewById(R.id.jlp);
        this.f198419y = (ViewStub) this.f198402e.findViewById(R.id.oco);
        this.f198420z = (LinearLayout) this.f198402e.findViewById(R.id.jlh);
        this.A = (ViewGroup) this.f198402e.findViewById(R.id.jl5);
        this.D = this.f198402e.findViewById(R.id.jl_);
        this.B = (LinearLayout) this.f198402e.findViewById(R.id.jlc);
        this.C = (ViewGroup) this.f198402e.findViewById(R.id.ocn);
        setCanceledOnTouchOutside(true);
        this.G = AnimationUtils.loadAnimation(context2, R.anim.k);
        this.H = AnimationUtils.loadAnimation(context2, R.anim.k);
        this.I = AnimationUtils.loadAnimation(context2, R.anim.l);
        this.f198400J = AnimationUtils.loadAnimation(context2, R.anim.l);
    }

    public void A(View view, int i16) {
        this.f198416v = view;
        if (view != null) {
            this.f198420z.setVisibility(0);
            this.B.setVisibility(0);
            this.B.removeAllViews();
            this.B.setGravity(1);
            this.B.addView(this.f198416v, new LinearLayout.LayoutParams(i16, i16));
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            new Handler(Looper.getMainLooper()).post(new q(this));
            kk.b("MicroMsg.MMAlertDialog", "dialog dismiss error!", new Object[0]);
            return;
        }
        try {
            super.dismiss();
        } catch (Throwable th6) {
            kk.d("MicroMsg.MMAlertDialog", th6, "dismiss exception", new Object[0]);
        }
        i iVar = this.M;
        if (iVar != null) {
            iVar.onDialogDismiss(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:416:0x02f7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:418:0x0306  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e(com.tencent.mm.ui.widget.dialog.a r20) {
        /*
            Method dump skipped, instructions count: 1449
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.widget.dialog.g0.e(com.tencent.mm.ui.widget.dialog.a):void");
    }

    public Button g(int i16) {
        if (i16 == -2) {
            return this.f198405h;
        }
        if (i16 != -1) {
            return null;
        }
        return this.f198404g;
    }

    public View getContentView() {
        return this.f198402e;
    }

    public String h() {
        EditText editText = this.f198412r;
        if (editText == null) {
            return null;
        }
        return editText.getText().toString();
    }

    public void k(int i16, boolean z16) {
        if (i16 == -2) {
            if (z16) {
                this.f198405h.setVisibility(0);
                return;
            } else {
                this.f198405h.setVisibility(8);
                return;
            }
        }
        if (i16 != -1) {
            return;
        }
        if (z16) {
            this.f198404g.setVisibility(0);
        } else {
            this.f198404g.setVisibility(8);
        }
    }

    public void l(boolean z16) {
        super.setCancelable(z16);
    }

    public void o(int i16) {
        TextView textView = this.f198411q;
        if (textView != null) {
            textView.setGravity(i16);
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(this.f198402e);
    }

    public final void p(int i16) {
        LinearLayout linearLayout = this.f198420z;
        if (linearLayout != null) {
            linearLayout.setVisibility(i16);
        }
        LinearLayout linearLayout2 = this.B;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(i16);
        }
        TextView textView = this.f198411q;
        if (textView != null && this.E) {
            textView.setVisibility(i16);
        }
        EditText editText = this.f198412r;
        if (editText != null) {
            if (this.F) {
                editText.setVisibility(i16);
            } else {
                editText.setVisibility(8);
            }
        }
    }

    public final void q(View view, ViewGroup.LayoutParams layoutParams) {
        View view2 = this.D;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/ui/widget/dialog/MMAlertDialog", "setCustomBottomView", "(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/ui/widget/dialog/MMAlertDialog", "setCustomBottomView", "(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.A.removeAllViews();
        this.A.addView(view, layoutParams);
    }

    public void s(CharSequence charSequence) {
        this.f198420z.setVisibility(0);
        this.f198408n.setVisibility(0);
        d0 d0Var = this.K;
        if (d0Var != null) {
            charSequence = d0Var.a(this.f198408n.getContext(), charSequence.toString(), this.f198408n.getTextSize());
        }
        this.f198408n.setText(charSequence);
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z16) {
        super.setCancelable(z16);
        setCanceledOnTouchOutside(z16);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) throws Resources.NotFoundException {
        this.f198418x.setVisibility(0);
        this.f198406i.setVisibility(0);
        d0 d0Var = this.K;
        Context context = this.f198401d;
        if (d0Var != null) {
            charSequence = d0Var.a(context, charSequence.toString(), this.f198406i.getTextSize());
        }
        this.f198406i.setMaxLines(2);
        this.f198406i.setText(charSequence);
        this.f198406i.getPaint().setFakeBoldText(true);
        int color = context.getResources().getColor(R.color.FG_1);
        TextView textView = this.f198408n;
        if (textView != null) {
            textView.setTextColor(color);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        try {
            super.show();
        } catch (Exception e16) {
            kk.d("MicroMsg.MMAlertDialog", e16, "", new Object[0]);
        }
    }

    public void t(int i16, DialogInterface.OnClickListener onClickListener) {
        u(c05.b.a(this.f198401d).getString(i16), true, onClickListener);
    }

    public void u(CharSequence charSequence, boolean z16, DialogInterface.OnClickListener onClickListener) {
        Button button = this.f198405h;
        if (button == null) {
            return;
        }
        button.setVisibility(0);
        this.f198405h.setText(charSequence);
        this.f198405h.setOnClickListener(new m(this, onClickListener, z16));
    }

    public void v(int i16) {
        this.f198405h.setTextColor(i16);
    }

    public void w(int i16, DialogInterface.OnClickListener onClickListener) {
        x(c05.b.a(this.f198401d).getString(i16), true, onClickListener);
    }

    public void x(CharSequence charSequence, boolean z16, DialogInterface.OnClickListener onClickListener) {
        Button button = this.f198404g;
        if (button == null) {
            return;
        }
        button.setVisibility(0);
        this.f198404g.setText(charSequence);
        this.f198404g.setOnClickListener(new l(this, onClickListener, z16));
    }

    public void y(int i16) {
        this.f198404g.setTextColor(i16);
    }

    public void z(int i16) {
        TextView textView = this.f198406i;
        if (textView != null) {
            textView.setGravity(i16);
        }
    }

    public g0(Context context, int i16) {
        super(context, R.style.wd);
        this.E = false;
        this.F = false;
        this.f198401d = context;
        j(context);
    }

    @Override // android.app.Dialog
    public void setTitle(int i16) throws Resources.NotFoundException {
        this.f198418x.setVisibility(0);
        this.f198406i.setVisibility(0);
        this.f198406i.setMaxLines(2);
        this.f198406i.setText(i16);
        this.f198406i.getPaint().setFakeBoldText(true);
        int color = this.f198401d.getResources().getColor(R.color.FG_1);
        TextView textView = this.f198408n;
        if (textView != null) {
            textView.setTextColor(color);
        }
    }
}
