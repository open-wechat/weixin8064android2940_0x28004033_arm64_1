package com.tencent.mm.plugin.card.ui;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class b3 extends BaseAdapter {

    /* renamed from: d */
    public final /* synthetic */ CardListSelectedUI f89580d;

    public b3(CardListSelectedUI cardListSelectedUI) {
        this.f89580d = cardListSelectedUI;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f89580d.f89505p.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (gm1.a) this.f89580d.f89505p.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        c3 c3Var;
        View viewInflate;
        int i17;
        CardListSelectedUI cardListSelectedUI = this.f89580d;
        gm1.a aVar = (gm1.a) cardListSelectedUI.f89505p.get(i16);
        if (view == null) {
            viewInflate = View.inflate(cardListSelectedUI, R.layout.r1, null);
            c3Var = new c3(cardListSelectedUI);
            c3Var.f89588a = (ImageView) viewInflate.findViewById(R.id.bbz);
            c3Var.f89589b = (TextView) viewInflate.findViewById(R.id.hft);
            c3Var.f89590c = (TextView) viewInflate.findViewById(R.id.obc);
            c3Var.f89591d = (TextView) viewInflate.findViewById(R.id.nqr);
            c3Var.f89592e = viewInflate.findViewById(R.id.ovy);
            c3Var.f89593f = (TextView) viewInflate.findViewById(R.id.hfx);
            c3Var.f89594g = (TextView) viewInflate.findViewById(R.id.hfl);
            viewInflate.setTag(c3Var);
        } else {
            c3Var = (c3) view.getTag();
            viewInflate = view;
        }
        if (um1.a0.B(aVar.f254361b)) {
            if (TextUtils.isEmpty(aVar.f254363d)) {
                c3Var.f89590c.setVisibility(8);
            } else {
                c3Var.f89590c.setVisibility(0);
                c3Var.f89590c.setText(aVar.f254363d);
            }
            if (TextUtils.isEmpty(aVar.f254364e)) {
                c3Var.f89591d.setVisibility(8);
            } else {
                c3Var.f89591d.setVisibility(0);
                c3Var.f89591d.setText(aVar.f254364e);
            }
            int i18 = aVar.f254370k;
            if (i18 == 0) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Float.valueOf(1.0f));
                Collections.reverse(arrayList);
                View view2 = viewInflate;
                i17 = 0;
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/CardListSelectedUI$CardInvoiceAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setAlpha", "(F)V");
                viewInflate.setAlpha(((Float) arrayList.get(0)).floatValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/card/ui/CardListSelectedUI$CardInvoiceAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setAlpha", "(F)V");
                c3Var.f89588a.setVisibility(0);
                c3Var.f89589b.setVisibility(8);
                Boolean bool = (Boolean) cardListSelectedUI.f89506q.get(Integer.valueOf(i16));
                if (bool == null || !bool.booleanValue()) {
                    c3Var.f89588a.setImageResource(R.drawable.kn);
                } else {
                    c3Var.f89588a.setImageResource(R.drawable.km);
                }
            } else {
                i17 = 0;
                if (i18 == 1) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(Float.valueOf(0.2f));
                    Collections.reverse(arrayList2);
                    View view3 = viewInflate;
                    ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/card/ui/CardListSelectedUI$CardInvoiceAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    viewInflate.setAlpha(((Float) arrayList2.get(0)).floatValue());
                    ie0.a.f(view3, "com/tencent/mm/plugin/card/ui/CardListSelectedUI$CardInvoiceAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    c3Var.f89588a.setVisibility(8);
                    if (x8.K0(aVar.f254373n)) {
                        c3Var.f89589b.setVisibility(8);
                    } else {
                        c3Var.f89589b.setVisibility(0);
                        c3Var.f89589b.setText(aVar.f254373n);
                    }
                } else {
                    c3Var.f89588a.setVisibility(8);
                    c3Var.f89589b.setVisibility(8);
                }
            }
            if (x8.K0(aVar.f254371l)) {
                c3Var.f89593f.setVisibility(8);
            } else {
                c3Var.f89593f.setVisibility(i17);
                c3Var.f89593f.setText(aVar.f254371l);
            }
            if (x8.K0(aVar.f254372m)) {
                c3Var.f89594g.setVisibility(8);
            } else {
                c3Var.f89594g.setVisibility(i17);
                c3Var.f89594g.setText(aVar.f254372m);
            }
            if (x8.K0(aVar.f254371l) && x8.K0(aVar.f254372m)) {
                View view4 = c3Var.f89592e;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/card/ui/CardListSelectedUI$CardInvoiceAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList3.get(i17)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/card/ui/CardListSelectedUI$CardInvoiceAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                View view5 = c3Var.f89592e;
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(Integer.valueOf(i17));
                Collections.reverse(arrayList4);
                ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/card/ui/CardListSelectedUI$CardInvoiceAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view5.setVisibility(((Integer) arrayList4.get(i17)).intValue());
                ie0.a.f(view5, "com/tencent/mm/plugin/card/ui/CardListSelectedUI$CardInvoiceAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardListSelectedUI", "not support type", null);
        }
        return viewInflate;
    }
}
