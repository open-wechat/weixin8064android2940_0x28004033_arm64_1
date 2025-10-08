package com.tencent.mm.plugin.mall.ui;

import android.content.Context;
import android.graphics.PorterDuff;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.mall.MallFunction;
import com.tencent.mm.plugin.wallet_core.model.mall.MallNews;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes10.dex */
public class i extends BaseAdapter {

    /* renamed from: f, reason: collision with root package name */
    public h f139618f;

    /* renamed from: g, reason: collision with root package name */
    public final Context f139619g;

    /* renamed from: h, reason: collision with root package name */
    public final LayoutInflater f139620h;

    /* renamed from: i, reason: collision with root package name */
    public final int f139621i;

    /* renamed from: d, reason: collision with root package name */
    public final List f139616d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public SparseArray f139617e = null;

    /* renamed from: m, reason: collision with root package name */
    public boolean f139622m = true;

    /* renamed from: n, reason: collision with root package name */
    public int f139623n = 0;

    /* renamed from: o, reason: collision with root package name */
    public int f139624o = 0;

    /* renamed from: p, reason: collision with root package name */
    public boolean f139625p = false;

    /* renamed from: q, reason: collision with root package name */
    public boolean f139626q = false;

    public i(Context context, int i16) {
        this.f139619g = context;
        this.f139621i = i16;
        this.f139620h = LayoutInflater.from(context);
    }

    public static boolean d(MallFunction mallFunction) {
        MallNews mallNews = mallFunction.f169797o;
        return (mallNews == null || x8.K0(mallNews.f169806i) || !g(mallFunction) || sf4.g.b().c(mallFunction.f169789d) == null) ? false : true;
    }

    public static boolean g(MallFunction mallFunction) {
        MallNews mallNewsC = sf4.g.b().c(mallFunction.f169789d);
        if (mallNewsC != null && !x8.K0(mallNewsC.f169804g) && mallNewsC.f169804g.equals(mallFunction.f169797o.f169804g)) {
            return "0".equals(mallNewsC.f169801d);
        }
        String str = mallFunction.f169797o.f169804g;
        sf4.g.b().a(mallFunction.f169797o);
        return true;
    }

