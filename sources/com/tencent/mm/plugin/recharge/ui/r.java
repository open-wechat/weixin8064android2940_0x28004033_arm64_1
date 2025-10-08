package com.tencent.mm.plugin.recharge.ui;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.utils.y1;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;
import java.util.List;
import rg0.j1;

/* loaded from: classes13.dex */
public class r extends BaseAdapter {

    /* renamed from: d */
    public ArrayList f146001d = null;

    /* renamed from: e */
    public p f146002e = null;

    /* renamed from: f */
    public final List f146003f = new ArrayList(x8.O1((String) j1.u().d().m(y2.USERINFO_PHONE_RECHARGE_RECOMMENDED_LIST_STRING_SYNC, ""), ","));

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList arrayList = this.f146001d;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return this.f146001d.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        q qVar;
        me4.b1 b1Var = (me4.b1) getItem(i16);
        if (view == null) {
            view = ad.b(viewGroup.getContext()).inflate(R.layout.ccs, viewGroup, false);
            qVar = new q(this, null);
            qVar.f145997b = (TextView) view.findViewById(R.id.cu2);
            qVar.f145996a = (TextView) view.findViewById(R.id.k3f);
            qVar.f145998c = (TextView) view.findViewById(R.id.l6f);
            qVar.f145999d = (ImageView) view.findViewById(R.id.lo4);
            view.setTag(qVar);
        } else {
            qVar = (q) view.getTag();
        }
        qVar.f145996a.setText(b1Var.f304487e);
        if (x8.K0(b1Var.f304488f)) {
            qVar.f145997b.setVisibility(8);
        } else {
            qVar.f145997b.setVisibility(0);
            qVar.f145997b.setText(b1Var.f304488f);
        }
        if (x8.K0(b1Var.f304493n)) {
            qVar.f145998c.setVisibility(8);
        } else {
            qVar.f145998c.setVisibility(0);
            qVar.f145998c.setText(b1Var.f304493n);
        }
        if (b1Var.f304489g == 1) {
            view.setEnabled(true);
            qVar.f145997b.setEnabled(true);
            qVar.f145996a.setEnabled(true);
        } else {
            view.setEnabled(false);
            qVar.f145997b.setEnabled(false);
            qVar.f145996a.setEnabled(false);
        }
        if (b1Var.f304499t != 1 || ((ArrayList) this.f146003f).contains(b1Var.f304500u)) {
            qVar.f145999d.setVisibility(8);
        } else {
            qVar.f145999d.setVisibility(0);
        }
        if (b1Var.f304491i == 1 && b1Var.f304494o.equals("1") && !b1Var.f304495p.equals("0")) {
            Context context = viewGroup.getContext();
            int iB = y1.b(b1Var.f304495p, false);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(is4.a.b(context, 2));
            gradientDrawable.setColor(iB);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(0);
            gradientDrawable2.setCornerRadius(is4.a.b(context, 2));
            gradientDrawable2.setStroke(2, is4.a.d(context, R.color.BW_0_Alpha_0_2));
            GradientDrawable gradientDrawable3 = new GradientDrawable();
            gradientDrawable3.setShape(0);
            gradientDrawable3.setCornerRadius(is4.a.b(context, 2));
            gradientDrawable3.setColor(is4.a.d(context, R.color.a2d));
            gradientDrawable3.setStroke(2, iB);
            StateListDrawable stateListDrawable = new StateListDrawable();
            stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, gradientDrawable);
            stateListDrawable.addState(new int[]{-16842910}, gradientDrawable2);
            stateListDrawable.addState(new int[0], gradientDrawable3);
            Context context2 = viewGroup.getContext();
            ColorStateList colorStateList = new ColorStateList(new int[][]{new int[]{android.R.attr.state_pressed}, new int[]{-16842910}, new int[0]}, new int[]{is4.a.d(context2, R.color.aaw), is4.a.d(context2, R.color.a2b), y1.b(b1Var.f304495p, false)});
            qVar.f145997b.setTextColor(colorStateList);
            qVar.f145996a.setTextColor(colorStateList);
            view.setBackground(stateListDrawable);
        }
        view.setOnClickListener(new o(this, b1Var, qVar));
        return view;
    }
}
