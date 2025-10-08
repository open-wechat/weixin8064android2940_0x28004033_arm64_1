package wd2;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import dz0.w6;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class u4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v4 f391120d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderJumpInfo f391121e;

    public u4(v4 v4Var, FinderJumpInfo finderJumpInfo) {
        this.f391120d = v4Var;
        this.f391121e = finderJumpInfo;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/viewmodel/component/FinderLiveSelfUIC$refreshLiveOrder$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("ORDER_FROM_SCENE", 1);
        ((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().Q("FinderOrderCenter");
        int iIntValue = ((Number) x52.c2.f420104a.a().p()).intValue();
        v4 v4Var = this.f391120d;
        if (iIntValue == 0) {
            ki2.h.f289923a.b(v4Var.getActivity(), intent);
        } else {
            ki2.h.f289923a.a(v4Var.getActivity(), this.f391121e, 1);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/viewmodel/component/FinderLiveSelfUIC$refreshLiveOrder$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
