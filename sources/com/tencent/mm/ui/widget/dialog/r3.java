package com.tencent.mm.ui.widget.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.AlertActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes14.dex */
public class r3 extends s3 {

    /* renamed from: d */
    public TextView f198595d;

    /* renamed from: e */
    public ProgressBar f198596e;

    /* renamed from: f */
    public View f198597f;

    /* renamed from: g */
    public final int f198598g;

    /* renamed from: h */
    public q3 f198599h;

    public r3(Context context, int i16, int i17) {
        super(context, i16);
        this.f198598g = i17;
        View viewInflate = View.inflate(getContext(), (i17 == 0 || i17 != 1) ? R.layout.c1_ : R.layout.c1b, null);
        this.f198597f = viewInflate;
        this.f198595d = (TextView) viewInflate.findViewById(R.id.jma);
        this.f198596e = (ProgressBar) this.f198597f.findViewById(R.id.jm_);
        setCanceledOnTouchOutside(true);
    }

    public static r3 b(Context context, CharSequence charSequence, boolean z16, int i16, int i17, DialogInterface.OnCancelListener onCancelListener) {
        if (i17 <= 0) {
            i17 = R.style.wd;
            if (i16 != 0 && i16 != 1 && i16 != 2) {
                i17 = R.style.wi;
            }
        }
        q3 q3Var = new q3(context);
        q3Var.f198573c = charSequence;
        q3Var.f198575e = i16;
        q3Var.f198576f = i17;
        q3Var.f198574d = z16;
        q3Var.f198580j = onCancelListener;
        return q3Var.a();
    }

    public static r3 d(Context context, CharSequence charSequence, boolean z16, int i16, DialogInterface.OnCancelListener onCancelListener) {
        return b(context, charSequence, z16, i16, -1, onCancelListener);
    }

    public static r3 e(Context context, CharSequence charSequence, boolean z16, int i16, int i17, DialogInterface.OnCancelListener onCancelListener) {
        r3 r3VarB = b(context, charSequence, z16, i16, i17, onCancelListener);
        q3 q3Var = r3VarB.f198599h;
        if (q3Var.b(q3Var.f198572b)) {
            if (q3Var.f198571a == null) {
                q3Var.f198571a = q3Var.a();
            }
            q3Var.f198571a.show();
        } else {
            AlertActivity.f184969q = q3Var;
            Intent intent = new Intent(q3Var.f198572b, (Class<?>) AlertActivity.class);
            intent.setFlags(335544320);
            intent.putExtra("dialog_scene", 4);
            Context context2 = q3Var.f198572b;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/ui/widget/dialog/MMProgressDialog$Builder", "show", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context2, "com/tencent/mm/ui/widget/dialog/MMProgressDialog$Builder", "show", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        return r3VarB;
    }

    public static r3 g(Context context, CharSequence charSequence, boolean z16, int i16, DialogInterface.OnCancelListener onCancelListener) {
        return e(context, charSequence, z16, i16, -1, onCancelListener);
    }

    @Override // com.tencent.mm.ui.widget.dialog.s3, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        p3 p3Var;
        try {
            q3 q3Var = this.f198599h;
            if (q3Var != null && (p3Var = q3Var.f198577g) != null && q3Var.f198571a != this) {
                com.tencent.mm.ui.b0 b0Var = (com.tencent.mm.ui.b0) p3Var;
                r3 r3Var = b0Var.f185608a;
                if (r3Var.isShowing()) {
                    r3Var.dismiss();
                }
                b0Var.f185609b.finish();
            }
            q3 q3Var2 = this.f198599h;
            if (q3Var2 != null) {
                q3Var2.f198578h = true;
            }
            super.dismiss();
        } catch (Exception unused) {
        }
    }

    @Override // android.app.ProgressDialog, android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(this.f198597f, new LinearLayout.LayoutParams(-1, -1));
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = -2;
        attributes.height = -2;
        if (this.f198598g == 2) {
            getWindow().addFlags(2);
            attributes.dimAmount = 0.65f;
        }
        onWindowAttributesChanged(attributes);
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z16) {
        super.setCancelable(z16);
        setCanceledOnTouchOutside(z16);
    }

    @Override // android.app.ProgressDialog, android.app.AlertDialog
    public void setMessage(CharSequence charSequence) {
        this.f198595d.setText(charSequence);
    }

    @Override // android.app.Dialog
    public void setOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
        super.setOnCancelListener(onCancelListener);
        q3 q3Var = this.f198599h;
        if (q3Var == null || q3Var.f198571a == this) {
            return;
        }
        q3Var.f198580j = onCancelListener;
        p3 p3Var = q3Var.f198577g;
        if (p3Var != null) {
            ((com.tencent.mm.ui.b0) p3Var).f185608a.setOnCancelListener(onCancelListener);
        }
    }

    @Override // android.app.Dialog
    public void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        super.setOnDismissListener(onDismissListener);
        q3 q3Var = this.f198599h;
        if (q3Var == null || q3Var.f198571a == this) {
            return;
        }
        q3Var.f198579i = onDismissListener;
        p3 p3Var = q3Var.f198577g;
        if (p3Var != null) {
            ((com.tencent.mm.ui.b0) p3Var).f185608a.setOnDismissListener(onDismissListener);
        }
    }

    @Override // android.app.Dialog
    public void setOnKeyListener(DialogInterface.OnKeyListener onKeyListener) {
        super.setOnKeyListener(onKeyListener);
        q3 q3Var = this.f198599h;
        if (q3Var == null || q3Var.f198571a == this) {
            return;
        }
        q3Var.f198582l = onKeyListener;
        p3 p3Var = q3Var.f198577g;
        if (p3Var != null) {
            ((com.tencent.mm.ui.b0) p3Var).f185608a.setOnKeyListener(onKeyListener);
        }
    }

    @Override // android.app.Dialog
    public void setOnShowListener(DialogInterface.OnShowListener onShowListener) {
        super.setOnShowListener(onShowListener);
        q3 q3Var = this.f198599h;
        if (q3Var == null || q3Var.f198571a == this) {
            return;
        }
        q3Var.f198581k = onShowListener;
        p3 p3Var = q3Var.f198577g;
        if (p3Var != null) {
            ((com.tencent.mm.ui.b0) p3Var).f185608a.setOnShowListener(onShowListener);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        p3 p3Var;
        try {
            q3 q3Var = this.f198599h;
            if (q3Var != null && (p3Var = q3Var.f198577g) != null && q3Var.f198571a != this) {
                r3 r3Var = ((com.tencent.mm.ui.b0) p3Var).f185608a;
                if (!r3Var.isShowing()) {
                    r3Var.show();
                }
            }
            q3 q3Var2 = this.f198599h;
            if (q3Var2 != null) {
                q3Var2.f198578h = false;
            }
            super.show();
        } catch (Exception unused) {
        }
    }
}
