package com.tencent.mm.plugin.nearby.ui;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.tools.m5;

/* loaded from: classes7.dex */
public class i1 implements AdapterView.OnItemLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m5 f143320d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ NearbySayHiListUI f143321e;

    public i1(NearbySayHiListUI nearbySayHiListUI, m5 m5Var) {
        this.f143321e = nearbySayHiListUI;
        this.f143320d = m5Var;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) {
        if (i16 < this.f143321e.f143285g.getHeaderViewsCount()) {
            m2.s("MicroMsg.SayHiListUI", "on header view long click, ignore", null);
            return true;
        }
        m5 m5Var = this.f143320d;
        NearbySayHiListUI nearbySayHiListUI = this.f143321e;
        m5Var.b(view, i16, j16, nearbySayHiListUI, nearbySayHiListUI.f143295t);
        return true;
    }
}
