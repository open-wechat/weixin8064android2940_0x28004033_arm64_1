package com.tencent.mm.plugin.finder.profile.filter;

import android.view.View;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import c75.s0;
import c75.x;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import sf2.f5;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class m implements x {

    /* renamed from: d */
    public final /* synthetic */ WxRecyclerAdapter f116454d;

    /* renamed from: e */
    public final /* synthetic */ FinderTopicFilterView f116455e;

    public m(WxRecyclerAdapter wxRecyclerAdapter, FinderTopicFilterView finderTopicFilterView) {
        this.f116454d = wxRecyclerAdapter;
        this.f116455e = finderTopicFilterView;
    }

    @Override // c75.x
    public void y1(c2 adapter, View view, int i16, h3 h3Var) {
        oh5.l lVar;
        di5.p pVar;
        ArrayList arrayList;
        s0 holder = (s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        m2.j("Finder.FinderTopicFilterView", "click item pos:" + (i16 - this.f116454d.X()), null);
        f5 f5Var = (f5) holder.f20435i;
        if (f5Var != null) {
            vr2 vr2Var = f5Var.f355352d;
            long j16 = vr2Var.getLong(1);
            if (f5Var.f355354f) {
                f5Var.f355354f = false;
                lVar = new oh5.l(vr2Var, Boolean.FALSE);
            } else {
                f5Var.f355354f = true;
                lVar = new oh5.l(vr2Var, Boolean.TRUE);
            }
            vr2 vr2Var2 = (vr2) lVar.f319907d;
            boolean zBooleanValue = ((Boolean) lVar.f319908e).booleanValue();
            m2.j("Finder.FinderTopicFilterView", "select item hash:" + f5Var.hashCode() + ", topic:" + vr2Var.getString(0) + ", selected:" + f5Var.f355354f, null);
            FinderTopicFilterView finderTopicFilterView = this.f116455e;
            h presenter = finderTopicFilterView.getPresenter();
            if (presenter != null && (arrayList = presenter.f116446e) != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    f5 f5Var2 = (f5) it.next();
                    if (f5Var2.f355352d.getLong(1) != j16) {
                        f5Var2.f355354f = false;
                    }
                }
            }
            WxRecyclerAdapter wxRecyclerAdapter = finderTopicFilterView.adapter;
            if (wxRecyclerAdapter != null) {
                wxRecyclerAdapter.notifyDataSetChanged();
            }
            WxRecyclerAdapter wxRecyclerAdapter2 = finderTopicFilterView.foldAdapter;
            if (wxRecyclerAdapter2 != null) {
                wxRecyclerAdapter2.notifyDataSetChanged();
            }
            h presenter2 = finderTopicFilterView.getPresenter();
            if (presenter2 == null || (pVar = presenter2.f116447f) == null) {
                return;
            }
            pVar.invoke(vr2Var2, Boolean.valueOf(zBooleanValue));
        }
    }
}
