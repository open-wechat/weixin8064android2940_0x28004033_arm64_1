package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.os.Bundle;
import android.text.InputFilter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import wq4.ij1;
import wq4.jo1;

/* loaded from: classes3.dex */
public final class ah extends z7 {
    public static final Set H = ph5.z.y0(new Integer[]{19, 6, 28, 25, 26, 27, 20, 21, 22, 23, 24, 29, 30});
    public static final InputFilter I = hg.f111977d;

    /* renamed from: J */
    public static final InputFilter f111247J = ig.f112090d;
    public static final int K = 10;
    public jo1 A;
    public String B;
    public kotlinx.coroutines.q2 C;
    public int D;
    public final oh5.g E;
    public final rg F;
    public final oh5.g G;

    /* renamed from: h */
    public di5.a f111248h;

    /* renamed from: i */
    public View f111249i;

    /* renamed from: m */
    public final MMPAGView f111250m;

    /* renamed from: n */
    public final TextView f111251n;

    /* renamed from: o */
    public final EditText f111252o;

    /* renamed from: p */
    public final View f111253p;

    /* renamed from: q */
    public final LinearLayout f111254q;

    /* renamed from: r */
    public final Map f111255r;

    /* renamed from: s */
    public final View f111256s;

    /* renamed from: t */
    public final View f111257t;

    /* renamed from: u */
    public final TextView f111258u;

    /* renamed from: v */
    public final TextView f111259v;

    /* renamed from: w */
    public final TextView f111260w;

    /* renamed from: x */
    public ij1 f111261x;

    /* renamed from: y */
    public jo1 f111262y;

