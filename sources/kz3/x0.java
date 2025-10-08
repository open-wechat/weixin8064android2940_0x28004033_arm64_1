package kz3;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.i2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class x0 extends com.tencent.mm.plugin.sns.ui.listener.h1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f294766d;

    public x0(z0 z0Var) {
        this.f294766d = z0Var;
    }

    @Override // com.tencent.mm.plugin.sns.ui.listener.h1
    public void a(ContextMenu menu, View v16, ContextMenu.ContextMenuInfo contextMenuInfo) {
        i2 i2Var;
        SnsMethodCalculate.markStartTimeMs("onMMCreateContextMenu", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveOtherClick$linkMenuListner$2$1");
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(v16, "v");
        z0 z0Var = this.f294766d;
        z0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("buildTag", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveLinkClick");
        nz3.p pVarC = z0Var.c();
        if (pVarC == null) {
            SnsMethodCalculate.markEndTimeMs("buildTag", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveLinkClick");
            i2Var = null;
        } else {
            i2 i2Var2 = new i2(pVarC.m1(), pVarC.c1());
            SnsMethodCalculate.markEndTimeMs("buildTag", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveLinkClick");
            i2Var = i2Var2;
        }
        v16.setTag(i2Var);
        SnsMethodCalculate.markStartTimeMs("getUrlMenuListener", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveLinkClick");
        com.tencent.mm.plugin.sns.ui.listener.h1 h1Var = (com.tencent.mm.plugin.sns.ui.listener.h1) ((oh5.n) z0Var.f294739f).getValue();
        SnsMethodCalculate.markEndTimeMs("getUrlMenuListener", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveLinkClick");
        h1Var.onCreateContextMenu(menu, v16, contextMenuInfo);
        SnsMethodCalculate.markEndTimeMs("onMMCreateContextMenu", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveOtherClick$linkMenuListner$2$1");
    }

    @Override // com.tencent.mm.plugin.sns.ui.listener.h1
    public boolean b(View view) {
        SnsMethodCalculate.markStartTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveOtherClick$linkMenuListner$2$1");
        kotlin.jvm.internal.o.g(view, "view");
        z0 z0Var = this.f294766d;
        nz3.p pVarC = z0Var.c();
        if (pVarC == null) {
            SnsMethodCalculate.markEndTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveOtherClick$linkMenuListner$2$1");
            return false;
        }
        z0Var.e().c(view, pVarC.c1(), pVarC.m1());
        view.setTag(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveOtherClick$linkMenuListner$2$1");
        return true;
    }
}
