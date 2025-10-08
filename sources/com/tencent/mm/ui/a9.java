package com.tencent.mm.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class a9 extends com.tencent.mm.ui.widget.dialog.h2 implements DialogInterface {

    /* renamed from: d, reason: collision with root package name */
    public final Context f185531d;

    /* renamed from: e, reason: collision with root package name */
    public LinearLayout f185532e;

    /* renamed from: f, reason: collision with root package name */
    public Button f185533f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f185534g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f185535h;

    /* renamed from: i, reason: collision with root package name */
    public View f185536i;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f185537m;

    public a9(Context context) {
        super(context, R.style.f50314wd);
        this.f185531d = context;
        LinearLayout linearLayout = (LinearLayout) ad.b(context).inflate(R.layout.bxu, (ViewGroup) null);
        this.f185532e = linearLayout;
        this.f185533f = (Button) linearLayout.findViewById(R.id.mm_alert_ok_btn);
        this.f185534g = (TextView) this.f185532e.findViewById(R.id.jlo);
        this.f185535h = (TextView) this.f185532e.findViewById(R.id.jlg);
        this.f185536i = this.f185532e.findViewById(R.id.jlp);
        this.f185537m = (LinearLayout) this.f185532e.findViewById(R.id.jlh);
        setCanceledOnTouchOutside(true);
    }

    public void d(boolean z16) {
        super.setCancelable(z16);
    }

    @Override // com.tencent.mm.ui.widget.dialog.h2, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            com.tencent.mm.sdk.platformtools.x3.h(new z8(this));
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteDependDialog", com.tencent.mm.sdk.platformtools.c4.b(true), null);
        } else {
            try {
                super.dismiss();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteDependDialog", "dismiss exception, e = " + e16.getMessage(), null);
            }
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(this.f185532e);
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z16) {
        super.setCancelable(z16);
        setCanceledOnTouchOutside(z16);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        View view = this.f185536i;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/LiteDependDialog", "setTitle", "(Ljava/lang/CharSequence;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/LiteDependDialog", "setTitle", "(Ljava/lang/CharSequence;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f185534g.setVisibility(0);
        this.f185534g.setMaxLines(2);
        this.f185534g.setText(charSequence);
        TextView textView = this.f185535h;
        if (textView != null) {
            textView.setTextColor(textView.getContext().getResources().getColor(R.color.f35724k1));
        }
    }

    @Override // com.tencent.mm.ui.widget.dialog.h2, android.app.Dialog
    public void show() {
        try {
            super.show();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LiteDependDialog", e16, "", new Object[0]);
        }
    }

    @Override // android.app.Dialog
    public void setTitle(int i16) {
        View view = this.f185536i;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/LiteDependDialog", "setTitle", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/LiteDependDialog", "setTitle", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f185534g.setVisibility(0);
        this.f185534g.setMaxLines(2);
        this.f185534g.setText(i16);
        TextView textView = this.f185535h;
        if (textView != null) {
            textView.setTextColor(textView.getContext().getResources().getColor(R.color.f35724k1));
        }
    }
}
