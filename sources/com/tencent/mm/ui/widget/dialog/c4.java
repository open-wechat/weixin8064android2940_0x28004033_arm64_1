package com.tencent.mm.ui.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes6.dex */
public class c4 extends Dialog {

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f198366n = 0;

    /* renamed from: d, reason: collision with root package name */
    public b4 f198367d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f198368e;

    /* renamed from: f, reason: collision with root package name */
    public WeImageView f198369f;

    /* renamed from: g, reason: collision with root package name */
    public ProgressBar f198370g;

    /* renamed from: h, reason: collision with root package name */
    public View f198371h;

    /* renamed from: i, reason: collision with root package name */
    public int f198372i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f198373m;

    public c4(Context context, int i16, int i17, boolean z16) {
        super(context, i16);
        this.f198372i = i17;
        this.f198373m = z16;
        View viewInflate = View.inflate(getContext(), (i17 == 1 || i17 == 2) ? R.layout.dig : R.layout.dih, null);
        this.f198371h = viewInflate;
        this.f198368e = (TextView) viewInflate.findViewById(R.id.f43533oe3);
        this.f198369f = (WeImageView) this.f198371h.findViewById(R.id.f43532oe2);
        this.f198370g = (ProgressBar) this.f198371h.findViewById(R.id.qgu);
        int i18 = this.f198372i;
        if (i18 == 1) {
            this.f198369f.setVisibility(0);
            this.f198370g.setVisibility(8);
        } else if (i18 == 2) {
            this.f198369f.setVisibility(8);
            this.f198370g.setVisibility(0);
        }
        setCanceledOnTouchOutside(true);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (isShowing()) {
            super.dismiss();
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(this.f198371h, new LinearLayout.LayoutParams(-1, -1));
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = -2;
        attributes.height = -2;
        if (this.f198372i != 2 && !this.f198373m) {
            attributes.flags = attributes.flags | 8 | 16;
        }
        onWindowAttributesChanged(attributes);
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z16) {
        super.setCancelable(z16);
        setCanceledOnTouchOutside(z16);
    }

    @Override // android.app.Dialog
    public void setOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
        super.setOnCancelListener(onCancelListener);
    }

    @Override // android.app.Dialog
    public void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        super.setOnDismissListener(onDismissListener);
    }
}
