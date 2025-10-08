package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import wq4.al2;
import wq4.oj1;

/* loaded from: classes.dex */
public final class hh extends z7 implements View.OnClickListener {

    /* renamed from: h */
    public di5.a f111978h;

    /* renamed from: i */
    public View f111979i;

    /* renamed from: m */
    public final View f111980m;

    /* renamed from: n */
    public final View f111981n;

    /* renamed from: o */
    public final EditText f111982o;

    /* renamed from: p */
    public final TextView f111983p;

    /* renamed from: q */
    public final oh5.g f111984q;

    /* renamed from: r */
    public String f111985r;

    /* renamed from: s */
    public String f111986s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hh(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.aqk, (ViewGroup) this, true);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f111979i = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.ds7);
        this.f111980m = viewFindViewById;
        View viewFindViewById2 = this.f111979i.findViewById(R.id.ds8);
        this.f111981n = viewFindViewById2;
        TextView title = (TextView) this.f111979i.findViewById(R.id.dsa);
        EditText editText = (EditText) this.f111979i.findViewById(R.id.jpt);
        this.f111982o = editText;
        WeImageView weImageView = (WeImageView) this.f111979i.findViewById(R.id.ds9);
        TextView textView = (TextView) this.f111979i.findViewById(R.id.jpp);
        this.f111983p = textView;
        this.f111984q = oh5.h.a(new gh(this));
        this.f111985r = "";
        this.f111986s = "";
        kotlin.jvm.internal.o.f(title, "title");
        com.tencent.mm.ui.sj.a(title);
        d(false);
        viewFindViewById.setOnClickListener(this);
        viewFindViewById2.setOnClickListener(this);
        weImageView.setOnClickListener(this);
        textView.setOnClickListener(this);
        md2.k4.f304092a.Y2(editText, null, 6, 3, (48 & 16) != 0, (48 & 32) != 0 ? com.tencent.mm.ui.tools.o3.MODE_CHINESE_AS_2 : null, new bh(this));
        editText.clearFocus();
        setTextBold(textView);
    }

    public final dh getModifyBottomPage() {
        return (dh) ((oh5.n) this.f111984q).getValue();
    }

    public final void c(com.tencent.mm.ui.widget.dialog.v1 v1Var) {
        oj1 oj1Var;
        zd2.f2 f2Var = (zd2.f2) qb2.nc.f334681a.i(zd2.f2.class);
        String string = (f2Var == null || (oj1Var = f2Var.f443767g) == null) ? null : oj1Var.getString(0);
        if (string == null) {
            string = "";
        }
        this.f111986s = string;
        this.f111982o.setHint(string);
        md2.k4.f304092a.Q2(this);
        if (v1Var != null) {
            v1Var.h(getModifyBottomPage());
        }
    }

    public final void d(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveFansModifyNameWidget", "updateConfirmBtn canConfirm:" + z16, null);
        this.f111983p.setEnabled(z16);
    }

    public final di5.a getBackClickListener() {
        return this.f111978h;
    }

    public final String getFansClubName() {
        return this.f111985r;
    }

    public final String getLastFansClubName() {
        return this.f111986s;
    }

    public final View getRoot() {
        return this.f111979i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveFansModifyNameWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        EditText editText = this.f111982o;
        if (numValueOf != null && numValueOf.intValue() == R.id.ds7) {
            com.tencent.mm.ui.widget.dialog.v1 v1Var = getModifyBottomPage().f198375d;
            if (v1Var != null) {
                v1Var.o();
            }
            editText.clearFocus();
            editText.setText("");
        } else if (numValueOf != null && numValueOf.intValue() == R.id.ds9) {
            editText.clearFocus();
            editText.setText("");
            editText.clearFocus();
            Context context = editText.getContext();
            InputMethodManager inputMethodManager = (InputMethodManager) (context != null ? context.getSystemService("input_method") : null);
            if (inputMethodManager != null) {
                inputMethodManager.hideSoftInputFromWindow(editText.getWindowToken(), 0);
            }
            postDelayed(new fh(this), 300L);
            di5.a aVar = this.f111978h;
            if (aVar != null) {
                aVar.invoke();
            }
        } else if (numValueOf != null && numValueOf.intValue() == R.id.jpp) {
            d(false);
            String str = this.f111985r;
            oj1 oj1Var = new oj1();
            oj1Var.set(0, str);
            new i62.e(2, oj1Var, (al2) null).j().K(new eh(this));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansModifyNameWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    public final void setBackClickListener(di5.a aVar) {
        this.f111978h = aVar;
    }

    public final void setFansClubName(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.f111985r = str;
    }

    public final void setLastFansClubName(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.f111986s = str;
    }

    public final void setRoot(View view) {
        kotlin.jvm.internal.o.g(view, "<set-?>");
        this.f111979i = view;
    }
}
