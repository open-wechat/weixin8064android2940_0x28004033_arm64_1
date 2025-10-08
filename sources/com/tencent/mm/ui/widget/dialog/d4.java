package com.tencent.mm.ui.widget.dialog;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.kk;

/* loaded from: classes8.dex */
public class d4 extends ProgressDialog {

    /* renamed from: d, reason: collision with root package name */
    public final Context f198379d;

    /* renamed from: e, reason: collision with root package name */
    public View f198380e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f198381f;

    public d4(Context context, int i16) {
        super(context, i16);
        this.f198379d = context;
        View viewInflate = View.inflate(context, R.layout.dig, null);
        this.f198380e = viewInflate;
        this.f198381f = (TextView) viewInflate.findViewById(R.id.f43533oe3);
        setCanceledOnTouchOutside(true);
    }

    public static d4 b(Context context, CharSequence charSequence, boolean z16, DialogInterface.OnCancelListener onCancelListener) {
        d4 d4Var = new d4(context, R.style.f50200n3);
        d4Var.setMessage(charSequence);
        d4Var.setCancelable(z16);
        d4Var.setOnCancelListener(onCancelListener);
        d4Var.setCanceledOnTouchOutside(z16);
        return d4Var;
    }

    public static d4 d(Context context, CharSequence charSequence, boolean z16, DialogInterface.OnCancelListener onCancelListener) {
        d4 d4VarB = b(context, charSequence, z16, onCancelListener);
        d4VarB.show();
        return d4VarB;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        try {
            super.dismiss();
        } catch (Exception e16) {
            kk.b("WeUI.WeUIProgresssDialog", "dismiss exception, e = " + e16.getMessage(), new Object[0]);
        }
    }

    @Override // android.app.ProgressDialog, android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(this.f198380e, new LinearLayout.LayoutParams(-1, -1));
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = -2;
        attributes.height = -2;
        onWindowAttributesChanged(attributes);
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z16) {
        super.setCancelable(z16);
        setCanceledOnTouchOutside(z16);
    }

    @Override // android.app.ProgressDialog, android.app.AlertDialog
    public void setMessage(CharSequence charSequence) {
        this.f198381f.setText(charSequence);
    }

    @Override // android.app.Dialog
    public void show() {
        try {
            super.show();
        } catch (Exception e16) {
            kk.d("WeUI.WeUIProgresssDialog", e16, "", new Object[0]);
        }
    }
}
