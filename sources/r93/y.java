package r93;

import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes9.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultiTaskInfo f343641d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e0 f343642e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(MultiTaskInfo multiTaskInfo, e0 e0Var) {
        super(0);
        this.f343641d = multiTaskInfo;
        this.f343642e = e0Var;
    }

    @Override // di5.a
    public Object invoke() {
        MultiTaskInfo multiTaskInfo = this.f343641d;
        if (multiTaskInfo != null) {
            String str = multiTaskInfo.field_id;
            int i16 = multiTaskInfo.field_type;
            e0 e0Var = this.f343642e;
            int iO3 = e0Var.O3(str, i16);
            if (iO3 >= 0) {
                e0Var.f343566g.set(iO3, new m93.a(multiTaskInfo));
                WxRecyclerAdapter wxRecyclerAdapter = e0Var.f343576t;
                int iX = iO3 + (wxRecyclerAdapter != null ? wxRecyclerAdapter.X() : 1);
                WxRecyclerAdapter wxRecyclerAdapter2 = e0Var.f343576t;
                if (wxRecyclerAdapter2 != null) {
                    wxRecyclerAdapter2.notifyItemChanged(iX);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
