package com.tencent.mm.plugin.lite.keyboard;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputConnection;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.gridlayout.widget.GridLayout;
import com.tencent.mm.plugin.appbrand.widget.input.v4;
import com.tencent.mm.plugin.appbrand.widget.input.w4;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import ee1.b;
import f03.q0;
import f03.r0;
import f03.s0;
import is4.a;
import qy1.d;

/* loaded from: classes12.dex */
public class LiteAppPayKeyboardView extends RelativeLayout {

    /* renamed from: z */
    public static final View.AccessibilityDelegate f135239z = new q0();

    /* renamed from: d */
    public TextView f135240d;

    /* renamed from: e */
    public TextView f135241e;

    /* renamed from: f */
    public TextView f135242f;

    /* renamed from: g */
    public TextView f135243g;

    /* renamed from: h */
    public TextView f135244h;

    /* renamed from: i */
    public TextView f135245i;

    /* renamed from: m */
    public TextView f135246m;

    /* renamed from: n */
    public TextView f135247n;

    /* renamed from: o */
    public TextView f135248o;

    /* renamed from: p */
    public TextView f135249p;

    /* renamed from: q */
    public TextView f135250q;

    /* renamed from: r */
    public TextView f135251r;

    /* renamed from: s */
    public View f135252s;

    /* renamed from: t */
    public WeImageView f135253t;

    /* renamed from: u */
    public LinearLayout f135254u;

    /* renamed from: v */
    public Boolean f135255v;

    /* renamed from: w */
    public final boolean f135256w;

    /* renamed from: x */
    public int f135257x;

    /* renamed from: y */
    public InputConnection f135258y;

    public LiteAppPayKeyboardView(Context context) {
        super(context);
        this.f135255v = null;
        this.f135256w = true;
        this.f135257x = 2;
        b();
    }

    public final ColorStateList a(int i16) {
        int[][] iArr = {new int[]{R.attr.state_pressed}, new int[]{-16842910}, new int[0]};
        int[] iArr2 = new int[3];
        Boolean bool = this.f135255v;
        float f16 = 1.0f - (bool != null ? bool.booleanValue() ^ true : oj.C() ? 0.6f : 0.1f);
        iArr2[0] = Color.argb(Color.alpha(i16), Math.round(Color.red(i16) * f16), Math.round(Color.green(i16) * f16), Math.round(f16 * Color.blue(i16)));
        iArr2[1] = Color.argb(Math.round(Color.alpha(i16) * 0.6f), Color.red(i16), Color.green(i16), Color.blue(i16));
        iArr2[2] = i16;
        return new ColorStateList(iArr, iArr2);
    }

