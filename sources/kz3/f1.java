package kz3;

import android.content.Context;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Iterator;
import jz3.y1;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public abstract class f1 extends y1 {

    /* renamed from: l1 */
    public final ArrayList f294706l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        ArrayList arrayList = new ArrayList();
        this.f294706l1 = arrayList;
        o oVar = new o(context);
        g.l(oVar, getAvatarImage(), false, true, false, 10, null);
        arrayList.add(oVar);
        x xVar = new x(context);
        xVar.k(getContentText().getContentTv(), false, true, false);
        arrayList.add(xVar);
        arrayList.add(new z(context));
        k0 k0Var = new k0(context);
        g.l(k0Var, getCommentImage(), false, false, false, 14, null);
        arrayList.add(k0Var);
        arrayList.add(new v(context));
        arrayList.add(new c0(context));
        l1 l1Var = new l1(context);
        g.l(l1Var, getWeComTagImage(), false, false, false, 14, null);
        arrayList.add(l1Var);
        arrayList.add(new j0(context));
        arrayList.add(new i(context));
        arrayList.add(new h0(context));
        arrayList.add(new d1(context));
    }

    public static final /* synthetic */ ArrayList J(f1 f1Var) {
        SnsMethodCalculate.markStartTimeMs("access$getClickInstanceList", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveTimelineItemClick");
        ArrayList arrayList = f1Var.f294706l1;
        SnsMethodCalculate.markEndTimeMs("access$getClickInstanceList", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveTimelineItemClick");
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object K(kz3.f1 r20, c75.s0 r21, pz3.a r22, int r23, boolean r24, kotlin.coroutines.Continuation r25) {
        /*
            Method dump skipped, instructions count: 501
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kz3.f1.K(kz3.f1, c75.s0, pz3.a, int, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public Object c(c75.s0 s0Var, pz3.a aVar, int i16, boolean z16, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveTimelineItemClick");
        Object objK = K(this, s0Var, aVar, i16, z16, continuation);
        SnsMethodCalculate.markEndTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveTimelineItemClick");
        return objK;
    }

    public final <T> T getClickInstance() {
        SnsMethodCalculate.markStartTimeMs("getClickInstance", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveTimelineItemClick");
        Iterator<T> it = J(this).iterator();
        if (it.hasNext()) {
            throw new UnsupportedOperationException("This function has a reified type parameter and thus can only be inlined at compilation time, not called directly.");
        }
        SnsMethodCalculate.markEndTimeMs("getClickInstance", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveTimelineItemClick");
        return null;
    }

    public final ArrayList<g> getClickInstanceList() {
        SnsMethodCalculate.markStartTimeMs("getClickInstanceList", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveTimelineItemClick");
        ArrayList<g> arrayList = this.f294706l1;
        SnsMethodCalculate.markEndTimeMs("getClickInstanceList", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveTimelineItemClick");
        return arrayList;
    }
}
