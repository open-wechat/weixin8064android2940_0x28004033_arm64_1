package wd1;

import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.ui.widget.dialog.d4;
import com.tencent.mm.ui.widget.loading.MMProgressLoading;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public class g1 extends d4 implements b2, a2 {

    /* renamed from: g, reason: collision with root package name */
    public DialogInterface.OnShowListener f390648g;

    /* renamed from: h, reason: collision with root package name */
    public DialogInterface.OnDismissListener f390649h;

    /* renamed from: i, reason: collision with root package name */
    public DialogInterface.OnCancelListener f390650i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f390651m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f390652n;

    /* renamed from: o, reason: collision with root package name */
    public g2 f390653o;

    /* renamed from: p, reason: collision with root package name */
    public View f390654p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f390655q;

    /* renamed from: r, reason: collision with root package name */
    public MMProgressLoading f390656r;

    public g1(Context context) {
        super(context, R.style.f50314wd);
        this.f390652n = true;
        try {
            onCreate(null);
        } catch (Exception unused) {
        }
        setContentView(R.layout.d_t);
    }

    @Override // wd1.b2
    public boolean a() {
        return false;
    }

    @Override // wd1.b2
    public boolean c() {
        return this.f390651m;
    }

    @Override // com.tencent.mm.ui.widget.dialog.d4, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        g2 g2Var = this.f390653o;
        if (g2Var != null) {
            g2Var.c(this);
            DialogInterface.OnDismissListener onDismissListener = this.f390649h;
            if (onDismissListener != null) {
                onDismissListener.onDismiss(this);
            }
        }
    }

    @Override // wd1.b2
    public boolean f() {
        return this.f390652n;
    }

    @Override // wd1.b2
    public View getContentView() {
        return this.f390654p;
    }

    @Override // wd1.b2
    public int getPosition() {
        return 1;
    }

    @Override // wd1.b2
    public void m() {
    }

    @Override // wd1.b2
    public void n(g2 g2Var) {
        DialogInterface.OnShowListener onShowListener = this.f390648g;
        if (onShowListener != null) {
            onShowListener.onShow(this);
        }
        this.f390653o = g2Var;
    }

    @Override // wd1.b2
    public void onCancel() {
        DialogInterface.OnCancelListener onCancelListener = this.f390650i;
        if (onCancelListener != null) {
            onCancelListener.onCancel(this);
        }
    }

    @Override // wd1.b2
    public void r(int i16) {
    }

    @Override // com.tencent.mm.ui.widget.dialog.d4, android.app.Dialog
    public void setCancelable(boolean z16) {
        super.setCancelable(z16);
        this.f390652n = z16;
    }

    @Override // android.app.Dialog
    public void setCanceledOnTouchOutside(boolean z16) {
        super.setCanceledOnTouchOutside(z16);
        this.f390651m = z16;
    }

    @Override // android.app.Dialog
    public void setContentView(int i16) {
        setContentView(LayoutInflater.from(getContext()).inflate(i16, (ViewGroup) null));
    }

    @Override // com.tencent.mm.ui.widget.dialog.d4, android.app.ProgressDialog, android.app.AlertDialog
    public void setMessage(CharSequence charSequence) {
        this.f390655q.setText(charSequence);
    }

    @Override // android.app.Dialog
    public void setOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
        super.setOnCancelListener(onCancelListener);
        this.f390650i = onCancelListener;
    }

    @Override // android.app.Dialog
    public void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        super.setOnDismissListener(onDismissListener);
        this.f390649h = onDismissListener;
    }

    @Override // android.app.Dialog
    public void setOnShowListener(DialogInterface.OnShowListener onShowListener) {
        super.setOnShowListener(onShowListener);
        this.f390648g = onShowListener;
    }

    @Override // android.app.ProgressDialog
    public void setProgress(int i16) {
        if (!x3.e()) {
            this.f390654p.post(new f1(this, i16));
            return;
        }
        if (this.f390656r == null) {
            MMProgressLoading mMProgressLoading = (MMProgressLoading) this.f390654p.findViewById(R.id.prs);
            this.f390656r = mMProgressLoading;
            mMProgressLoading.setVisibility(0);
            View viewFindViewById = this.f390654p.findViewById(R.id.prq);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/dialog/AppBrandProgressDialog", "setProgress", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/appbrand/widget/dialog/AppBrandProgressDialog", "setProgress", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f390656r.setProgress(i16);
    }

    @Override // com.tencent.mm.ui.widget.dialog.d4, android.app.Dialog
    public void show() {
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        this.f390654p = view;
        this.f390655q = (TextView) view.findViewById(R.id.prr);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        if (layoutParams != null) {
            view.setLayoutParams(layoutParams);
        }
        setContentView(view);
    }
}
