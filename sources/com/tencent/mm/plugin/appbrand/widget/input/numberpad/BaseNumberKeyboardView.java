package com.tencent.mm.plugin.appbrand.widget.input.numberpad;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import ee1.a;

/* loaded from: classes7.dex */
public class BaseNumberKeyboardView extends LinearLayout {

    /* renamed from: d */
    public Context f86299d;

    /* renamed from: e */
    public int f86300e;

    /* renamed from: f */
    public Button f86301f;

    /* renamed from: g */
    public Button f86302g;

    /* renamed from: h */
    public Button f86303h;

    /* renamed from: i */
    public Button f86304i;

    /* renamed from: m */
    public Button f86305m;

    /* renamed from: n */
    public Button f86306n;

    /* renamed from: o */
    public Button f86307o;

    /* renamed from: p */
    public Button f86308p;

    /* renamed from: q */
    public Button f86309q;

    /* renamed from: r */
    public Button f86310r;

    /* renamed from: s */
    public Button f86311s;

    /* renamed from: t */
    public ImageButton f86312t;

    /* renamed from: u */
    public EditText f86313u;

    /* renamed from: v */
    public View f86314v;

    /* renamed from: w */
    public boolean f86315w;

    public BaseNumberKeyboardView(Context context) {
        super(context);
        this.f86300e = 0;
        b(context);
    }

