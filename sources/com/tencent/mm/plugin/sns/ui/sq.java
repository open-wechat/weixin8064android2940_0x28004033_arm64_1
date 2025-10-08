package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import android.widget.AbsListView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class sq implements AbsListView.RecyclerListener {
    public sq(uq uqVar) {
    }

    @Override // android.widget.AbsListView.RecyclerListener
    public void onMovedToScrapHeap(View view) {
        SnsMethodCalculate.markStartTimeMs("onMovedToScrapHeap", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$35$1");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "onMovedToScrapHeap convertView hash:%d", Integer.valueOf(view.hashCode()));
        SnsMethodCalculate.markEndTimeMs("onMovedToScrapHeap", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$35$1");
    }
}
