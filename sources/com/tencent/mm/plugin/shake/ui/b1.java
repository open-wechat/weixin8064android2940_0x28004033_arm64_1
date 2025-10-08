package com.tencent.mm.plugin.shake.ui;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.ui.tools.m5;

/* loaded from: classes9.dex */
public class b1 implements AdapterView.OnItemLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m5 f152490d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ShakeTvHistoryListUI f152491e;

    public b1(ShakeTvHistoryListUI shakeTvHistoryListUI, m5 m5Var) {
        this.f152491e = shakeTvHistoryListUI;
        this.f152490d = m5Var;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) {
        ShakeTvHistoryListUI shakeTvHistoryListUI = this.f152491e;
        if (i16 < shakeTvHistoryListUI.f152468f.getHeaderViewsCount()) {
            return true;
        }
        this.f152490d.b(view, i16, j16, shakeTvHistoryListUI.getContext(), shakeTvHistoryListUI.f152470h);
        return true;
    }
}
