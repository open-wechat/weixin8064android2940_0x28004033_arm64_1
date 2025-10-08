package k22;

import android.content.Context;
import android.view.View;
import bv4.n0;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import y42.l0;
import y42.t2;

/* loaded from: classes2.dex */
public final class e implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderJumpInfo f285816d;

    /* renamed from: e */
    public final /* synthetic */ View f285817e;

    /* renamed from: f */
    public final /* synthetic */ i f285818f;

    public e(FinderJumpInfo finderJumpInfo, View view, i iVar) {
        this.f285816d = finderJumpInfo;
        this.f285817e = view;
        this.f285818f = iVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/poi/convert/FinderGroupBuyConvert$bindGroupBuyItem$1$5$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderJumpInfo jumpInfo = this.f285816d;
        kotlin.jvm.internal.o.f(jumpInfo, "$jumpInfo");
        l0 l0Var = new l0(jumpInfo);
        t2 t2Var = t2.f429717a;
        View view2 = this.f285817e;
        Context context = view2.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        t2.g(t2Var, context, l0Var, 0, null, 12, null);
        kq1.a aVar = (kq1.a) ((lq1.v) n0.c(lq1.v.class));
        aVar.pe(view, "product_buy_button");
        aVar.xd(view, 8, 4, false);
        aVar.da(view, new d(view2, this.f285818f));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/poi/convert/FinderGroupBuyConvert$bindGroupBuyItem$1$5$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
