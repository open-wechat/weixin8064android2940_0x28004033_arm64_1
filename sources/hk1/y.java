package hk1;

import android.view.View;
import com.tencent.mm.plugin.brandservice.ui.personalcenter.recentread.BizPCRecentReadUI;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class y implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizPCRecentReadUI f262401d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f262402e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b0 f262403f;

    public y(BizPCRecentReadUI bizPCRecentReadUI, o oVar, b0 b0Var) {
        this.f262401d = bizPCRecentReadUI;
        this.f262402e = oVar;
        this.f262403f = b0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/brandservice/ui/personalcenter/recentread/BizPCRecentReadStateUIC$initHasClosedTv$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o oVar = this.f262402e;
        this.f262401d.K6(oVar.f262378e.f280507e, false, new x(oVar, this.f262403f));
        ie0.a.h(this, "com/tencent/mm/plugin/brandservice/ui/personalcenter/recentread/BizPCRecentReadStateUIC$initHasClosedTv$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
