package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public class j4 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public int f170322d = -1;

    /* renamed from: e, reason: collision with root package name */
    public List f170323e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public me4.l0 f170324f = null;

    /* renamed from: g, reason: collision with root package name */
    public final rf4.o0 f170325g = new i4(this);

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ m4 f170326h;

    public j4(m4 m4Var) {
        this.f170326h = m4Var;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f170323e.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return this.f170323e.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        l4 l4Var;
        View viewInflate;
        me4.j jVar;
        int i17;
        LinkedList linkedList;
        if (view == null) {
            viewInflate = this.f170326h.f170456d.inflate(R.layout.d66, viewGroup, false);
            l4Var = new l4();
            l4Var.f170369a = viewInflate.findViewById(R.id.pbu);
            l4Var.f170371c = (TextView) viewInflate.findViewById(R.id.pbt);
            l4Var.f170372d = (TextView) viewInflate.findViewById(R.id.pbs);
            l4Var.f170373e = (TextView) viewInflate.findViewById(R.id.pbr);
            l4Var.f170374f = (CheckBox) viewInflate.findViewById(R.id.pbq);
            l4Var.f170370b = (ImageView) viewInflate.findViewById(R.id.pbp);
            viewInflate.setTag(l4Var);
        } else {
            l4Var = (l4) view.getTag();
            viewInflate = view;
        }
        me4.i1 i1Var = (me4.i1) getItem(i16);
        int i18 = this.f170322d;
        if (i16 != i18 || i18 <= 0) {
            View view2 = l4Var.f170369a;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletFavorDialog$CouponListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/wallet_core/ui/WalletFavorDialog$CouponListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            l4Var.f170370b.setVisibility(0);
        } else {
            View view3 = l4Var.f170369a;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletFavorDialog$CouponListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/wallet_core/ui/WalletFavorDialog$CouponListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            l4Var.f170370b.setVisibility(8);
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(i1Var.f304535i)) {
            l4Var.f170371c.setVisibility(8);
        } else {
            l4Var.f170371c.setText(i1Var.f304535i);
            l4Var.f170371c.setVisibility(0);
        }
        String str = i1Var.f304534h;
        me4.l0 l0Var = this.f170324f;
        if (l0Var == null || (linkedList = l0Var.f304572g) == null) {
            jVar = null;
        } else {
            for (int i19 = 0; i19 < linkedList.size(); i19++) {
                if (str.equals(((me4.j) linkedList.get(i19)).f304546d)) {
                    jVar = (me4.j) linkedList.get(i19);
                    break;
                }
            }
            jVar = null;
        }
        String str2 = i1Var.f304537n;
        String str3 = i1Var.f304538o;
        if (jVar != null) {
            str2 = jVar.f304547e;
            str3 = jVar.f304548f;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            i17 = 8;
            l4Var.f170372d.setVisibility(8);
        } else {
            l4Var.f170372d.setText(str2);
            l4Var.f170372d.setVisibility(0);
            i17 = 8;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
            l4Var.f170373e.setVisibility(i17);
        } else {
            l4Var.f170373e.setText(str3);
            l4Var.f170373e.setVisibility(0);
        }
        rf4.m0 m0Var = ((rf4.n0) this.f170325g.f345082c.get(i16)).f345076b;
        if (m0Var == rf4.m0.DISABLED) {
            l4Var.f170374f.setChecked(false);
            l4Var.f170374f.setEnabled(false);
        } else {
            l4Var.f170374f.setEnabled(true);
            if (m0Var == rf4.m0.CHECKED) {
                l4Var.f170374f.setChecked(true);
            } else {
                l4Var.f170374f.setChecked(false);
            }
        }
        return viewInflate;
    }
}
