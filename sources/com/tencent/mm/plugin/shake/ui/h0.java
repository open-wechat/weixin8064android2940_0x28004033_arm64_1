package com.tencent.mm.plugin.shake.ui;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.tools.m5;

/* loaded from: classes9.dex */
public class h0 implements AdapterView.OnItemLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m5 f152523d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ShakeMsgListUI f152524e;

    public h0(ShakeMsgListUI shakeMsgListUI, m5 m5Var) {
        this.f152524e = shakeMsgListUI;
        this.f152523d = m5Var;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) {
        ShakeMsgListUI shakeMsgListUI = this.f152524e;
        if (i16 < shakeMsgListUI.f152352g.getHeaderViewsCount()) {
            m2.s("MicroMsg.ShakeMsgListUI", "on header view long click, ignore", null);
            return true;
        }
        this.f152523d.b(view, i16, j16, shakeMsgListUI.getContext(), shakeMsgListUI.f152359q);
        return true;
    }
}
