package com.tencent.mm.plugin.finder.view;

import android.app.Activity;
import android.content.Context;
import android.text.method.DigitsKeyListener;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes.dex */
public final class om extends com.tencent.mm.ui.widget.dialog.d2 {

    /* renamed from: e, reason: collision with root package name */
    public final pm f124769e;

    /* renamed from: f, reason: collision with root package name */
    public ViewGroup f124770f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.ui.tools.z3 f124771g;

    /* renamed from: h, reason: collision with root package name */
    public int f124772h;

    public om(pm callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f124769e = callback;
    }

    @Override // com.tencent.mm.ui.widget.dialog.d2
    public View a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.ajz, (ViewGroup) null, false);
        MMEditText mMEditText = (MMEditText) viewInflate.findViewById(R.id.f40441c14);
        if (mMEditText != null) {
            mMEditText.setInputType(2);
            mMEditText.setKeyListener(DigitsKeyListener.getInstance("0123456789"));
            mMEditText.setImeOptions(6);
            mMEditText.setOnEditorActionListener(new fm(viewInflate, this, mMEditText));
            mMEditText.addTextChangedListener(new gm(viewInflate, mMEditText, this, context));
            Button button = (Button) viewInflate.findViewById(R.id.b2z);
            button.setEnabled(false);
            button.setOnClickListener(new hm(mMEditText, this));
        }
        viewInflate.findViewById(R.id.enx).setOnClickListener(new jm(viewInflate, this));
        ((WeImageView) viewInflate.findViewById(R.id.f4n)).setOnClickListener(new lm(viewInflate, this));
        ((TextView) viewInflate.findViewById(R.id.jda)).setText(context.getString(R.string.cz5, Integer.valueOf(this.f124772h)));
        com.tencent.mm.ui.tools.z3 z3Var = new com.tencent.mm.ui.tools.z3((Activity) context);
        z3Var.f197543b = new mm(this);
        this.f124771g = z3Var;
        this.f124770f = (ViewGroup) viewInflate;
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.widget.dialog.d2
    public void b() {
        Window windowB;
        View decorView;
        com.tencent.mm.ui.tools.z3 z3Var = this.f124771g;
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
        MMEditText mMEditText;
        Window windowB;
        com.tencent.mm.ui.widget.dialog.v1 v1Var = this.f198375d;
        if (v1Var != null && (windowB = v1Var.b()) != null) {
            windowB.setSoftInputMode(48);
        }
        com.tencent.mm.ui.tools.z3 z3Var = this.f124771g;
        if (z3Var != null) {
            z3Var.e();
        }
        ViewGroup viewGroup = this.f124770f;
        if (viewGroup == null || (mMEditText = (MMEditText) viewGroup.findViewById(R.id.f40441c14)) == null) {
            return;
        }
        mMEditText.postDelayed(new nm(mMEditText, this), 300L);
    }
}
