package com.tencent.mm.ui.widget.dialog;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.AlertActivity;
import com.tencent.mm.ui.kk;
import com.tencent.mm.ui.lk;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class r1 {

    /* renamed from: a */
    public final f0 f198587a;

    /* renamed from: b */
    public final Context f198588b;

    /* renamed from: c */
    public g0 f198589c;

    /* renamed from: d */
    public String f198590d;

    /* renamed from: e */
    public String f198591e;

    /* renamed from: f */
    public RadioGroup f198592f;

    public r1(Context context) {
        this.f198590d = null;
        this.f198591e = null;
        this.f198588b = context;
        f0 f0Var = new f0(context);
        this.f198587a = f0Var;
        a aVar = f0Var.f198396b;
        aVar.A = false;
        aVar.B = false;
        aVar.f198331o = new k1(this);
        this.f198591e = context.getResources().getString(R.string.apj);
        this.f198590d = context.getResources().getString(R.string.apu);
    }

    public r1 a(boolean z16) {
        a aVar = this.f198587a.f198396b;
        aVar.A = z16;
        aVar.B = z16;
        return this;
    }

    public r1 b(t1 t1Var) {
        RadioGroup radioGroup = this.f198592f;
        if (radioGroup != null) {
            radioGroup.setTag(this.f198589c);
        }
        l(t1Var);
        i(t1Var);
        return this;
    }

    public r1 c(t1 t1Var, t1 t1Var2) {
        RadioGroup radioGroup = this.f198592f;
        if (radioGroup != null) {
            radioGroup.setTag(this.f198589c);
        }
        i(t1Var);
        l(t1Var2);
        return this;
    }

    public r1 d(View view) {
        this.f198587a.f198396b.L = view;
        return this;
    }

    public r1 e(DialogInterface.OnDismissListener onDismissListener) {
        this.f198587a.f198396b.H = onDismissListener;
        return this;
    }

    public r1 f(Boolean bool) {
        this.f198587a.f198396b.f198322f = bool.booleanValue();
        return this;
    }

    public r1 g(String str) {
        this.f198587a.f198396b.f198335s = str;
        return this;
    }

    public r1 h(CharSequence charSequence) {
        int i16 = (int) (lk.f195936b * 14.0f);
        Context context = this.f198588b;
        lk.a(context, i16);
        if (charSequence != null && charSequence.length() > 0) {
            charSequence = z05.d.a(context, charSequence.toString());
        }
        this.f198587a.f198396b.f198336t = charSequence;
        return this;
    }

    public r1 i(t1 t1Var) {
        String str = this.f198591e;
        if (str == null || (str != null && str.length() == 0)) {
            this.f198591e = this.f198588b.getResources().getString(R.string.apj);
        }
        RadioGroup radioGroup = this.f198592f;
        if (radioGroup != null) {
            radioGroup.setTag(this.f198589c);
        }
        String str2 = this.f198591e;
        a aVar = this.f198587a.f198396b;
        aVar.f198339w = str2;
        aVar.F = new l1(this, t1Var);
        return this;
    }

    public r1 j(String str) {
        this.f198591e = str;
        this.f198587a.f198396b.f198339w = str;
        return this;
    }

    public r1 k(int i16) {
        this.f198587a.f198396b.W = i16;
        return this;
    }

    public r1 l(t1 t1Var) {
        String str = this.f198590d;
        if (str == null || (str != null && str.length() == 0)) {
            this.f198590d = this.f198588b.getResources().getString(R.string.apu);
        }
        RadioGroup radioGroup = this.f198592f;
        if (radioGroup != null) {
            radioGroup.setTag(this.f198589c);
        }
        String str2 = this.f198590d;
        a aVar = this.f198587a.f198396b;
        aVar.f198338v = str2;
        aVar.E = new m1(this, t1Var);
        return this;
    }

    public r1 m(int i16) {
        String string = this.f198588b.getResources().getString(i16);
        this.f198590d = string;
        this.f198587a.f198396b.f198338v = string;
        return this;
    }

    public r1 n(String str) {
        this.f198590d = str;
        this.f198587a.f198396b.f198338v = str;
        return this;
    }

    public void o() {
        Context context = this.f198588b;
        boolean z16 = context instanceof Activity;
        f0 f0Var = this.f198587a;
        if (z16) {
            if (this.f198589c == null) {
                this.f198589c = f0Var.a();
            }
            this.f198589c.show();
            return;
        }
        AlertActivity.f184966n = f0Var;
        Intent intent = new Intent(context, (Class<?>) AlertActivity.class);
        intent.setFlags(335544320);
        Context context2 = this.f198588b;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/ui/widget/dialog/MMConfirmDialog$Builder", "show", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context2, "com/tencent/mm/ui/widget/dialog/MMConfirmDialog$Builder", "show", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public r1 p(boolean z16) {
        this.f198587a.f198396b.f198316a0 = z16;
        return this;
    }

    public g0 q() {
        if (this.f198589c == null) {
            this.f198589c = this.f198587a.a();
        }
        Window window = this.f198589c.getWindow();
        if (window != null) {
            if (Build.VERSION.SDK_INT >= 26) {
                window.setType(2038);
            } else {
                window.setType(2002);
            }
            window.addFlags(524288);
            kk.a("dialog", "show top window not null!!", new Object[0]);
        }
        this.f198589c.show();
        return this.f198589c;
    }

    public void r() {
        Context context = this.f198588b;
        boolean z16 = context instanceof Activity;
        f0 f0Var = this.f198587a;
        if (z16) {
            if (this.f198589c == null) {
                this.f198589c = f0Var.a();
            }
            Window window = this.f198589c.getWindow();
            if (window != null) {
                if (Build.VERSION.SDK_INT >= 26) {
                    window.setType(2038);
                } else {
                    window.setType(2002);
                }
                kk.a("dialog", "show top window not null!!", new Object[0]);
            }
            this.f198589c.show();
            return;
        }
        AlertActivity.f184966n = f0Var;
        Intent intent = new Intent(context, (Class<?>) AlertActivity.class);
        intent.setFlags(335544320);
        intent.putExtra("dialog_show_top", true);
        Context context2 = this.f198588b;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/ui/widget/dialog/MMConfirmDialog$Builder", "showTop", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context2, "com/tencent/mm/ui/widget/dialog/MMConfirmDialog$Builder", "showTop", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public r1 s(ArrayList arrayList, RadioGroup.OnCheckedChangeListener onCheckedChangeListener, int i16) {
        Context context = this.f198588b;
        View viewInflate = View.inflate(context, R.layout.a4f, null);
        this.f198592f = (RadioGroup) viewInflate.findViewById(R.id.lhv);
        int size = arrayList != null ? arrayList.size() : 0;
        for (int i17 = 0; i17 < size; i17++) {
            RadioButton radioButton = (RadioButton) View.inflate(context, R.layout.a4e, null);
            radioButton.setId(i17);
            if (i17 == i16) {
                radioButton.setChecked(true);
            }
            radioButton.setText((CharSequence) arrayList.get(i17));
            this.f198592f.addView(radioButton);
        }
        this.f198592f.setOnCheckedChangeListener(onCheckedChangeListener);
        this.f198587a.f198396b.L = viewInflate;
        return this;
    }

    public r1 t(CharSequence charSequence) {
        int i16 = (int) (lk.f195936b * 20.0f);
        Context context = this.f198588b;
        lk.a(context, i16);
        if (charSequence != null && charSequence.length() > 0) {
            charSequence = z05.d.a(context, charSequence.toString());
        }
        this.f198587a.f198396b.f198315a = charSequence;
        return this;
    }

    public r1 u(s1 s1Var) {
        RadioGroup radioGroup = this.f198592f;
        if (radioGroup != null) {
            radioGroup.setTag(this.f198589c);
        }
        String str = this.f198590d;
        Context context = this.f198588b;
        if (str == null || (str != null && str.length() == 0)) {
            this.f198590d = context.getResources().getString(R.string.apu);
        }
        String str2 = this.f198590d;
        f0 f0Var = this.f198587a;
        a aVar = f0Var.f198396b;
        aVar.f198338v = str2;
        aVar.E = new p1(this, s1Var);
        String str3 = this.f198591e;
        if (str3 == null || (str3 != null && str3.length() == 0)) {
            this.f198591e = context.getResources().getString(R.string.apj);
        }
        String str4 = this.f198591e;
        a aVar2 = f0Var.f198396b;
        aVar2.f198339w = str4;
        aVar2.F = new q1(this, s1Var);
        return this;
    }
}
