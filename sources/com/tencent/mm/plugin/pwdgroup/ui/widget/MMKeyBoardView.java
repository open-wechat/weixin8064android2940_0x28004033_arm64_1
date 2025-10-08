package com.tencent.mm.plugin.pwdgroup.ui.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.pwdgroup.ui.FacingCreateChatRoomAllInOneUI;
import ie0.a;
import java.util.ArrayList;
import sg3.p;
import sg3.u;
import tg3.c;
import tg3.d;

/* loaded from: classes13.dex */
public class MMKeyBoardView extends LinearLayout implements View.OnClickListener, View.OnLongClickListener {
    public int A;
    public int B;
    public float C;
    public ColorStateList D;
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public int f145566J;
    public int K;

    /* renamed from: d, reason: collision with root package name */
    public Button f145567d;

    /* renamed from: e, reason: collision with root package name */
    public Button f145568e;

    /* renamed from: f, reason: collision with root package name */
    public Button f145569f;

    /* renamed from: g, reason: collision with root package name */
    public Button f145570g;

    /* renamed from: h, reason: collision with root package name */
    public Button f145571h;

    /* renamed from: i, reason: collision with root package name */
    public Button f145572i;

    /* renamed from: m, reason: collision with root package name */
    public Button f145573m;

    /* renamed from: n, reason: collision with root package name */
    public Button f145574n;

    /* renamed from: o, reason: collision with root package name */
    public Button f145575o;

    /* renamed from: p, reason: collision with root package name */
    public Button f145576p;

    /* renamed from: q, reason: collision with root package name */
    public ImageButton f145577q;

    /* renamed from: r, reason: collision with root package name */
    public View f145578r;

    /* renamed from: s, reason: collision with root package name */
    public View f145579s;

    /* renamed from: t, reason: collision with root package name */
    public View f145580t;

    /* renamed from: u, reason: collision with root package name */
    public View f145581u;

    /* renamed from: v, reason: collision with root package name */
    public View f145582v;

    /* renamed from: w, reason: collision with root package name */
    public View f145583w;

    /* renamed from: x, reason: collision with root package name */
    public d f145584x;

    /* renamed from: y, reason: collision with root package name */
    public final Context f145585y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f145586z;

