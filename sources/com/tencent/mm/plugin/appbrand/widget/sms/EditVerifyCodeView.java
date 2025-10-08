package com.tencent.mm.plugin.appbrand.widget.sms;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import oe1.a;
import oe1.b;
import oe1.c;
import oe1.d;

/* loaded from: classes7.dex */
public class EditVerifyCodeView extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public Context f86833d;

    /* renamed from: e, reason: collision with root package name */
    public final StringBuilder f86834e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView[] f86835f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView[] f86836g;

    /* renamed from: h, reason: collision with root package name */
    public VerifyCodeEditText f86837h;

    /* renamed from: i, reason: collision with root package name */
    public final View.OnKeyListener f86838i;

    public EditVerifyCodeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f86834e = new StringBuilder();
        this.f86835f = new ImageView[6];
        this.f86836g = new TextView[6];
        this.f86838i = new c(this);
        a(context);
    }

    public final void a(Context context) {
        this.f86833d = context;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.a58, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.c0v);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.c0w);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.c0x);
        TextView textView4 = (TextView) viewInflate.findViewById(R.id.c0y);
        TextView textView5 = (TextView) viewInflate.findViewById(R.id.c0z);
        TextView textView6 = (TextView) viewInflate.findViewById(R.id.f40435c10);
        TextView[] textViewArr = this.f86836g;
        textViewArr[0] = textView;
        textViewArr[1] = textView2;
        textViewArr[2] = textView3;
        textViewArr[3] = textView4;
        textViewArr[4] = textView5;
        textViewArr[5] = textView6;
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.c0b);
        ImageView imageView2 = (ImageView) viewInflate.findViewById(R.id.c0c);
        ImageView imageView3 = (ImageView) viewInflate.findViewById(R.id.c0d);
        ImageView imageView4 = (ImageView) viewInflate.findViewById(R.id.c0e);
        ImageView imageView5 = (ImageView) viewInflate.findViewById(R.id.c0f);
        ImageView imageView6 = (ImageView) viewInflate.findViewById(R.id.c0g);
        ImageView[] imageViewArr = this.f86835f;
        imageViewArr[0] = imageView;
        imageViewArr[1] = imageView2;
        imageViewArr[2] = imageView3;
        imageViewArr[3] = imageView4;
        imageViewArr[4] = imageView5;
        imageViewArr[5] = imageView6;
        VerifyCodeEditText verifyCodeEditText = (VerifyCodeEditText) viewInflate.findViewById(R.id.ox8);
        this.f86837h = verifyCodeEditText;
        verifyCodeEditText.addTextChangedListener(new a(this));
        this.f86837h.setKeyListener(new b(this));
        this.f86837h.setOnKeyListener(this.f86838i);
        addView(viewInflate, new RelativeLayout.LayoutParams(-1, -1));
    }

    public VerifyCodeEditText getEditText() {
        return this.f86837h;
    }

    public String getText() {
        return this.f86834e.toString();
    }

    public void setCodeEditCompleListener(d dVar) {
    }

    public void setText(String str) {
        StringBuilder sb6 = this.f86834e;
        sb6.delete(0, sb6.length());
        sb6.append(str);
        String string = sb6.toString();
        int length = string.length();
        m2.j("MicroMsg.EditVerifyCodeView", "mBuilder:" + ((Object) sb6), null);
        ImageView[] imageViewArr = this.f86835f;
        TextView[] textViewArr = this.f86836g;
        if (length <= 0) {
            for (int i16 = 0; i16 < 6; i16++) {
                textViewArr[i16].setVisibility(4);
                textViewArr[i16].setText("");
                imageViewArr[i16].setVisibility(0);
            }
            return;
        }
        for (int i17 = 0; i17 < length; i17++) {
            textViewArr[i17].setVisibility(0);
            textViewArr[i17].setText(String.valueOf(string.charAt(i17)));
            imageViewArr[i17].setVisibility(4);
        }
    }

    public EditVerifyCodeView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f86834e = new StringBuilder();
        this.f86835f = new ImageView[6];
        this.f86836g = new TextView[6];
        this.f86838i = new c(this);
        a(context);
    }
}