    /* renamed from: z */
    public String f111263z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ah(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.aqi, (ViewGroup) this, true);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f111249i = viewInflate;
        MMPAGView mMPAGView = (MMPAGView) viewInflate.findViewById(R.id.gre);
        s65.k2 k2Var = s65.k2.f352543a;
        s65.i2[] i2VarArr = s65.i2.f352507d;
        mMPAGView.o(x52.nl.f420402a.a(s65.x5.f352689p));
        this.f111250m = mMPAGView;
        this.f111251n = (TextView) this.f111249i.findViewById(R.id.grf);
        this.f111252o = (EditText) this.f111249i.findViewById(R.id.grd);
        this.f111253p = this.f111249i.findViewById(R.id.c63);
        this.f111254q = (LinearLayout) this.f111249i.findViewById(R.id.c62);
        this.f111255r = new LinkedHashMap();
        this.f111256s = this.f111249i.findViewById(R.id.aud);
        View viewFindViewById = this.f111249i.findViewById(R.id.b5i);
        this.f111257t = viewFindViewById;
        TextView confirmBtn = (TextView) this.f111249i.findViewById(R.id.c9z);
        this.f111258u = confirmBtn;
        this.f111259v = (TextView) this.f111249i.findViewById(R.id.odf);
        this.f111260w = (TextView) this.f111249i.findViewById(R.id.cut);
        this.f111263z = "";
        this.B = "";
        this.D = K;
        this.E = oh5.h.a(new mg(this));
        this.F = new rg(this);
        this.G = oh5.h.a(new ng(this));
        this.f111249i.setOnTouchListener(fg.f111807d);
        j(false);
        viewFindViewById.setOnClickListener(new gg(this));
        kotlin.jvm.internal.o.f(confirmBtn, "confirmBtn");
        setTextBold(confirmBtn);
    }

    public static final void c(ah ahVar) {
        ahVar.getClass();
        zd2.v0 v0Var = (zd2.v0) qb2.nc.f334681a.i(zd2.v0.class);
        if (v0Var != null) {
            v0Var.D1 = false;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_FINDER_LIVE_SCREEN_CLEAR", false);
        com.tencent.mm.plugin.finder.live.plugin.i basePlugin = ahVar.getBasePlugin();
        if (basePlugin != null) {
            basePlugin.R0().statusChange(aj0.b.S2, bundle);
        }
    }

    private final androidx.lifecycle.k0 getLandScapeKeyBoardObserve() {
        return (androidx.lifecycle.k0) ((oh5.n) this.E).getValue();
    }

    public final jg getModifyBottomPage() {
        return (jg) ((oh5.n) this.G).getValue();
    }

    public final boolean d() {
        ij1 ij1Var = this.f111261x;
        return ((ij1Var != null ? ij1Var.getInteger(3) : 0) & 2) > 0;
    }

    public final void e() {
        if (d()) {
            EditText editText = this.f111252o;
            editText.setVisibility(8);
            this.f111251n.setVisibility(0);
            View view = this.f111256s;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansModifyGiftWidget", "changeToNormalMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansModifyGiftWidget", "changeToNormalMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ViewGroup.LayoutParams layoutParams = this.f111253p.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = 0;
            }
            if (editText != null) {
                editText.clearFocus();
            }
            Context context = getContext();
            Object systemService = context != null ? context.getSystemService("input_method") : null;
            InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
            if (inputMethodManager != null) {
                inputMethodManager.hideSoftInputFromWindow(editText.getWindowToken(), 0);
            }
        }
    }

    public final void f() {
        jo1 jo1Var = this.A;
        if (jo1Var != null) {
            String string = jo1Var != null ? jo1Var.getString(0) : null;
            jo1 jo1Var2 = this.f111262y;
            if (!kotlin.jvm.internal.o.b(string, jo1Var2 != null ? jo1Var2.getString(0) : null)) {
                j(true);
                return;
            }
        }
        if (!kotlin.jvm.internal.o.b(this.B, this.f111263z)) {
            if (this.B.length() > 0) {
                j(true);
                return;
            }
        }
        j(false);
    }

    public final void g(jo1 jo1Var) {
        this.A = jo1Var;
        ((LinkedHashMap) this.f111255r).forEach(new pg(this));
        kotlinx.coroutines.q2 q2Var = this.C;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        MMPAGView mMPAGView = this.f111250m;
        mMPAGView.n();
        mMPAGView.setProgress(0.0d);
        mMPAGView.setVisibility(8);
        jo1 jo1Var2 = this.A;
        if (jo1Var2 != null) {
            this.C = kotlinx.coroutines.l.d(getScope(), null, null, new og(jo1Var2, this, null), 3, null);
        }
        f();
    }

    public final di5.a getBackClickListener() {
        return this.f111248h;
    }

    public final View getRoot() {
        return this.f111249i;
    }

    /* JADX WARN: Removed duplicated region for block: B:165:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x02c1 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h(com.tencent.mm.ui.widget.dialog.v1 r23, wq4.ij1 r24, wq4.jo1 r25, wq4.e70 r26) {
        /*
            Method dump skipped, instructions count: 789
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.ah.h(com.tencent.mm.ui.widget.dialog.v1, wq4.ij1, wq4.jo1, wq4.e70):void");
    }

    public final void i() {
        com.tencent.mm.plugin.finder.live.plugin.i basePlugin;
        md2.k4 k4Var = md2.k4.f304092a;
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (!k4Var.Z1(context) || (basePlugin = getBasePlugin()) == null) {
            return;
        }
        ((zd2.x0) basePlugin.P0(zd2.x0.class)).A.removeObservers(basePlugin);
    }

    public final void j(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveFansModifyGiftWidget", "updateConfirmBtn canConfirm:" + z16, null);
        TextView confirmBtn = this.f111258u;
        confirmBtn.setEnabled(z16);
        md2.k4 k4Var = md2.k4.f304092a;
        kotlin.jvm.internal.o.f(confirmBtn, "confirmBtn");
        k4Var.X2(confirmBtn, z16, true);
    }

    public final void setBackClickListener(di5.a aVar) {
        this.f111248h = aVar;
    }

    public final void setRoot(View view) {
        kotlin.jvm.internal.o.g(view, "<set-?>");
        this.f111249i = view;
    }
}