    public MMKeyBoardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public void a(String str) throws Resources.NotFoundException {
        FacingCreateChatRoomAllInOneUI facingCreateChatRoomAllInOneUI;
        MMPwdInputView mMPwdInputView;
        d dVar = this.f145584x;
        if (dVar == null || !this.f145586z || (mMPwdInputView = (facingCreateChatRoomAllInOneUI = ((p) dVar).f356035a).f145547o) == null) {
            return;
        }
        boolean z16 = facingCreateChatRoomAllInOneUI.f145541f;
        StringBuilder sb6 = mMPwdInputView.f145587d;
        if (!z16) {
            if (TextUtils.isEmpty(str) || mMPwdInputView.f145588e) {
                return;
            }
            sb6.append(str);
            mMPwdInputView.a();
            mMPwdInputView.c();
            return;
        }
        mMPwdInputView.b();
        if (!TextUtils.isEmpty(str) && !mMPwdInputView.f145588e) {
            sb6.append(str);
            mMPwdInputView.a();
            mMPwdInputView.c();
        }
        facingCreateChatRoomAllInOneUI.Q6(u.Normal);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        d dVar;
        FacingCreateChatRoomAllInOneUI facingCreateChatRoomAllInOneUI;
        MMPwdInputView mMPwdInputView;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/pwdgroup/ui/widget/MMKeyBoardView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean z16 = this.f145586z;
        if (!z16) {
            a.h(this, "com/tencent/mm/plugin/pwdgroup/ui/widget/MMKeyBoardView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (view == this.f145567d) {
            a("0");
        } else if (view == this.f145568e) {
            a("1");
        } else if (view == this.f145569f) {
            a("2");
        } else if (view == this.f145570g) {
            a("3");
        } else if (view == this.f145571h) {
            a("4");
        } else if (view == this.f145572i) {
            a("5");
        } else if (view == this.f145573m) {
            a("6");
        } else if (view == this.f145574n) {
            a("7");
        } else if (view == this.f145575o) {
            a("8");
        } else if (view == this.f145576p) {
            a("9");
        } else if (view == this.f145577q && (dVar = this.f145584x) != null && z16 && (mMPwdInputView = (facingCreateChatRoomAllInOneUI = ((p) dVar).f356035a).f145547o) != null) {
            if (facingCreateChatRoomAllInOneUI.f145541f) {
                mMPwdInputView.b();
                facingCreateChatRoomAllInOneUI.Q6(u.Normal);
            } else {
                int i16 = mMPwdInputView.f145589f;
                if (i16 > 0) {
                    mMPwdInputView.f145587d.deleteCharAt(i16 - 1);
                }
                mMPwdInputView.a();
                mMPwdInputView.c();
            }
        }
        a.h(this, "com/tencent/mm/plugin/pwdgroup/ui/widget/MMKeyBoardView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onDraw(Canvas canvas) {
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        this.F = getWidth();
        this.G = getHeight();
        int i26 = this.B;
        int i27 = -i26;
        int i28 = this.f145566J;
        int i29 = (i28 - i26) + 1;
        int i36 = ((i28 * 2) - i26) + 2;
        int i37 = this.K;
        int i38 = i37 + 2;
        int i39 = (i37 * 2) + 3;
        int i46 = (i37 * 3) + 4;
        this.f145568e.layout(i27, 1, this.H + i27, this.I + 1);
        this.f145569f.layout(i29, 1, this.H + i29, this.I + 1);
        this.f145570g.layout(i36, 1, this.H + i36, this.I + 1);
        this.f145571h.layout(i27, i38, this.H + i27, this.I + i38);
        this.f145572i.layout(i29, i38, this.H + i29, this.I + i38);
        this.f145573m.layout(i36, i38, this.H + i36, this.I + i38);
        this.f145574n.layout(i27, i39, this.H + i27, this.I + i39);
        this.f145575o.layout(i29, i39, this.H + i29, this.I + i39);
        this.f145576p.layout(i36, i39, this.H + i36, this.I + i39);
        this.f145567d.layout(i29, i46, this.H + i29, this.I + i46);
        this.f145577q.layout(i36, i46, this.H + i36, this.I + i46);
        View view = this.f145578r;
        int i47 = this.A;
        view.layout(0, i47 + 1, this.F, i47 + 1 + 1);
        View view2 = this.f145579s;
        int i48 = this.A;
        view2.layout(0, i38 + i48, this.F, i38 + i48 + 1);
        View view3 = this.f145580t;
        int i49 = this.A;
        view3.layout(0, i39 + i49, this.F, i39 + i49 + 1);
        View view4 = this.f145581u;
        int i56 = this.A;
        view4.layout(0, i46 + i56, this.F, i46 + i56 + 1);
        View view5 = this.f145582v;
        int i57 = this.f145566J;
        view5.layout(i57 + 1, this.A, i57 + 2, this.G);
        View view6 = this.f145583w;
        int i58 = this.f145566J;
        view6.layout((i58 * 2) + 2, this.A, (i58 * 2) + 3, this.G);
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) throws Resources.NotFoundException {
        d dVar;
        MMPwdInputView mMPwdInputView;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/pwdgroup/ui/widget/MMKeyBoardView", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        if (view == this.f145577q && (dVar = this.f145584x) != null && this.f145586z && (mMPwdInputView = ((p) dVar).f356035a.f145547o) != null) {
            mMPwdInputView.b();
        }
        a.i(false, this, "com/tencent/mm/plugin/pwdgroup/ui/widget/MMKeyBoardView", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        this.F = getWidth();
        int height = getHeight();
        this.G = height;
        int i18 = this.F;
        if (i18 != 0 && height != 0) {
            int i19 = (i18 - 2) / 3;
            this.f145566J = i19;
            int i26 = this.A;
            int i27 = ((height - i26) - 4) / 4;
            this.K = i27;
            this.H = i19 + (this.B * 2);
            this.I = i27 + (i26 * 2);
        }
        this.f145568e.measure(View.MeasureSpec.makeMeasureSpec(this.H, 1073741824), View.MeasureSpec.makeMeasureSpec(this.I, 1073741824));
        this.f145569f.measure(View.MeasureSpec.makeMeasureSpec(this.H, 1073741824), View.MeasureSpec.makeMeasureSpec(this.I, 1073741824));
        this.f145570g.measure(View.MeasureSpec.makeMeasureSpec(this.H, 1073741824), View.MeasureSpec.makeMeasureSpec(this.I, 1073741824));
        this.f145571h.measure(View.MeasureSpec.makeMeasureSpec(this.H, 1073741824), View.MeasureSpec.makeMeasureSpec(this.I, 1073741824));
        this.f145572i.measure(View.MeasureSpec.makeMeasureSpec(this.H, 1073741824), View.MeasureSpec.makeMeasureSpec(this.I, 1073741824));
        this.f145573m.measure(View.MeasureSpec.makeMeasureSpec(this.H, 1073741824), View.MeasureSpec.makeMeasureSpec(this.I, 1073741824));
        this.f145574n.measure(View.MeasureSpec.makeMeasureSpec(this.H, 1073741824), View.MeasureSpec.makeMeasureSpec(this.I, 1073741824));
        this.f145575o.measure(View.MeasureSpec.makeMeasureSpec(this.H, 1073741824), View.MeasureSpec.makeMeasureSpec(this.I, 1073741824));
        this.f145576p.measure(View.MeasureSpec.makeMeasureSpec(this.H, 1073741824), View.MeasureSpec.makeMeasureSpec(this.I, 1073741824));
        this.f145567d.measure(View.MeasureSpec.makeMeasureSpec(this.H, 1073741824), View.MeasureSpec.makeMeasureSpec(this.I, 1073741824));
        this.f145577q.measure(View.MeasureSpec.makeMeasureSpec(this.H, 1073741824), View.MeasureSpec.makeMeasureSpec(this.I, 1073741824));
        this.f145578r.measure(View.MeasureSpec.makeMeasureSpec(this.F, 1073741824), View.MeasureSpec.makeMeasureSpec(1, 1073741824));
        this.f145579s.measure(View.MeasureSpec.makeMeasureSpec(this.F, 1073741824), View.MeasureSpec.makeMeasureSpec(1, 1073741824));
        this.f145580t.measure(View.MeasureSpec.makeMeasureSpec(this.F, 1073741824), View.MeasureSpec.makeMeasureSpec(1, 1073741824));
        this.f145581u.measure(View.MeasureSpec.makeMeasureSpec(this.F, 1073741824), View.MeasureSpec.makeMeasureSpec(1, 1073741824));
        this.f145582v.measure(View.MeasureSpec.makeMeasureSpec(1, 1073741824), View.MeasureSpec.makeMeasureSpec(this.G, 1073741824));
        this.f145583w.measure(View.MeasureSpec.makeMeasureSpec(1, 1073741824), View.MeasureSpec.makeMeasureSpec(this.G, 1073741824));
    }

    public void setKeyBoardEnable(boolean z16) {
        this.f145586z = z16;
        this.f145567d.setEnabled(z16);
        this.f145568e.setEnabled(z16);
        this.f145569f.setEnabled(z16);
        this.f145570g.setEnabled(z16);
        this.f145571h.setEnabled(z16);
        this.f145572i.setEnabled(z16);
        this.f145573m.setEnabled(z16);
        this.f145574n.setEnabled(z16);
        this.f145575o.setEnabled(z16);
        this.f145576p.setEnabled(z16);
        this.f145577q.setEnabled(z16);
    }

    public void setOnInputDeleteListener(d dVar) {
        this.f145584x = dVar;
    }

    public MMKeyBoardView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet);
        this.f145586z = true;
        this.f145585y = context;
        this.A = getResources().getDimensionPixelSize(R.dimen.a3e);
        this.B = getResources().getDimensionPixelSize(R.dimen.a3f);
        this.C = getResources().getDimensionPixelSize(R.dimen.a3g);
        this.D = getResources().getColorStateList(R.color.f36119v6);
        this.E = getResources().getColor(R.color.f36118v5);
        this.f145567d = new Button(context);
        this.f145568e = new Button(context);
        this.f145569f = new Button(context);
        this.f145570g = new Button(context);
        this.f145571h = new Button(context);
        this.f145572i = new Button(context);
        this.f145573m = new Button(context);
        this.f145574n = new Button(context);
        this.f145575o = new Button(context);
        this.f145576p = new Button(context);
        this.f145577q = new ImageButton(context);
        this.f145578r = new View(context);
        this.f145578r = new View(context);
        this.f145579s = new View(context);
        this.f145580t = new View(context);
        this.f145581u = new View(context);
        this.f145582v = new View(context);
        this.f145583w = new View(context);
        this.f145567d.setBackgroundResource(R.drawable.f38672ai3);
        this.f145568e.setBackgroundResource(R.drawable.f38672ai3);
        this.f145569f.setBackgroundResource(R.drawable.f38672ai3);
        this.f145570g.setBackgroundResource(R.drawable.f38672ai3);
        this.f145571h.setBackgroundResource(R.drawable.f38672ai3);
        this.f145572i.setBackgroundResource(R.drawable.f38672ai3);
        this.f145573m.setBackgroundResource(R.drawable.f38672ai3);
        this.f145574n.setBackgroundResource(R.drawable.f38672ai3);
        this.f145575o.setBackgroundResource(R.drawable.f38672ai3);
        this.f145572i.setBackgroundResource(R.drawable.f38672ai3);
        this.f145576p.setBackgroundResource(R.drawable.f38672ai3);
        this.f145577q.setBackgroundResource(R.drawable.f38672ai3);
        this.f145577q.setImageResource(R.drawable.f38673ai4);
        this.f145577q.setContentDescription("\u5220\u9664");
        this.f145567d.setText("0");
        this.f145568e.setText("1");
        this.f145569f.setText("2");
        this.f145570g.setText("3");
        this.f145571h.setText("4");
        this.f145572i.setText("5");
        this.f145573m.setText("6");
        this.f145574n.setText("7");
        this.f145575o.setText("8");
        this.f145576p.setText("9");
        this.f145567d.setGravity(17);
        this.f145568e.setGravity(17);
        this.f145569f.setGravity(17);
        this.f145570g.setGravity(17);
        this.f145571h.setGravity(17);
        this.f145572i.setGravity(17);
        this.f145573m.setGravity(17);
        this.f145574n.setGravity(17);
        this.f145575o.setGravity(17);
        this.f145576p.setGravity(17);
        this.f145567d.setTextSize(0, this.C);
        this.f145568e.setTextSize(0, this.C);
        this.f145569f.setTextSize(0, this.C);
        this.f145570g.setTextSize(0, this.C);
        this.f145571h.setTextSize(0, this.C);
        this.f145572i.setTextSize(0, this.C);
        this.f145573m.setTextSize(0, this.C);
        this.f145574n.setTextSize(0, this.C);
        this.f145575o.setTextSize(0, this.C);
        this.f145576p.setTextSize(0, this.C);
        this.f145567d.setTextColor(this.D);
        this.f145568e.setTextColor(this.D);
        this.f145569f.setTextColor(this.D);
        this.f145570g.setTextColor(this.D);
        this.f145571h.setTextColor(this.D);
        this.f145572i.setTextColor(this.D);
        this.f145573m.setTextColor(this.D);
        this.f145574n.setTextColor(this.D);
        this.f145575o.setTextColor(this.D);
        this.f145576p.setTextColor(this.D);
        this.f145567d.setOnClickListener(this);
        this.f145568e.setOnClickListener(this);
        this.f145569f.setOnClickListener(this);
        this.f145570g.setOnClickListener(this);
        this.f145571h.setOnClickListener(this);
        this.f145572i.setOnClickListener(this);
        this.f145573m.setOnClickListener(this);
        this.f145574n.setOnClickListener(this);
        this.f145575o.setOnClickListener(this);
        this.f145576p.setOnClickListener(this);
        this.f145577q.setOnClickListener(this);
        this.f145577q.setOnLongClickListener(this);
        this.f145578r.setBackgroundColor(this.E);
        this.f145578r.setBackgroundColor(this.E);
        this.f145579s.setBackgroundColor(this.E);
        this.f145580t.setBackgroundColor(this.E);
        this.f145581u.setBackgroundColor(this.E);
        this.f145582v.setBackgroundColor(this.E);
        this.f145583w.setBackgroundColor(this.E);
        addView(this.f145567d);
        addView(this.f145568e);
        addView(this.f145569f);
        addView(this.f145570g);
        addView(this.f145571h);
        addView(this.f145572i);
        addView(this.f145573m);
        addView(this.f145574n);
        addView(this.f145575o);
        addView(this.f145576p);
        addView(this.f145577q);
        addView(this.f145578r);
        addView(this.f145579s);
        addView(this.f145580t);
        addView(this.f145581u);
        addView(this.f145582v);
        addView(this.f145583w);
        post(new c(this));
    }
}
