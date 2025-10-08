package kz3;

import android.content.Context;
import android.text.TextUtils;
import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.r50;
import wq4.um2;

/* loaded from: classes4.dex */
public final class e0 extends com.tencent.mm.plugin.sns.ui.listener.h1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f294694d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f294695e;

    public e0(g0 g0Var, Context context) {
        this.f294694d = g0Var;
        this.f294695e = context;
    }

    @Override // com.tencent.mm.plugin.sns.ui.listener.h1
    public void a(ContextMenu menu, View v16, ContextMenu.ContextMenuInfo contextMenuInfo) {
        TimeLineObject timeLineObjectM1;
        r50 r50Var;
        um2 um2Var;
        SnsMethodCalculate.markStartTimeMs("onMMCreateContextMenu", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveFinderMediaClick$finderMediaMenuListener$2$1");
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(v16, "v");
        oq4.l.g("favorite");
        nz3.p pVarC = this.f294694d.c();
        if ((((pVarC == null || (timeLineObjectM1 = pVarC.m1()) == null || (r50Var = timeLineObjectM1.ContentObj) == null || (um2Var = r50Var.f408754o) == null) ? 0 : um2Var.getInteger(25)) & 4) > 0) {
            SnsMethodCalculate.markEndTimeMs("onMMCreateContextMenu", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveFinderMediaClick$finderMediaMenuListener$2$1");
        } else {
            menu.add(0, 25, 0, this.f294695e.getString(R.string.hjg));
            SnsMethodCalculate.markEndTimeMs("onMMCreateContextMenu", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveFinderMediaClick$finderMediaMenuListener$2$1");
        }
    }

    @Override // com.tencent.mm.plugin.sns.ui.listener.h1
    public boolean b(View view) {
        SnsMethodCalculate.markStartTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveFinderMediaClick$finderMediaMenuListener$2$1");
        kotlin.jvm.internal.o.g(view, "view");
        g0 g0Var = this.f294694d;
        nz3.p pVarC = g0Var.c();
        if (pVarC == null) {
            SnsMethodCalculate.markEndTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveFinderMediaClick$finderMediaMenuListener$2$1");
            return false;
        }
        TimeLineObject timeLineObjectM1 = pVarC.m1();
        m2.j("MicroMsg.TimelineOnCreateContextMenuListener", "finderMediaMenuListener onbindOnSelectedView : %s", timeLineObjectM1.Id);
        if (TextUtils.isEmpty(timeLineObjectM1.Id)) {
            SnsMethodCalculate.markEndTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveFinderMediaClick$finderMediaMenuListener$2$1");
            return false;
        }
        g0Var.e().c(view, pVarC.c1(), timeLineObjectM1);
        SnsMethodCalculate.markEndTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveFinderMediaClick$finderMediaMenuListener$2$1");
        return true;
    }
}
