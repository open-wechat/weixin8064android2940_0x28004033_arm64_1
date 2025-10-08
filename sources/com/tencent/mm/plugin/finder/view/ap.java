package com.tencent.mm.plugin.finder.view;

import android.app.Activity;
import android.content.Context;
import android.text.method.DigitsKeyListener;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class ap extends com.tencent.mm.ui.widget.dialog.d2 {

    /* renamed from: e, reason: collision with root package name */
    public final mo f123826e;

    /* renamed from: f, reason: collision with root package name */
    public final String f123827f;

    /* renamed from: g, reason: collision with root package name */
    public ViewGroup f123828g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.ui.tools.z3 f123829h;

    /* renamed from: i, reason: collision with root package name */
    public final int f123830i;

    public ap(mo callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f123826e = callback;
        this.f123827f = "LiveChargeInputCoinValueBottomPage";
        this.f123830i = 4;
    }

    public static final boolean e(ap apVar, String str) {
        apVar.getClass();
        if (str == null || str.length() == 0) {
            return false;
        }
        return com.tencent.mm.sdk.platformtools.x8.D1(str, 0) > 0;
    }

    @Override // com.tencent.mm.ui.widget.dialog.d2
    public View a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        com.tencent.mm.ui.widget.dialog.v1 v1Var = this.f198375d;
        View viewInflate = layoutInflaterFrom.inflate(R.layout.ap7, v1Var != null ? v1Var.C : null, false);
        EditText editText = (EditText) viewInflate.findViewById(R.id.f40441c14);
        if (editText != null) {
            editText.setInputType(2);
            editText.setKeyListener(DigitsKeyListener.getInstance("0123456789"));
            editText.setImeOptions(6);
            md2.k4 k4Var = md2.k4.f304092a;
            int i16 = this.f123830i;
            k4Var.Y2(editText, null, i16, i16, (48 & 16) != 0, (48 & 32) != 0 ? com.tencent.mm.ui.tools.o3.MODE_CHINESE_AS_2 : null, new uo(this, editText, viewInflate));
            TextView textView = (TextView) viewInflate.findViewById(R.id.b2z);
            textView.setEnabled(false);
            k4Var.X2(textView, false, false);
            textView.setOnClickListener(new vo(textView, this, editText));
        }
        viewInflate.findViewById(R.id.enx).setOnClickListener(new xo(viewInflate, this));
        com.tencent.mm.ui.tools.z3 z3Var = new com.tencent.mm.ui.tools.z3((Activity) context);
        z3Var.f197543b = new yo(this);
        this.f123829h = z3Var;
        this.f123828g = (ViewGroup) viewInflate;
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.widget.dialog.d2
    public void b() {
        Window windowB;
        View decorView;
        com.tencent.mm.ui.tools.z3 z3Var = this.f123829h;
        if (z3Var != null) {
            z3Var.d();
        }
        com.tencent.mm.ui.widget.dialog.v1 v1Var = this.f198375d;
        if (v1Var == null || (windowB = v1Var.b()) == null || (decorView = windowB.getDecorView()) == null) {
            return;
        }
        decorView.setPadding(0, 0, 0, 0);
    }

    @Override // com.tencent.mm.ui.widget.dialog.d2
    public void c() {
        EditText editText;
        Window windowB;
        com.tencent.mm.ui.widget.dialog.v1 v1Var = this.f198375d;
        if (v1Var != null && (windowB = v1Var.b()) != null) {
            windowB.setSoftInputMode(48);
        }
        com.tencent.mm.ui.tools.z3 z3Var = this.f123829h;
        if (z3Var != null) {
            z3Var.e();
        }
        ViewGroup viewGroup = this.f123828g;
        if (viewGroup == null || (editText = (EditText) viewGroup.findViewById(R.id.f40441c14)) == null) {
            return;
        }
        editText.postDelayed(new zo(editText, this), 300L);
    }
}
