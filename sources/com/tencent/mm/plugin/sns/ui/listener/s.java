package com.tencent.mm.plugin.sns.ui.listener;

import android.view.View;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.i2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.qh;

/* loaded from: classes4.dex */
public class s extends h1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f159844d;

    public s(i iVar) {
        this.f159844d = iVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0054  */
    @Override // com.tencent.mm.plugin.sns.ui.listener.h1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(android.view.ContextMenu r7, android.view.View r8, android.view.ContextMenu.ContextMenuInfo r9) {
        /*
            r6 = this;
            java.lang.String r9 = "onMMCreateContextMenu"
            java.lang.String r0 = "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$17"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r9, r0)
            java.lang.Object r1 = r8.getTag()
            boolean r2 = r1 instanceof com.tencent.mm.plugin.sns.ui.qh
            if (r2 == 0) goto L15
            com.tencent.mm.plugin.sns.ui.qh r1 = (com.tencent.mm.plugin.sns.ui.qh) r1
            java.lang.String r1 = r1.f160373a
            goto L1f
        L15:
            boolean r2 = r1 instanceof com.tencent.mm.plugin.sns.ui.i2
            if (r2 == 0) goto L1e
            com.tencent.mm.plugin.sns.ui.i2 r1 = (com.tencent.mm.plugin.sns.ui.i2) r1
            java.lang.String r1 = r1.f158743b
            goto L1f
        L1e:
            r1 = 0
        L1f:
            if (r1 == 0) goto L63
            com.tencent.mm.plugin.sns.storage.a2 r2 = com.tencent.mm.plugin.sns.model.l4.ic()
            com.tencent.mm.plugin.sns.storage.SnsInfo r1 = r2.J1(r1)
            com.tencent.mm.protocal.protobuf.TimeLineObject r2 = r1.getTimeLine()
            java.lang.String r3 = "favorite"
            oq4.l.g(r3)
            wq4.r50 r2 = r2.ContentObj
            int r2 = r2.f408747e
            r3 = 1
            r4 = 2131773170(0x7f1046f2, float:1.917772E38)
            r5 = 0
            if (r2 == r3) goto L54
            r3 = 15
            if (r2 == r3) goto L46
            r3 = 54
            if (r2 == r3) goto L54
            goto L60
        L46:
            android.content.Context r8 = r8.getContext()
            java.lang.String r8 = r8.getString(r4)
            r2 = 10
            r7.add(r5, r2, r5, r8)
            goto L60
        L54:
            android.content.Context r8 = r8.getContext()
            java.lang.String r8 = r8.getString(r4)
            r2 = 2
            r7.add(r5, r2, r5, r8)
        L60:
            com.tencent.mm.plugin.sns.abtest.a.b(r7, r1)
        L63:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r9, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.listener.s.a(android.view.ContextMenu, android.view.View, android.view.ContextMenu$ContextMenuInfo):void");
    }

    @Override // com.tencent.mm.plugin.sns.ui.listener.h1
    public boolean b(View view) {
        SnsMethodCalculate.markStartTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$17");
        Object tag = view.getTag();
        String str = tag instanceof qh ? ((qh) tag).f160373a : tag instanceof i2 ? ((i2) tag).f158743b : null;
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$17");
            return false;
        }
        this.f159844d.f159803k.c(view, str, l4.ic().J1(str).getTimeLine());
        SnsMethodCalculate.markEndTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$17");
        return true;
    }
}
