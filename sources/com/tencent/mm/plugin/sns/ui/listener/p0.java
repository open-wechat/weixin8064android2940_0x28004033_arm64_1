package com.tencent.mm.plugin.sns.ui.listener;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.i2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;

/* loaded from: classes4.dex */
public class p0 extends h1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f159839d;

    public p0(i iVar) {
        this.f159839d = iVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0198  */
    @Override // com.tencent.mm.plugin.sns.ui.listener.h1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(android.view.ContextMenu r13, android.view.View r14, android.view.ContextMenu.ContextMenuInfo r15) {
        /*
            Method dump skipped, instructions count: 448
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.listener.p0.a(android.view.ContextMenu, android.view.View, android.view.ContextMenu$ContextMenuInfo):void");
    }

    @Override // com.tencent.mm.plugin.sns.ui.listener.h1
    public boolean b(View view) {
        SnsMethodCalculate.markStartTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$38");
        Object tag = view.getTag();
        if (!(tag instanceof i2)) {
            SnsMethodCalculate.markEndTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$38");
            return false;
        }
        i2 i2Var = (i2) tag;
        TimeLineObject timeLineObject = i2Var.f158742a;
        int i16 = timeLineObject.ContentObj.f408747e;
        if (i16 == 10 || i16 == 17 || i16 == 22 || i16 == 23 || i16 == 49) {
            SnsMethodCalculate.markEndTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$38");
            return false;
        }
        this.f159839d.f159803k.c(view, i2Var.f158743b, timeLineObject);
        SnsMethodCalculate.markEndTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$38");
        return true;
    }
}
