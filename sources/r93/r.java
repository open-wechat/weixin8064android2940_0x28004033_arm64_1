package r93;

import androidx.recyclerview.widget.v2;
import com.tencent.mm.plugin.multitask.i1;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes9.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f343615d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f343616e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f343617f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f343618g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f343619h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(e0 e0Var, List list, boolean z16, boolean z17, boolean z18) {
        super(0);
        this.f343615d = e0Var;
        this.f343616e = list;
        this.f343617f = z16;
        this.f343618g = z17;
        this.f343619h = z18;
    }

    @Override // di5.a
    public Object invoke() {
        WxRecyclerView wxRecyclerView;
        v2 recycledViewPool;
        this.f343615d.f343566g.clear();
        List<MultiTaskInfo> list = this.f343616e;
        if (list != null) {
            e0 e0Var = this.f343615d;
            for (MultiTaskInfo multiTaskInfo : list) {
                if (multiTaskInfo.field_type != -1) {
                    e0Var.f343566g.add(new m93.a(multiTaskInfo));
                } else {
                    m2.e("MicroMsg.MultiTask.MultiTaskMinusScreenUIC", "unknown type, info: " + multiTaskInfo.toJSON(), null);
                }
            }
        }
        boolean z16 = true;
        this.f343615d.f343565f = true;
        if (this.f343617f) {
            WxRecyclerView wxRecyclerView2 = this.f343615d.f343568i;
            if (wxRecyclerView2 != null) {
                wxRecyclerView2.removeAllViewsInLayout();
            }
            WxRecyclerView wxRecyclerView3 = this.f343615d.f343568i;
            if (wxRecyclerView3 != null && (recycledViewPool = wxRecyclerView3.getRecycledViewPool()) != null) {
                recycledViewPool.a();
            }
            WxRecyclerAdapter wxRecyclerAdapter = this.f343615d.f343576t;
            if (wxRecyclerAdapter != null) {
                wxRecyclerAdapter.f200364u.clear();
            }
            m2.j("MicroMsg.MultiTask.MultiTaskMinusScreenUIC", "clear Pool and RemoveAllViews", null);
            if (this.f343616e != null) {
                ((mx2.i) bv4.n0.c(mx2.i.class)).cc(this.f343616e);
            }
        }
        WxRecyclerAdapter wxRecyclerAdapter2 = this.f343615d.f343576t;
        if (wxRecyclerAdapter2 != null) {
            wxRecyclerAdapter2.notifyDataSetChanged();
        }
        if (this.f343618g) {
            this.f343615d.L3();
            if (this.f343615d.f343566g.size() == 1) {
                e0 e0Var2 = this.f343615d;
                e0Var2.R3(((m93.a) e0Var2.f343566g.get(0)).f303648d, true, false);
            } else {
                this.f343615d.R3(null, true, false);
            }
        }
        if (this.f343619h && (wxRecyclerView = this.f343615d.f343568i) != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(wxRecyclerView, arrayList.toArray(), "com/tencent/mm/plugin/multitask/ui/uic/MultiTaskMinusScreenUIC$initDataUI$1", "invoke", "()V", "Undefined", "scrollToPosition", "(I)V");
            wxRecyclerView.Z0(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(wxRecyclerView, "com/tencent/mm/plugin/multitask/ui/uic/MultiTaskMinusScreenUIC$initDataUI$1", "invoke", "()V", "Undefined", "scrollToPosition", "(I)V");
        }
        List list2 = this.f343616e;
        if (list2 != null && !list2.isEmpty()) {
            z16 = false;
        }
        if (z16 && ((i1) bv4.n0.c(i1.class)).ga()) {
            bv4.m mVarC = bv4.n0.c(i1.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            com.tencent.mm.plugin.multitask.j0.ce((com.tencent.mm.plugin.multitask.j0) mVarC, 6, null, 0, 6, null);
        }
        return oh5.f0.f319900a;
    }
}
