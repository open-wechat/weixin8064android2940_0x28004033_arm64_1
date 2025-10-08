package com.tencent.mm.plugin.finder.activity.poi.ui;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.ui.widget.button.WeButton;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class o0 implements c75.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderPoiNormalLbsListUI f96179d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f96180e;

    public o0(FinderPoiNormalLbsListUI finderPoiNormalLbsListUI, ArrayList arrayList) {
        this.f96179d = finderPoiNormalLbsListUI;
        this.f96180e = arrayList;
    }

    @Override // c75.x
    public void y1(c2 adapter, View view, int i16, h3 h3Var) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        FinderPoiNormalLbsListUI finderPoiNormalLbsListUI = this.f96179d;
        if (i16 == 0) {
            int i17 = FinderPoiNormalLbsListUI.P;
            finderPoiNormalLbsListUI.getClass();
            return;
        }
        Object obj = null;
        if (i16 == finderPoiNormalLbsListUI.f96124s && finderPoiNormalLbsListUI.f96123r != null) {
            finderPoiNormalLbsListUI.f96124s = -1;
            finderPoiNormalLbsListUI.f96123r = null;
            WeButton weButton = finderPoiNormalLbsListUI.f96127v;
            if (weButton != null) {
                weButton.setEnabled(false);
            }
            adapter.notifyItemChanged(i16);
            return;
        }
        Object obj2 = this.f96180e.get(i16);
        kotlin.jvm.internal.o.f(obj2, "get(...)");
        l22.e eVar = (l22.e) obj2;
        switch (eVar.f295305e) {
            case 4:
            case 7:
                break;
            case 5:
                boolean z16 = finderPoiNormalLbsListUI.f96122q;
                f0 f0Var = finderPoiNormalLbsListUI.f96121J;
                Iterator it = (z16 ? f0Var.f96147b : f0Var.f96146a).iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object next = it.next();
                        if (((l22.e) next).f295305e == 5) {
                            obj = next;
                        }
                    }
                }
                l22.e eVar2 = (l22.e) obj;
                if (eVar2 != null) {
                    eVar2.f295310m = true;
                }
                WxRecyclerAdapter wxRecyclerAdapter = finderPoiNormalLbsListUI.f96122q ? f0Var.f96151f : f0Var.f96150e;
                if (wxRecyclerAdapter != null) {
                    wxRecyclerAdapter.notifyDataSetChanged();
                }
                FinderPoiNormalLbsListUI.f7(finderPoiNormalLbsListUI, finderPoiNormalLbsListUI.f96129x, finderPoiNormalLbsListUI.f96122q, true, false, h0.f96160e, 0, 40, null);
                break;
            case 6:
            case 8:
                Intent intent = new Intent();
                intent.putExtra("is_only_show_media_with_location", true);
                ((w00.e) bv4.n0.c(w00.e.class)).getClass();
                rj2.t tVar = rj2.t.f346601a;
                AppCompatActivity context = finderPoiNormalLbsListUI.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                tVar.b(context, intent, 3, 1, Boolean.TRUE, 10001, 41);
                break;
            default:
                finderPoiNormalLbsListUI.f96123r = eVar;
                finderPoiNormalLbsListUI.f96124s = i16;
                adapter.notifyDataSetChanged();
                WeButton weButton2 = finderPoiNormalLbsListUI.f96127v;
                if (weButton2 != null) {
                    weButton2.setEnabled(true);
                }
                if (1 == eVar.f295305e && eVar.f295304d.getInteger(5) == 1 && finderPoiNormalLbsListUI.X6()) {
                    com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
                    AppCompatActivity context2 = finderPoiNormalLbsListUI.getContext();
                    kotlin.jvm.internal.o.f(context2, "getContext(...)");
                    j0Var.Ih(context2, eVar, new m0(finderPoiNormalLbsListUI, eVar));
                    break;
                }
                break;
        }
    }
}
