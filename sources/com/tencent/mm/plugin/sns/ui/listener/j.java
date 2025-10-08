package com.tencent.mm.plugin.sns.ui.listener;

import android.app.Activity;
import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import r53.i3;
import rg0.j1;

/* loaded from: classes4.dex */
public class j implements View.OnCreateContextMenuListener {

    /* renamed from: d */
    public final /* synthetic */ SnsInfo f159821d;

    /* renamed from: e */
    public final /* synthetic */ m f159822e;

    public j(m mVar, SnsInfo snsInfo) {
        this.f159822e = mVar;
        this.f159821d = snsInfo;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        SnsMethodCalculate.markStartTimeMs("onCreateContextMenu", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$10$1");
        j1.i();
        o3 o3VarFa = ((u1) ((i3) j1.s(i3.class))).fa();
        SnsInfo snsInfo = this.f159821d;
        d3 d3VarF0 = o3VarFa.f0(snsInfo.getUserName());
        boolean z16 = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("MMSocialBlackListFlag", 1) == 1;
        m mVar = this.f159822e;
        if (d3VarF0 == null || snsInfo == null || !d3.d4(snsInfo.getUserName()) || !"3552365301".equals(d3VarF0.V0())) {
            Activity activityS = i.s(mVar.f159832d);
            contextMenu.add(0, 0, 0, z16 ? activityS.getString(R.string.bfm) : activityS.getString(R.string.bfn));
        } else {
            Activity activityS2 = i.s(mVar.f159832d);
            contextMenu.add(0, 0, 0, z16 ? activityS2.getString(R.string.bfm) : activityS2.getString(R.string.bfo));
        }
        contextMenu.add(1, 1, 0, i.s(mVar.f159832d).getString(R.string.jg4));
        SnsMethodCalculate.markEndTimeMs("onCreateContextMenu", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$10$1");
    }
}
