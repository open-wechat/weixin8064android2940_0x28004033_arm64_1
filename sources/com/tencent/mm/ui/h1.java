package com.tencent.mm.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class h1 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final LayoutInflater f195616d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f195617e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f195618f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final e1 f195619g = new b1(this);

    /* renamed from: h, reason: collision with root package name */
    public final wu0.g f195620h;

    public h1(LayoutInflater layoutInflater) {
        this.f195616d = layoutInflater;
        wu0.f fVar = new wu0.f();
        fVar.f417299t = true;
        fVar.f417297r = wt0.a.h();
        this.f195620h = fVar.a();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f195617e.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (c1) this.f195617e.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        g1 g1Var;
        View viewInflate;
        c1 c1Var = (c1) this.f195617e.get(i16);
        if (view == null) {
            viewInflate = this.f195616d.inflate(R.layout.f44239id, viewGroup, false);
            g1Var = new g1(null);
            g1Var.f195518a = (ImageView) viewInflate.findViewById(R.id.a9o);
            g1Var.f195519b = (TextView) viewInflate.findViewById(R.id.obg);
            g1Var.f195520c = (MMSwitchBtn) viewInflate.findViewById(R.id.a2v);
            g1Var.f195521d = viewInflate.findViewById(R.id.a2x);
            viewInflate.setTag(g1Var);
        } else {
            g1Var = (g1) view.getTag();
            viewInflate = view;
        }
        vu0.a.b().h(c1Var.f186447b, g1Var.f195518a, this.f195620h);
        g1Var.f195519b.setText(c1Var.f186448c);
        g1Var.f195520c.setCheck(c1Var.f186449d);
        if (g1Var.f195520c.getTag() == null) {
            f1 f1Var = new f1(null);
            f1Var.f195450a = c1Var;
            f1Var.f195451b = this.f195619g;
            g1Var.f195520c.setSwitchListener(f1Var.f195452c);
            g1Var.f195520c.setTag(f1Var);
        } else {
            ((f1) g1Var.f195520c.getTag()).f195450a = c1Var;
        }
        if (i16 == r2.size() - 1) {
            View view2 = g1Var.f195521d;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/ui/AppBrandNotifySettingsUI$DefaultAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/ui/AppBrandNotifySettingsUI$DefaultAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view3 = g1Var.f195521d;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/ui/AppBrandNotifySettingsUI$DefaultAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/ui/AppBrandNotifySettingsUI$DefaultAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return viewInflate;
    }
}
