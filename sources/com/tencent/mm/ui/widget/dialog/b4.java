package com.tencent.mm.ui.widget.dialog;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Handler;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.AlertActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class b4 {

    /* renamed from: a */
    public c4 f198351a;

    /* renamed from: b */
    public Context f198352b;

    /* renamed from: c */
    public CharSequence f198353c;

    /* renamed from: d */
    public int f198354d;

    /* renamed from: e */
    public boolean f198355e;

    /* renamed from: f */
    public boolean f198356f = false;

    /* renamed from: g */
    public int f198357g = 0;

    /* renamed from: h */
    public DialogInterface.OnCancelListener f198358h = null;

    /* renamed from: i */
    public DialogInterface.OnDismissListener f198359i = null;

    public b4(Context context) {
        this.f198352b = context;
    }

    public c4 a() {
        c4 c4Var = new c4(this.f198352b, R.style.n3, this.f198357g, this.f198356f);
        CharSequence charSequence = this.f198353c;
        TextView textView = c4Var.f198368e;
        if (textView != null) {
            textView.setText(charSequence);
        }
        int i16 = this.f198354d;
        WeImageView weImageView = c4Var.f198369f;
        if (weImageView != null) {
            weImageView.setImageResource(i16);
        }
        c4Var.setCancelable(this.f198355e);
        c4Var.setCanceledOnTouchOutside(false);
        c4Var.setOnCancelListener(this.f198358h);
        c4Var.setOnDismissListener(this.f198359i);
        c4Var.f198367d = this;
        this.f198351a = c4Var;
        return c4Var;
    }

    public b4 b(int i16) {
        this.f198354d = i16;
        if (i16 > 0) {
            this.f198357g = 1;
        }
        return this;
    }

    public c4 c() {
        Context context = this.f198352b;
        if ((context instanceof Activity) && !((Activity) context).isFinishing() && !((Activity) this.f198352b).isDestroyed()) {
            if (this.f198351a == null) {
                this.f198351a = a();
            }
            this.f198351a.show();
            int i16 = this.f198357g;
            if (i16 == 0 || i16 == 1) {
                new Handler().postDelayed(new a4(this), 2000);
            }
            return this.f198351a;
        }
        AlertActivity.f184970r = this;
        Intent intent = new Intent(this.f198352b, (Class<?>) AlertActivity.class);
        intent.setFlags(335544320);
        intent.putExtra("dialog_scene", 5);
        Context context2 = this.f198352b;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/ui/widget/dialog/WeToast$Builder", "show", "()Lcom/tencent/mm/ui/widget/dialog/WeToast;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context2, "com/tencent/mm/ui/widget/dialog/WeToast$Builder", "show", "()Lcom/tencent/mm/ui/widget/dialog/WeToast;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return null;
    }

    public b4 d(int i16) {
        this.f198353c = this.f198352b.getText(i16);
        return this;
    }

    public c4 e() {
        int i16;
        c4 c4Var = this.f198351a;
        if (c4Var != null) {
            CharSequence charSequence = this.f198353c;
            TextView textView = c4Var.f198368e;
            if (textView != null) {
                textView.setText(charSequence);
            }
            int i17 = this.f198354d;
            WeImageView weImageView = c4Var.f198369f;
            if (weImageView != null) {
                weImageView.setImageResource(i17);
            }
            c4Var.setCancelable(this.f198355e);
            c4Var.setCanceledOnTouchOutside(false);
            c4Var.setOnCancelListener(this.f198358h);
            c4Var.setOnDismissListener(this.f198359i);
            c4Var.f198367d = this;
            int i18 = this.f198357g;
            c4Var.f198372i = i18;
            if (i18 == 1) {
                c4Var.f198369f.setVisibility(0);
                c4Var.f198370g.setVisibility(8);
            } else if (i18 == 2) {
                c4Var.f198369f.setVisibility(8);
                c4Var.f198370g.setVisibility(0);
            }
            this.f198351a = c4Var;
            Context context = this.f198352b;
            if ((context instanceof Activity) && !((Activity) context).isFinishing() && !((Activity) this.f198352b).isDestroyed() && ((i16 = this.f198357g) == 0 || i16 == 1)) {
                new Handler().postDelayed(new y3(this), 2000);
            }
        }
        return c4Var;
    }
}
