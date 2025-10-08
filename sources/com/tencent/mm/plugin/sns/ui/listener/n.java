package com.tencent.mm.plugin.sns.ui.listener;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.a2;
import com.tencent.mm.plugin.sns.ui.fm;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class n extends h1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f159834d;

    public n(i iVar) {
        this.f159834d = iVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x011a  */
    @Override // com.tencent.mm.plugin.sns.ui.listener.h1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(android.view.ContextMenu r29, android.view.View r30, android.view.ContextMenu.ContextMenuInfo r31) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.listener.n.a(android.view.ContextMenu, android.view.View, android.view.ContextMenu$ContextMenuInfo):void");
    }

    @Override // com.tencent.mm.plugin.sns.ui.listener.h1
    public boolean b(View view) {
        SnsMethodCalculate.markStartTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$11");
        if (!(view.getTag() instanceof fm) && !(view.getTag(R.id.r0u) instanceof fm)) {
            SnsMethodCalculate.markEndTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$11");
            return false;
        }
        fm fmVar = view.getTag() instanceof fm ? (fm) view.getTag() : view.getTag(R.id.r0u) instanceof fm ? (fm) view.getTag(R.id.r0u) : null;
        if (fmVar == null) {
            m2.j("MicroMsg.TimelineOnCreateContextMenuListener", "onbindOnSelectedView: snsPostDescInfo = null!", null);
            SnsMethodCalculate.markEndTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$11");
            return false;
        }
        a2 a2VarIc = l4.ic();
        String str = fmVar.f158577b;
        SnsInfo snsInfoJ1 = a2VarIc.J1(str);
        String str2 = fmVar.f158576a;
        if (snsInfoJ1 == null) {
            snsInfoJ1 = l4.ic().g1(str2);
        }
        if (snsInfoJ1 == null) {
            m2.j("MicroMsg.TimelineOnCreateContextMenuListener", "onbindOnSelectedView: desc failed, snsId:%s, localId:%s", str2, str);
            SnsMethodCalculate.markEndTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$11");
            return false;
        }
        this.f159834d.f159803k.c(view, snsInfoJ1.getLocalid(), snsInfoJ1.getTimeLine());
        SnsMethodCalculate.markEndTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$11");
        return true;
    }
}
