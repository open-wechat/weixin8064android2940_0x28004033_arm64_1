package com.tencent.mm.plugin.appbrand.widget.sms;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import oe1.e;
import oe1.f;
import oe1.g;
import oe1.i;
import rd5.t0;

/* loaded from: classes8.dex */
public class EditVerifyCodeViewNew extends RelativeLayout {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f86839h = 0;

    /* renamed from: d, reason: collision with root package name */
    public Context f86840d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView[] f86841e;

    /* renamed from: f, reason: collision with root package name */
    public EditText f86842f;

    /* renamed from: g, reason: collision with root package name */
    public i f86843g;

    public EditVerifyCodeViewNew(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f86841e = new TextView[6];
        a(context);
    }

    public final void a(Context context) {
        this.f86840d = context;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.a59, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.c0v);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.c0w);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.c0x);
        TextView textView4 = (TextView) viewInflate.findViewById(R.id.c0y);
        TextView textView5 = (TextView) viewInflate.findViewById(R.id.c0z);
        TextView textView6 = (TextView) viewInflate.findViewById(R.id.f40435c10);
        TextView[] textViewArr = this.f86841e;
        textViewArr[0] = textView;
        textViewArr[1] = textView2;
        textViewArr[2] = textView3;
        textViewArr[3] = textView4;
        textViewArr[4] = textView5;
        textViewArr[5] = textView6;
        textView.setSelected(true);
        EditText editText = (EditText) viewInflate.findViewById(R.id.ox8);
        this.f86842f = editText;
        editText.addTextChangedListener(new e(this));
        this.f86842f.setOnFocusChangeListener(new f(this));
        addView(viewInflate, new RelativeLayout.LayoutParams(-1, -1));
        this.f86842f.setFocusable(true);
        this.f86842f.setFocusableInTouchMode(true);
        b();
    }

    public void b() {
        ((t0) t0.f344539d).B(new g(this));
    }

    public EditText getEditText() {
        return this.f86842f;
    }

    public String getText() {
        return this.f86842f.getText().toString();
    }

    public void setCodeEditCompleteListener(i iVar) {
        this.f86843g = iVar;
    }

    public void setText(String str) {
        this.f86842f.setText(str);
    }

    public EditVerifyCodeViewNew(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f86841e = new TextView[6];
        a(context);
    }
}
