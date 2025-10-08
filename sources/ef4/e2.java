package ef4;

import android.view.View;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinIncomeDetailView;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import java.util.Collections;
import pp2.f5;

/* loaded from: classes.dex */
public final class e2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderJumpInfo f220959d;

    /* renamed from: e */
    public final /* synthetic */ View f220960e;

    /* renamed from: f */
    public final /* synthetic */ boolean f220961f;

    /* renamed from: g */
    public final /* synthetic */ WeCoinIncomeDetailView f220962g;

    public e2(FinderJumpInfo finderJumpInfo, View view, boolean z16, WeCoinIncomeDetailView weCoinIncomeDetailView) {
        this.f220959d = finderJumpInfo;
        this.f220960e = view;
        this.f220961f = z16;
        this.f220962g = weCoinIncomeDetailView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView$refreshAnnouncement$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("click announcement, ");
        FinderJumpInfo info = this.f220959d;
        sb6.append(info.getJump_id());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeCoinIncomeDetailView", sb6.toString(), null);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_LAST_INCOME_ANNOUNCEMENT_CLICK_BOOLEAN_SYNC, Boolean.TRUE);
        View view2 = this.f220960e;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView$refreshAnnouncement$1$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView$refreshAnnouncement$1$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (this.f220961f) {
            ((f5) bv4.n0.c(f5.class)).getClass();
            WeCoinIncomeDetailView context = this.f220962g;
            kotlin.jvm.internal.o.g(context, "context");
            kotlin.jvm.internal.o.g(info, "info");
            y42.t2 t2Var = y42.t2.f429717a;
            y42.l0 l0Var = new y42.l0(info);
            l0Var.f429624n = 0;
            y42.t2.g(t2Var, context, l0Var, 0, null, 8, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView$refreshAnnouncement$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
