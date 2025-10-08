package r93;

import com.tencent.mm.plugin.multitask.i1;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultiTaskInfo f343639d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e0 f343640e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(MultiTaskInfo multiTaskInfo, e0 e0Var) {
        super(0);
        this.f343639d = multiTaskInfo;
        this.f343640e = e0Var;
    }

    @Override // di5.a
    public Object invoke() {
        MultiTaskInfo multiTaskInfo = this.f343639d;
        if (multiTaskInfo != null) {
            e0 e0Var = this.f343640e;
            e0Var.f343566g.add(0, new m93.a(multiTaskInfo));
            WxRecyclerAdapter wxRecyclerAdapter = e0Var.f343576t;
            if (wxRecyclerAdapter != null) {
                wxRecyclerAdapter.notifyItemInserted(wxRecyclerAdapter.X());
            }
            ArrayList arrayList = e0Var.f343566g;
            if (arrayList.size() == 1) {
                e0Var.R3(((m93.a) arrayList.get(0)).f303648d, false, false);
            } else {
                e0Var.R3(null, true, false);
            }
            WxRecyclerView wxRecyclerView = e0Var.f343568i;
            if (wxRecyclerView != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(wxRecyclerView, arrayList2.toArray(), "com/tencent/mm/plugin/multitask/ui/uic/MultiTaskMinusScreenUIC$onMultiTaskChange$1", "invoke", "()V", "Undefined", "scrollToPosition", "(I)V");
                wxRecyclerView.Z0(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(wxRecyclerView, "com/tencent/mm/plugin/multitask/ui/uic/MultiTaskMinusScreenUIC$onMultiTaskChange$1", "invoke", "()V", "Undefined", "scrollToPosition", "(I)V");
            }
            e0Var.L3();
            try {
                int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_multitask_max_item_num, 100);
                if (arrayList.size() > iSa) {
                    int size = arrayList.size();
                    for (int i16 = iSa; i16 < size; i16++) {
                        Object obj = arrayList.get(i16);
                        kotlin.jvm.internal.o.f(obj, "get(...)");
                        bv4.m mVarC = bv4.n0.c(i1.class);
                        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                        MultiTaskInfo multiTaskInfo2 = ((m93.a) obj).f303648d;
                        com.tencent.mm.plugin.multitask.j0.Bd((com.tencent.mm.plugin.multitask.j0) mVarC, multiTaskInfo2.field_id, multiTaskInfo2.field_type, false, 4, null);
                    }
                }
                m2.j("MicroMsg.MultiTask.MultiTaskMinusScreenUIC", "INSERT, maxNum: " + iSa + ", curSize: " + arrayList.size(), null);
            } catch (Exception e16) {
                m2.e("MicroMsg.MultiTask.MultiTaskMinusScreenUIC", "remove last multitask info error: %s", e16.getMessage());
            }
        }
        return oh5.f0.f319900a;
    }
}
