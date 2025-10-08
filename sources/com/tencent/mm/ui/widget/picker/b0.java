package com.tencent.mm.ui.widget.picker;

import android.content.Context;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.LinearLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tencent.mm.R;
import com.tencent.mm.ui.lk;
import com.tencent.wxmm.v2helper;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class b0 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final boolean A;
    public x B;
    public a0 C;

    /* renamed from: d, reason: collision with root package name */
    public o9.i f198837d;

    /* renamed from: e, reason: collision with root package name */
    public View f198838e;

    /* renamed from: f, reason: collision with root package name */
    public final Context f198839f;

    /* renamed from: g, reason: collision with root package name */
    public int f198840g;

    /* renamed from: h, reason: collision with root package name */
    public BottomSheetBehavior f198841h;

    /* renamed from: i, reason: collision with root package name */
    public Button f198842i;

    /* renamed from: m, reason: collision with root package name */
    public Button f198843m;

    /* renamed from: n, reason: collision with root package name */
    public final String[] f198844n;

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f198845o;

    /* renamed from: p, reason: collision with root package name */
    public final ArrayList f198846p;

    /* renamed from: q, reason: collision with root package name */
    public CustomOptionPickNew f198847q;

    /* renamed from: r, reason: collision with root package name */
    public CustomOptionPickNew f198848r;

    /* renamed from: s, reason: collision with root package name */
    public CustomOptionPickNew f198849s;

    /* renamed from: t, reason: collision with root package name */
    public z f198850t;

    /* renamed from: u, reason: collision with root package name */
    public y f198851u;

    /* renamed from: v, reason: collision with root package name */
    public LinearLayout f198852v;

    /* renamed from: w, reason: collision with root package name */
    public LinearLayout f198853w;

    /* renamed from: x, reason: collision with root package name */
    public LinearLayout f198854x;

    /* renamed from: y, reason: collision with root package name */
    public LinearLayout f198855y;

    /* renamed from: z, reason: collision with root package name */
    public LinearLayout f198856z;

    public b0(Context context, String[] strArr) {
        this.f198845o = null;
        this.f198846p = null;
        this.A = false;
        this.f198839f = context;
        this.f198844n = strArr;
        e();
    }

    public final String[] a(int i16) {
        ArrayList arrayList;
        ArrayList arrayList2 = this.f198845o;
        if (arrayList2 == null || (arrayList = (ArrayList) arrayList2.get(i16)) == null) {
            return null;
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public int b() {
        CustomOptionPickNew customOptionPickNew = this.f198847q;
        if (customOptionPickNew != null) {
            return customOptionPickNew.getValue();
        }
        return 0;
    }

    public final String[] c(int i16) {
        ArrayList arrayList;
        ArrayList arrayList2 = this.f198846p;
        if (arrayList2 == null || (arrayList = (ArrayList) arrayList2.get(i16)) == null) {
            return null;
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public void d() {
        o9.i iVar = this.f198837d;
        if (iVar != null) {
            iVar.dismiss();
        }
    }

    public final void e() {
        Context context = this.f198839f;
        this.f198837d = new o9.i(context, 0);
        View viewInflate = View.inflate(context, R.layout.byt, null);
        this.f198838e = viewInflate;
        this.f198855y = (LinearLayout) viewInflate.findViewById(R.id.kk6);
        this.f198852v = (LinearLayout) this.f198838e.findViewById(R.id.f42542kk4);
        this.f198856z = (LinearLayout) this.f198838e.findViewById(R.id.qmx);
        CustomOptionPickNew customOptionPickNew = new CustomOptionPickNew(context);
        this.f198847q = customOptionPickNew;
        customOptionPickNew.setOptionsArray(this.f198844n);
        this.f198852v.removeAllViews();
        this.f198852v.setGravity(17);
        this.f198852v.addView(this.f198847q.getView(), new LinearLayout.LayoutParams(-2, -1));
        this.f198853w = (LinearLayout) this.f198838e.findViewById(R.id.kk7);
        this.f198854x = (LinearLayout) this.f198838e.findViewById(R.id.kk_);
        if (this.f198845o != null) {
            this.f198853w.setVisibility(0);
            this.f198848r = new CustomOptionPickNew(context);
            this.f198853w.removeAllViews();
            this.f198853w.setGravity(17);
            this.f198853w.addView(this.f198848r.getView(), new LinearLayout.LayoutParams(-2, -1));
            this.f198848r.setOptionsArray(a(this.f198847q.getValue()));
            this.f198847q.setOnValueChangedListener(new p(this));
        } else {
            this.f198853w.setVisibility(8);
            CustomOptionPickNew customOptionPickNew2 = this.f198847q;
            if (customOptionPickNew2 != null) {
                customOptionPickNew2.setOnValueChangedListener(new q(this));
            }
        }
        if (this.f198846p != null) {
            this.f198854x.setVisibility(0);
            this.f198849s = new CustomOptionPickNew(context);
            this.f198854x.removeAllViews();
            this.f198854x.setGravity(17);
            this.f198854x.addView(this.f198849s.getView(), new LinearLayout.LayoutParams(-2, -1));
            this.f198849s.setOptionsArray(c(this.f198848r.getValue()));
            this.f198848r.setOnValueChangedListener(new r(this));
        } else {
            this.f198854x.setVisibility(8);
            CustomOptionPickNew customOptionPickNew3 = this.f198848r;
            if (customOptionPickNew3 != null) {
                customOptionPickNew3.setOnValueChangedListener(new s(this));
            }
        }
        Button button = (Button) this.f198838e.findViewById(R.id.khs);
        this.f198842i = button;
        button.setOnClickListener(new t(this));
        Button button2 = (Button) this.f198838e.findViewById(R.id.b5i);
        this.f198843m = button2;
        button2.setOnClickListener(new u(this));
        ((Button) this.f198838e.findViewById(R.id.b1e)).setOnClickListener(new v(this));
        this.f198837d.setContentView(this.f198838e);
        this.f198840g = lk.a(context, v2helper.EMethodSetPlayerPreCorrectCofOn);
        BottomSheetBehavior bottomSheetBehaviorY = BottomSheetBehavior.y((View) this.f198838e.getParent());
        this.f198841h = bottomSheetBehaviorY;
        if (bottomSheetBehaviorY != null) {
            bottomSheetBehaviorY.A(this.f198840g);
            this.f198841h.f26074p = false;
        }
        this.f198837d.setOnDismissListener(new w(this));
    }

    public boolean f() {
        return this.f198849s != null;
    }

    public void g(View view) {
        LinearLayout linearLayout = this.f198855y;
        if (linearLayout != null) {
            if (view == null) {
                linearLayout.setVisibility(8);
                return;
            }
            linearLayout.setVisibility(0);
            this.f198855y.removeAllViews();
            this.f198855y.setGravity(17);
            this.f198855y.addView(view, new LinearLayout.LayoutParams(-1, -2));
        }
    }

    public void h(int i16) {
        Button button = this.f198842i;
        if (button != null) {
            Context context = this.f198839f;
            button.setTextColor(context.getResources().getColor(R.color.f35675io));
            if (i16 == 0) {
                this.f198842i.setBackgroundResource(R.drawable.f37860jk);
                return;
            }
            if (i16 == 1) {
                this.f198842i.setBackgroundResource(R.drawable.f37866jr);
                this.f198842i.setTextColor(context.getResources().getColor(R.color.aax));
            } else {
                if (i16 != 2) {
                    return;
                }
                this.f198842i.setBackgroundResource(R.drawable.f37870jw);
            }
        }
    }

    public void i(int i16) {
        CustomOptionPickNew customOptionPickNew = this.f198847q;
        if (customOptionPickNew != null) {
            customOptionPickNew.setValue(i16);
            this.f198847q.c(i16);
            CustomOptionPickNew customOptionPickNew2 = this.f198848r;
            if (customOptionPickNew2 == null || this.f198845o == null) {
                return;
            }
            customOptionPickNew2.setOptionsArray(a(i16));
        }
    }

    public void j(int i16, int i17) {
        CustomOptionPickNew customOptionPickNew = this.f198847q;
        if (customOptionPickNew == null || this.f198848r == null) {
            return;
        }
        customOptionPickNew.setValue(i16);
        this.f198847q.c(i16);
        this.f198848r.setOptionsArray(a(i16));
        this.f198848r.setValue(i17);
        this.f198848r.c(i17);
        this.f198848r.invalidate();
    }

    public void k(int i16, int i17, int i18) {
        CustomOptionPickNew customOptionPickNew = this.f198847q;
        if (customOptionPickNew == null || this.f198848r == null || this.f198849s == null) {
            return;
        }
        customOptionPickNew.setValue(i16);
        this.f198847q.c(i16);
        this.f198848r.setOptionsArray(a(i16));
        this.f198848r.setValue(i17);
        this.f198848r.c(i17);
        this.f198848r.invalidate();
        this.f198849s.setOptionsArray(c(i17));
        this.f198849s.setValue(i18);
        this.f198849s.c(i18);
        this.f198849s.invalidate();
    }

    public void l() {
        o9.i iVar = this.f198837d;
        if (iVar != null) {
            iVar.show();
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
    }

    public b0(Context context, ArrayList arrayList) {
        this.f198845o = null;
        this.f198846p = null;
        this.A = false;
        this.f198839f = context;
        if (arrayList != null) {
            this.f198844n = (String[]) arrayList.toArray(new String[arrayList.size()]);
        }
        e();
    }

    public b0(Context context, ArrayList arrayList, ArrayList arrayList2) {
        this.f198845o = null;
        this.f198846p = null;
        this.A = false;
        this.f198839f = context;
        if (arrayList != null) {
            this.f198844n = (String[]) arrayList.toArray(new String[arrayList.size()]);
        }
        this.f198845o = arrayList2;
        e();
    }

    public b0(Context context, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, boolean z16) {
        this.f198845o = null;
        this.f198846p = null;
        this.A = false;
        this.f198839f = context;
        if (arrayList != null) {
            this.f198844n = (String[]) arrayList.toArray(new String[arrayList.size()]);
        }
        this.f198845o = arrayList2;
        this.f198846p = arrayList3;
        this.A = z16;
        e();
    }
}