    public final void b() {
        if (this.f135256w) {
            LayoutInflater.from(getContext()).inflate(com.tencent.mm.R.layout.bq3, (ViewGroup) this, true);
        } else {
            LayoutInflater.from(getContext()).inflate(com.tencent.mm.R.layout.bq4, (ViewGroup) this, true);
        }
        this.f135254u = (LinearLayout) findViewById(com.tencent.mm.R.id.keyboard_base);
        this.f135249p = (TextView) findViewById(com.tencent.mm.R.id.keyboard_0);
        this.f135240d = (TextView) findViewById(com.tencent.mm.R.id.keyboard_1);
        this.f135241e = (TextView) findViewById(com.tencent.mm.R.id.keyboard_2);
        this.f135242f = (TextView) findViewById(com.tencent.mm.R.id.keyboard_3);
        this.f135243g = (TextView) findViewById(com.tencent.mm.R.id.keyboard_4);
        this.f135244h = (TextView) findViewById(com.tencent.mm.R.id.keyboard_5);
        this.f135245i = (TextView) findViewById(com.tencent.mm.R.id.keyboard_6);
        this.f135246m = (TextView) findViewById(com.tencent.mm.R.id.keyboard_7);
        this.f135247n = (TextView) findViewById(com.tencent.mm.R.id.keyboard_8);
        this.f135248o = (TextView) findViewById(com.tencent.mm.R.id.keyboard_9);
        this.f135250q = (TextView) findViewById(com.tencent.mm.R.id.keyboard_dot);
        this.f135252s = findViewById(com.tencent.mm.R.id.keyboard_del);
        this.f135251r = (TextView) findViewById(com.tencent.mm.R.id.keyboard_action);
        this.f135253t = (WeImageView) findViewById(com.tencent.mm.R.id.keyboard_del_img);
        if (this.f135251r == null) {
            this.f135251r = new TextView(getContext());
        }
        this.f135251r.setTypeface(Typeface.defaultFromStyle(1));
        this.f135251r.setTextSize(1, a.q(getContext()) * 17.0f);
        r0 r0Var = new r0(this);
        this.f135254u.setOnClickListener(r0Var);
        this.f135249p.setOnClickListener(r0Var);
        this.f135240d.setOnClickListener(r0Var);
        this.f135241e.setOnClickListener(r0Var);
        this.f135242f.setOnClickListener(r0Var);
        this.f135243g.setOnClickListener(r0Var);
        this.f135244h.setOnClickListener(r0Var);
        this.f135245i.setOnClickListener(r0Var);
        this.f135246m.setOnClickListener(r0Var);
        this.f135247n.setOnClickListener(r0Var);
        this.f135248o.setOnClickListener(r0Var);
        this.f135252s.setOnClickListener(r0Var);
        this.f135250q.setOnClickListener(r0Var);
        this.f135251r.setOnClickListener(r0Var);
        if (d.g().l("clicfg_android_liteapp_pay_keyboard_accessibility_switch", false, true, true)) {
            View view = this.f135252s;
            View.AccessibilityDelegate accessibilityDelegate = f135239z;
            view.setAccessibilityDelegate(accessibilityDelegate);
            this.f135251r.setAccessibilityDelegate(accessibilityDelegate);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void c(b bVar) {
        if (bVar == 0) {
            return;
        }
        if (bVar == 0) {
            this.f135258y = null;
            return;
        }
        if (bVar instanceof View) {
            View view = (View) bVar;
            w4 w4VarA = v4.a(view.getContext());
            if (w4VarA != null) {
                w4VarA.hideVKB();
            }
            view.requestFocus();
        }
        this.f135258y = bVar.a();
    }

    public void setActionText(String str) {
        this.f135251r.setText(str);
    }

    public void setConfirmBgColor(int i16) {
        this.f135251r.getBackground().setTintList(a(i16));
    }

    public void setConfirmColor(int i16) {
        this.f135251r.setTextColor(a(i16));
    }

    public void setForceLight(boolean z16) {
        Boolean boolValueOf = Boolean.valueOf(z16);
        this.f135255v = boolValueOf;
        if (boolValueOf.booleanValue() && oj.C()) {
            this.f135240d.setTextColor(getResources().getColor(com.tencent.mm.R.color.UN_BW_0_Alpha_0_9));
            this.f135240d.setBackgroundResource(com.tencent.mm.R.drawable.aj_);
            this.f135241e.setTextColor(getResources().getColor(com.tencent.mm.R.color.UN_BW_0_Alpha_0_9));
            this.f135241e.setBackgroundResource(com.tencent.mm.R.drawable.aj_);
            this.f135242f.setTextColor(getResources().getColor(com.tencent.mm.R.color.UN_BW_0_Alpha_0_9));
            this.f135242f.setBackgroundResource(com.tencent.mm.R.drawable.aj_);
            this.f135243g.setTextColor(getResources().getColor(com.tencent.mm.R.color.UN_BW_0_Alpha_0_9));
            this.f135243g.setBackgroundResource(com.tencent.mm.R.drawable.aj_);
            this.f135244h.setTextColor(getResources().getColor(com.tencent.mm.R.color.UN_BW_0_Alpha_0_9));
            this.f135244h.setBackgroundResource(com.tencent.mm.R.drawable.aj_);
            this.f135245i.setTextColor(getResources().getColor(com.tencent.mm.R.color.UN_BW_0_Alpha_0_9));
            this.f135245i.setBackgroundResource(com.tencent.mm.R.drawable.aj_);
            this.f135246m.setTextColor(getResources().getColor(com.tencent.mm.R.color.UN_BW_0_Alpha_0_9));
            this.f135246m.setBackgroundResource(com.tencent.mm.R.drawable.aj_);
            this.f135247n.setTextColor(getResources().getColor(com.tencent.mm.R.color.UN_BW_0_Alpha_0_9));
            this.f135247n.setBackgroundResource(com.tencent.mm.R.drawable.aj_);
            this.f135248o.setTextColor(getResources().getColor(com.tencent.mm.R.color.UN_BW_0_Alpha_0_9));
            this.f135248o.setBackgroundResource(com.tencent.mm.R.drawable.aj_);
            this.f135250q.setTextColor(getResources().getColor(com.tencent.mm.R.color.UN_BW_0_Alpha_0_9));
            this.f135250q.setBackgroundResource(com.tencent.mm.R.drawable.aj_);
            this.f135249p.setTextColor(getResources().getColor(com.tencent.mm.R.color.UN_BW_0_Alpha_0_9));
            this.f135249p.setBackgroundResource(com.tencent.mm.R.drawable.aj_);
            this.f135252s.setBackgroundResource(com.tencent.mm.R.drawable.aj_);
            this.f135253t.setEnableColorFilter(false);
            this.f135254u.setBackgroundResource(com.tencent.mm.R.color.UN_BW_97);
        }
    }

    public void setHeightListener(s0 s0Var) {
    }

    public void setIsOnlySupportInteger(boolean z16) {
        if (z16) {
            this.f135250q.setVisibility(8);
            ViewGroup.LayoutParams layoutParams = this.f135249p.getLayoutParams();
            if (layoutParams == null || !(layoutParams instanceof GridLayout.LayoutParams)) {
                return;
            }
            GridLayout.LayoutParams layoutParams2 = (GridLayout.LayoutParams) layoutParams;
            layoutParams2.f7227b = GridLayout.l(0, 3, GridLayout.f7213w, 1.0f);
            this.f135249p.setLayoutParams(layoutParams2);
            return;
        }
        this.f135250q.setVisibility(0);
        ViewGroup.LayoutParams layoutParams3 = this.f135249p.getLayoutParams();
        if (layoutParams3 == null || !(layoutParams3 instanceof GridLayout.LayoutParams)) {
            return;
        }
        GridLayout.LayoutParams layoutParams4 = (GridLayout.LayoutParams) layoutParams3;
        layoutParams4.f7227b = GridLayout.l(0, 2, GridLayout.f7213w, 1.0f);
        this.f135249p.setLayoutParams(layoutParams4);
    }

    public void setXMode(int i16) {
        this.f135257x = i16;
        if (i16 == 1) {
            this.f135250q.setText("X");
        } else if (i16 == 2) {
            this.f135250q.setText(".");
        }
    }

    public LiteAppPayKeyboardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f135255v = null;
        this.f135256w = true;
        this.f135257x = 2;
        b();
    }

    public LiteAppPayKeyboardView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f135255v = null;
        this.f135256w = true;
        this.f135257x = 2;
        b();
    }
}