    public final void a(View view, g gVar, int i16, int i17) {
        if (view == null) {
            return;
        }
        e eVar = (e) view.getTag();
        MallFunction mallFunction = gVar.f139605a;
        int i18 = gVar.f139606b;
        eVar.f139584f = mallFunction.f169793h;
        g43.f.a(eVar.f139580b, mallFunction.f169792g, R.raw.mall_index_icon_default);
        eVar.f139582d.setText(mallFunction.f169790e);
        eVar.f139581c.setVisibility(8);
        MallNews mallNews = mallFunction.f169797o;
        if (mallNews == null || x8.K0(mallNews.f169806i) || !g(mallFunction)) {
            MallNews mallNews2 = mallFunction.f169797o;
            if (mallNews2 == null || mallNews2.f169811q != 1) {
                eVar.f139583e.setText("");
                eVar.f139583e.setVisibility(8);
            } else {
                eVar.f139583e.setText(mallNews2.f169806i);
                eVar.f139583e.setVisibility(0);
            }
            eVar.f139581c.setImageBitmap(null);
            eVar.f139581c.setVisibility(8);
            eVar.f139579a.setTag(R.id.nwn, mallFunction.f169790e);
        } else {
            if (sf4.g.b().c(mallFunction.f169789d) != null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FunctionListAdapter", "show the news : " + sf4.g.b().c(mallFunction.f169789d).f169806i, null);
                eVar.f139583e.setText(mallFunction.f169797o.f169806i);
                eVar.f139583e.setVisibility(0);
            } else {
                eVar.f139583e.setVisibility(8);
            }
            g43.f.a(eVar.f139581c, eVar.f139584f, 0);
            eVar.f139581c.setVisibility(0);
            eVar.f139579a.setTag(R.id.nwn, mallFunction.f169790e + this.f139619g.getString(R.string.f45777c6));
        }
        view.setOnClickListener(new d(this, i18, mallFunction));
        View view2 = eVar.f139579a;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/mall/ui/FunctionListAdapter", "fillFunctionItem", "(Landroid/view/View;Lcom/tencent/mm/plugin/mall/ui/FunctionListAdapter$MallFunctionWrapper;II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/mall/ui/FunctionListAdapter", "fillFunctionItem", "(Landroid/view/View;Lcom/tencent/mm/plugin/mall/ui/FunctionListAdapter$MallFunctionWrapper;II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setEnabled(true);
        view.setClickable(true);
        view.setFocusable(true);
        eVar.f139588j.setVisibility(4);
        if (i16 == 0 || i16 == 1) {
            eVar.f139586h.setVisibility(0);
        } else if (i16 == 2) {
            eVar.f139586h.setVisibility(4);
        }
        if (i17 == 0) {
            eVar.f139585g.setVisibility(0);
            eVar.f139587i.setVisibility(4);
        } else if (i17 == 1) {
            eVar.f139585g.setVisibility(4);
            eVar.f139587i.setVisibility(0);
        } else {
            eVar.f139585g.setVisibility(0);
            eVar.f139587i.setVisibility(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(int r30, com.tencent.mm.plugin.mall.ui.f r31, int r32) {
        /*
            Method dump skipped, instructions count: 1164
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mall.ui.i.c(int, com.tencent.mm.plugin.mall.ui.f, int):void");
    }

    public final boolean f(int i16) {
        if (this.f139623n <= 9) {
            return false;
        }
        int size = 0;
        for (int i17 = 0; i17 <= i16; i17++) {
            size += ((ArrayList) ((ArrayList) this.f139616d).get(i17)).size();
        }
        int i18 = this.f139624o;
        int i19 = i18 <= 3 ? i18 : 3;
        if (size < 9) {
            return false;
        }
        boolean z16 = this.f139622m;
        return (z16 && i16 == i19) || (i16 == i18 && !z16);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return ((ArrayList) this.f139616d).size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        int i17;
        f fVar;
        View viewInflate;
        int i18;
        boolean zF = f(i16);
        if (this.f139623n > 9) {
            i17 = this.f139624o;
            if (i17 > 3) {
                i17 = 3;
            }
        } else {
            i17 = -1;
        }
        int i19 = zF ? 1 : (zF || (i18 = i16 + 1) >= ((ArrayList) this.f139616d).size()) ? false : f(i18) ? 2 : 0;
        if (view == null) {
            fVar = new f(this);
            viewInflate = this.f139620h.inflate(R.layout.bvs, viewGroup, false);
            fVar.f139593a = (LinearLayout) viewInflate.findViewById(R.id.j9j);
            fVar.f139594b = (TextView) viewInflate.findViewById(R.id.j9i);
            fVar.f139595c = viewInflate.findViewById(R.id.d0v);
            fVar.f139596d = viewInflate.findViewById(R.id.i2a);
            fVar.f139597e = viewInflate.findViewById(R.id.jay);
            fVar.f139599g = (TextView) viewInflate.findViewById(R.id.jaz);
            fVar.f139598f = (ImageView) viewInflate.findViewById(R.id.jax);
            fVar.f139600h = viewInflate.findViewById(R.id.f42350jr3);
            fVar.f139601i = viewInflate.findViewById(R.id.auc);
            fVar.f139597e.setOnClickListener(new c(this));
            viewInflate.setTag(fVar);
        } else {
            fVar = (f) view.getTag();
            viewInflate = view;
        }
        if (zF) {
            fVar.f139594b.setVisibility(8);
            View view2 = fVar.f139595c;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/mall/ui/FunctionListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/mall/ui/FunctionListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = fVar.f139596d;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/mall/ui/FunctionListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/mall/ui/FunctionListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = fVar.f139597e;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/mall/ui/FunctionListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/mall/ui/FunctionListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            fVar.f139598f.setImageResource(R.raw.icons_outlined_arrow);
            ImageView imageView = fVar.f139598f;
            Context context = this.f139619g;
            imageView.setColorFilter(context.getResources().getColor(R.color.f36137vo), PorterDuff.Mode.SRC_ATOP);
            fVar.f139598f.setPivotX(r2.getWidth() / 2);
            fVar.f139598f.setPivotY(r2.getHeight() / 2);
            fVar.f139598f.setRotation(90.0f);
            fVar.f139599g.setText(context.getString(R.string.f48296gr4));
            if (!this.f139625p || this.f139626q) {
                View view5 = fVar.f139600h;
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/mall/ui/FunctionListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view5, "com/tencent/mm/plugin/mall/ui/FunctionListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                View view6 = fVar.f139600h;
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(0);
                Collections.reverse(arrayList5);
                ie0.a.d(view6, arrayList5.toArray(), "com/tencent/mm/plugin/mall/ui/FunctionListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view6.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view6, "com/tencent/mm/plugin/mall/ui/FunctionListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (this.f139622m) {
                fVar.f139593a.setVisibility(8);
                fVar.f139599g.setText(context.getString(R.string.f48296gr4));
            } else {
                fVar.f139593a.setVisibility(0);
                c(i16, fVar, i19);
                fVar.f139598f.setImageResource(R.raw.icons_outlined_arrow);
                fVar.f139598f.setColorFilter(context.getResources().getColor(R.color.f36137vo), PorterDuff.Mode.SRC_ATOP);
                fVar.f139598f.setPivotX(r2.getWidth() / 2);
                fVar.f139598f.setPivotY(r2.getHeight() / 2);
                fVar.f139598f.setRotation(270.0f);
                fVar.f139599g.setText(context.getString(R.string.f48294gr2));
            }
        } else if (i17 <= 0 || !this.f139622m || i16 < i17 || i16 > this.f139624o) {
            fVar.f139593a.setVisibility(0);
            c(i16, fVar, i19);
            View view7 = fVar.f139597e;
            ArrayList arrayList6 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList6.add(8);
            Collections.reverse(arrayList6);
            ie0.a.d(view7, arrayList6.toArray(), "com/tencent/mm/plugin/mall/ui/FunctionListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view7.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view7, "com/tencent/mm/plugin/mall/ui/FunctionListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view8 = fVar.f139600h;
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(8);
            Collections.reverse(arrayList7);
            ie0.a.d(view8, arrayList7.toArray(), "com/tencent/mm/plugin/mall/ui/FunctionListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view8.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(view8, "com/tencent/mm/plugin/mall/ui/FunctionListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            fVar.f139593a.setVisibility(8);
            View view9 = fVar.f139597e;
            ArrayList arrayList8 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList8.add(8);
            Collections.reverse(arrayList8);
            ie0.a.d(view9, arrayList8.toArray(), "com/tencent/mm/plugin/mall/ui/FunctionListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view9.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(view9, "com/tencent/mm/plugin/mall/ui/FunctionListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view10 = fVar.f139600h;
            ArrayList arrayList9 = new ArrayList();
            arrayList9.add(8);
            Collections.reverse(arrayList9);
            ie0.a.d(view10, arrayList9.toArray(), "com/tencent/mm/plugin/mall/ui/FunctionListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view10.setVisibility(((Integer) arrayList9.get(0)).intValue());
            ie0.a.f(view10, "com/tencent/mm/plugin/mall/ui/FunctionListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            fVar.f139594b.setVisibility(8);
            View view11 = fVar.f139595c;
            ArrayList arrayList10 = new ArrayList();
            arrayList10.add(8);
            Collections.reverse(arrayList10);
            ie0.a.d(view11, arrayList10.toArray(), "com/tencent/mm/plugin/mall/ui/FunctionListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view11.setVisibility(((Integer) arrayList10.get(0)).intValue());
            ie0.a.f(view11, "com/tencent/mm/plugin/mall/ui/FunctionListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view12 = fVar.f139596d;
            ArrayList arrayList11 = new ArrayList();
            arrayList11.add(8);
            Collections.reverse(arrayList11);
            ie0.a.d(view12, arrayList11.toArray(), "com/tencent/mm/plugin/mall/ui/FunctionListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view12.setVisibility(((Integer) arrayList11.get(0)).intValue());
            ie0.a.f(view12, "com/tencent/mm/plugin/mall/ui/FunctionListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (i16 == getCount() - 1) {
            fVar.f139601i.setBackgroundColor(m2.a());
            View view13 = fVar.f139601i;
            ArrayList arrayList12 = new ArrayList();
            arrayList12.add(0);
            Collections.reverse(arrayList12);
            ie0.a.d(view13, arrayList12.toArray(), "com/tencent/mm/plugin/mall/ui/FunctionListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view13.setVisibility(((Integer) arrayList12.get(0)).intValue());
            ie0.a.f(view13, "com/tencent/mm/plugin/mall/ui/FunctionListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view14 = fVar.f139601i;
            ArrayList arrayList13 = new ArrayList();
            arrayList13.add(8);
            Collections.reverse(arrayList13);
            ie0.a.d(view14, arrayList13.toArray(), "com/tencent/mm/plugin/mall/ui/FunctionListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view14.setVisibility(((Integer) arrayList13.get(0)).intValue());
            ie0.a.f(view14, "com/tencent/mm/plugin/mall/ui/FunctionListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return viewInflate;
    }
}