    public void a() {
        this.f86315w = true;
        this.f86301f.setTextColor(getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
        this.f86301f.setBackgroundResource(R.drawable.e7);
        this.f86302g.setTextColor(getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
        this.f86302g.setBackgroundResource(R.drawable.e7);
        this.f86303h.setTextColor(getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
        this.f86303h.setBackgroundResource(R.drawable.e7);
        this.f86304i.setTextColor(getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
        this.f86304i.setBackgroundResource(R.drawable.e7);
        this.f86305m.setTextColor(getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
        this.f86305m.setBackgroundResource(R.drawable.e7);
        this.f86306n.setTextColor(getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
        this.f86306n.setBackgroundResource(R.drawable.e7);
        this.f86307o.setTextColor(getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
        this.f86307o.setBackgroundResource(R.drawable.e7);
        this.f86308p.setTextColor(getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
        this.f86308p.setBackgroundResource(R.drawable.e7);
        this.f86309q.setTextColor(getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
        this.f86309q.setBackgroundResource(R.drawable.e7);
        this.f86310r.setTextColor(getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
        this.f86310r.setBackgroundResource(R.drawable.b5h);
        this.f86311s.setTextColor(getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
        this.f86311s.setBackgroundResource(R.drawable.e7);
        this.f86312t.setBackgroundResource(R.drawable.b5h);
        this.f86314v.findViewById(R.id.root_view).setBackgroundResource(R.color.BW_BG_100);
        this.f86314v.findViewById(R.id.divider1).setBackgroundResource(R.color.UN_BW_0_Alpha_0_1);
        this.f86314v.findViewById(R.id.divider2).setBackgroundResource(R.color.UN_BW_0_Alpha_0_1);
        this.f86314v.findViewById(R.id.divider3).setBackgroundResource(R.color.UN_BW_0_Alpha_0_1);
        this.f86314v.findViewById(R.id.divider4).setBackgroundResource(R.color.UN_BW_0_Alpha_0_1);
        this.f86314v.findViewById(R.id.divider5).setBackgroundResource(R.color.UN_BW_0_Alpha_0_1);
        this.f86314v.findViewById(R.id.divider6).setBackgroundResource(R.color.UN_BW_0_Alpha_0_1);
        this.f86314v.findViewById(R.id.divider7).setBackgroundResource(R.color.UN_BW_0_Alpha_0_1);
        this.f86314v.findViewById(R.id.divider8).setBackgroundResource(R.color.UN_BW_0_Alpha_0_1);
        this.f86314v.findViewById(R.id.divider9).setBackgroundResource(R.color.UN_BW_0_Alpha_0_1);
        this.f86314v.findViewById(R.id.divider10).setBackgroundResource(R.color.UN_BW_0_Alpha_0_1);
        this.f86314v.findViewById(R.id.divider11).setBackgroundResource(R.color.UN_BW_0_Alpha_0_1);
        this.f86314v.findViewById(R.id.divider12).setBackgroundResource(R.color.UN_BW_0_Alpha_0_1);
        this.f86314v.findViewById(R.id.d10).setBackgroundResource(R.color.UN_BW_0_Alpha_0_1);
    }

    public final void b(Context context) {
        this.f86299d = context.getApplicationContext();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.ie, (ViewGroup) this, true);
        this.f86314v = viewInflate;
        this.f86301f = (Button) viewInflate.findViewById(R.id.tenpay_keyboard_1);
        this.f86302g = (Button) this.f86314v.findViewById(R.id.tenpay_keyboard_2);
        this.f86303h = (Button) this.f86314v.findViewById(R.id.tenpay_keyboard_3);
        this.f86304i = (Button) this.f86314v.findViewById(R.id.tenpay_keyboard_4);
        this.f86305m = (Button) this.f86314v.findViewById(R.id.tenpay_keyboard_5);
        this.f86306n = (Button) this.f86314v.findViewById(R.id.tenpay_keyboard_6);
        this.f86307o = (Button) this.f86314v.findViewById(R.id.tenpay_keyboard_7);
        this.f86308p = (Button) this.f86314v.findViewById(R.id.tenpay_keyboard_8);
        this.f86309q = (Button) this.f86314v.findViewById(R.id.tenpay_keyboard_9);
        this.f86310r = (Button) this.f86314v.findViewById(R.id.tenpay_keyboard_x);
        this.f86311s = (Button) this.f86314v.findViewById(R.id.tenpay_keyboard_0);
        this.f86312t = (ImageButton) this.f86314v.findViewById(R.id.tenpay_keyboard_d);
        a aVar = new a(this);
        this.f86301f.setContentDescription("1");
        this.f86302g.setContentDescription("2");
        this.f86303h.setContentDescription("3");
        this.f86304i.setContentDescription("4");
        this.f86305m.setContentDescription("5");
        this.f86306n.setContentDescription("6");
        this.f86307o.setContentDescription("7");
        this.f86308p.setContentDescription("8");
        this.f86309q.setContentDescription("9");
        this.f86311s.setContentDescription("0");
        this.f86310r.setContentDescription("\u5b57\u6bcdX");
        this.f86312t.setContentDescription("\u5220\u9664");
        this.f86301f.setOnClickListener(aVar);
        this.f86302g.setOnClickListener(aVar);
        this.f86303h.setOnClickListener(aVar);
        this.f86304i.setOnClickListener(aVar);
        this.f86305m.setOnClickListener(aVar);
        this.f86306n.setOnClickListener(aVar);
        this.f86307o.setOnClickListener(aVar);
        this.f86308p.setOnClickListener(aVar);
        this.f86309q.setOnClickListener(aVar);
        this.f86310r.setOnClickListener(aVar);
        this.f86311s.setOnClickListener(aVar);
        this.f86312t.setOnClickListener(aVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void setInputEditText(EditText editText) {
        if (editText != null) {
            this.f86313u = editText;
            int imeOptions = editText.getImeOptions();
            CharSequence imeActionLabel = this.f86313u.getImeActionLabel();
            if (!TextUtils.isEmpty(imeActionLabel)) {
                this.f86310r.setText(imeActionLabel);
            }
            if (imeOptions != 1) {
                return;
            }
            this.f86300e = 0;
            if (TextUtils.isEmpty(imeActionLabel)) {
                this.f86310r.setText("");
            }
        }
    }

    public void setSecureAccessibility(View.AccessibilityDelegate accessibilityDelegate) {
        this.f86311s.setAccessibilityDelegate(accessibilityDelegate);
        this.f86301f.setAccessibilityDelegate(accessibilityDelegate);
        this.f86302g.setAccessibilityDelegate(accessibilityDelegate);
        this.f86303h.setAccessibilityDelegate(accessibilityDelegate);
        this.f86304i.setAccessibilityDelegate(accessibilityDelegate);
        this.f86305m.setAccessibilityDelegate(accessibilityDelegate);
        this.f86306n.setAccessibilityDelegate(accessibilityDelegate);
        this.f86307o.setAccessibilityDelegate(accessibilityDelegate);
        this.f86308p.setAccessibilityDelegate(accessibilityDelegate);
        this.f86309q.setAccessibilityDelegate(accessibilityDelegate);
        this.f86310r.setAccessibilityDelegate(accessibilityDelegate);
        this.f86312t.setAccessibilityDelegate(accessibilityDelegate);
    }

    public void setXMode(int i16) {
        this.f86300e = i16;
        if (i16 == 0) {
            this.f86310r.setText("");
            if (this.f86315w) {
                this.f86310r.setBackgroundResource(R.color.e7);
                return;
            } else {
                this.f86310r.setBackgroundResource(R.color.e4);
                return;
            }
        }
        if (i16 == 1) {
            this.f86310r.setText("X");
            if (this.f86315w) {
                this.f86310r.setBackgroundResource(R.drawable.b5h);
                return;
            } else {
                this.f86310r.setBackgroundResource(R.drawable.b5g);
                return;
            }
        }
        if (i16 != 2) {
            this.f86300e = 0;
            return;
        }
        this.f86310r.setText(".");
        if (this.f86315w) {
            this.f86310r.setBackgroundResource(R.drawable.b5h);
        } else {
            this.f86310r.setBackgroundResource(R.drawable.b5g);
        }
    }

    public BaseNumberKeyboardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f86300e = 0;
        b(context);
    }
}
