package com.tencent.mm.plugin.sns.ui.listener;

import android.view.View;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.u1;

/* loaded from: classes4.dex */
public class d0 extends h1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f159763d;

    public d0(i iVar) {
        this.f159763d = iVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0118  */
    @Override // com.tencent.mm.plugin.sns.ui.listener.h1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(android.view.ContextMenu r32, android.view.View r33, android.view.ContextMenu.ContextMenuInfo r34) {
        /*
            Method dump skipped, instructions count: 389
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.listener.d0.a(android.view.ContextMenu, android.view.View, android.view.ContextMenu$ContextMenuInfo):void");
    }

    @Override // com.tencent.mm.plugin.sns.ui.listener.h1
    public boolean b(View view) {
        SnsMethodCalculate.markStartTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$26");
        if (!(view.getTag() instanceof u1)) {
            SnsMethodCalculate.markEndTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$26");
            return false;
        }
        SnsInfo snsInfoG1 = l4.ic().g1(((u1) view.getTag()).f160676b);
        this.f159763d.f159803k.c(view, snsInfoG1.getLocalid(), snsInfoG1.getTimeLine());
        SnsMethodCalculate.markEndTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$26");
        return true;
    }
}
