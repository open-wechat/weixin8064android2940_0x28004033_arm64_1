package kz3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.i2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;

/* loaded from: classes4.dex */
public final class l0 extends com.tencent.mm.plugin.sns.ui.listener.h1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f294732d;

    public l0(n0 n0Var) {
        this.f294732d = n0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x01cb  */
    @Override // com.tencent.mm.plugin.sns.ui.listener.h1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(android.view.ContextMenu r17, android.view.View r18, android.view.ContextMenu.ContextMenuInfo r19) {
        /*
            Method dump skipped, instructions count: 498
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kz3.l0.a(android.view.ContextMenu, android.view.View, android.view.ContextMenu$ContextMenuInfo):void");
    }

    @Override // com.tencent.mm.plugin.sns.ui.listener.h1
    public boolean b(View view) {
        SnsMethodCalculate.markStartTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveLinkClick$urlMenuListener$2$1");
        kotlin.jvm.internal.o.g(view, "view");
        Object tag = view.getTag();
        if (!(tag instanceof i2)) {
            SnsMethodCalculate.markEndTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveLinkClick$urlMenuListener$2$1");
            return false;
        }
        i2 i2Var = (i2) tag;
        TimeLineObject timeLineObject = i2Var.f158742a;
        int i16 = timeLineObject.ContentObj.f408747e;
        if (i16 == 10 || i16 == 17 || i16 == 22 || i16 == 23) {
            SnsMethodCalculate.markEndTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveLinkClick$urlMenuListener$2$1");
            return false;
        }
        this.f294732d.e().c(view, i2Var.f158743b, timeLineObject);
        SnsMethodCalculate.markEndTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveLinkClick$urlMenuListener$2$1");
        return true;
    }
}
