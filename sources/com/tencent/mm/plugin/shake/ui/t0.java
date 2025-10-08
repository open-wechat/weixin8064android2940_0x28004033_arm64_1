package com.tencent.mm.plugin.shake.ui;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.tools.m5;

/* loaded from: classes7.dex */
public class t0 implements AdapterView.OnItemLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m5 f152581d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ShakeSayHiListUI f152582e;

    public t0(ShakeSayHiListUI shakeSayHiListUI, m5 m5Var) {
        this.f152582e = shakeSayHiListUI;
        this.f152581d = m5Var;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) {
        if (i16 < this.f152582e.f152462g.getHeaderViewsCount()) {
            m2.s("MicroMsg.SayHiListUI", "on header view long click, ignore", null);
            return true;
        }
        m5 m5Var = this.f152581d;
        ShakeSayHiListUI shakeSayHiListUI = this.f152582e;
        m5Var.b(view, i16, j16, shakeSayHiListUI, shakeSayHiListUI.f152466n);
        return true;
    }
}
