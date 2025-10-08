package com.tencent.mm.plugin.aa.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.oj;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class w extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final List f68637d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final Context f68638e;

    /* renamed from: f, reason: collision with root package name */
    public int f68639f;

    public w(Context context, int i16) {
        this.f68638e = context;
        this.f68639f = i16;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return ((ArrayList) this.f68637d).size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return ((ArrayList) this.f68637d).get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        Context context = this.f68638e;
        if (view == null) {
            view = ad.b(context).inflate(R.layout.f43966a7, viewGroup, false);
            view.setTag(new v(this, view));
        }
        v vVar = (v) view.getTag();
        wq4.p pVar = (wq4.p) getItem(i16);
        if (x8.K0(pVar.f406929n)) {
            vVar.f68620a.setImageResource(R.raw.aa_record_default_icon);
        } else {
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ma(vVar.f68620a, pVar.f406929n, 0.1f);
        }
        TextView textView = vVar.f68622c;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        String str = pVar.f406923e;
        float textSize = vVar.f68622c.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str, textSize));
        p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
        String str2 = pVar.f406929n;
        ((o53.a) u0Var).getClass();
        String strC = nt0.x1.c(str2);
        if (x8.K0(strC) || strC.endsWith("@chatroom")) {
            strC = context.getString(R.string.f45695v);
        }
        x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
        TextView textView2 = vVar.f68621b;
        float textSize2 = textView2.getTextSize();
        ((w90.e) xVar2).getClass();
        textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, strC, textSize2));
        int i17 = this.f68639f;
        TextView textView3 = vVar.f68623d;
        if (i17 == 2) {
            textView3.setText(pVar.f406930o);
        } else {
            textView3.setText(pVar.f406925g);
        }
        String str3 = String.format("%s%s", context.getString(R.string.f45743b7), new BigDecimal(iz0.o.r(pVar.f406924f)).setScale(2, 4).toString());
        TextView textView4 = vVar.f68624e;
        textView4.setText(str3);
        oj.o0(textView4.getPaint(), 0.8f);
        TextView textView5 = vVar.f68625f;
        textView5.setVisibility(0);
        if (this.f68639f == 2) {
            int i18 = pVar.f406926h;
            if (i18 == 1) {
                textView5.setText(R.string.f45711ab);
                textView5.setTextColor(context.getResources().getColor(R.color.f35400au));
            } else if (i18 != 2) {
                textView5.setVisibility(4);
            } else {
                textView5.setText(R.string.a_);
                textView5.setTextColor(context.getResources().getColor(R.color.f35400au));
            }
        } else {
            int i19 = pVar.f406926h;
            if (i19 == 1) {
                textView5.setText(R.string.f45710aa);
                textView5.setTextColor(context.getResources().getColor(R.color.f35400au));
            } else if (i19 == 2) {
                textView5.setText(R.string.f45709a9);
                textView5.setTextColor(context.getResources().getColor(R.color.f35342m));
            } else if (i19 == 3) {
                textView5.setText(R.string.f45707a7);
                textView5.setTextColor(context.getResources().getColor(R.color.Red_100));
            } else if (i19 != 4) {
                textView5.setVisibility(4);
            } else {
                textView5.setText(R.string.f45708a8);
                textView5.setTextColor(context.getResources().getColor(R.color.Red_100));
            }
        }
        return view;
    }
}
