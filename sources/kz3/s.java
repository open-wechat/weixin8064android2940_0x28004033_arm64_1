package kz3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class s extends com.tencent.mm.plugin.sns.ui.listener.h1 {

    /* renamed from: d */
    public final /* synthetic */ Context f294753d;

    /* renamed from: e */
    public final /* synthetic */ v f294754e;

    public s(Context context, v vVar) {
        this.f294753d = context;
        this.f294754e = vVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0056  */
    @Override // com.tencent.mm.plugin.sns.ui.listener.h1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(android.view.ContextMenu r10, android.view.View r11, android.view.ContextMenu.ContextMenuInfo r12) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kz3.s.a(android.view.ContextMenu, android.view.View, android.view.ContextMenu$ContextMenuInfo):void");
    }

    @Override // com.tencent.mm.plugin.sns.ui.listener.h1
    public boolean b(View view) {
        SnsMethodCalculate.markStartTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveCommentClick$commentMenuListener$1");
        kotlin.jvm.internal.o.g(view, "view");
        v vVar = this.f294754e;
        nz3.p pVarC = vVar.c();
        if (pVarC == null) {
            SnsMethodCalculate.markEndTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveCommentClick$commentMenuListener$1");
            return false;
        }
        vVar.e().c(view, pVarC.c1(), pVarC.m1());
        SnsMethodCalculate.markEndTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveCommentClick$commentMenuListener$1");
        return true;
    }
}
