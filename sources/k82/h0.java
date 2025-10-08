package k82;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.webview.ui.tools.widget.m1;
import com.tencent.mm.plugin.webview.ui.tools.widget.n1;
import java.util.ArrayList;
import yb0.q2;

/* loaded from: classes3.dex */
public final class h0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f287166d;

    public h0(i0 i0Var) {
        this.f287166d = i0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/gift/widget/GiftPkSelectPanelWidget$showWidget$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv4.m mVarC = bv4.n0.c(q2.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        q2 q2Var = (q2) mVarC;
        i0 i0Var = this.f287166d;
        Context context = i0Var.a().getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ((m1) q2.Sc(q2Var, context, "https://channels-aladin.wxqcloud.qq.com/aladin/html/a4d6ce43-4fdf-41d3-ac41-34c0532660cb.html?rd=wechat_redirect&hexBackgroundColor=191919#/", null, new n1(0.0f, 0.0f, null, false, false, 1, false, false, 0, false, false, 0, false, false, false, null, false, 0, false, 2, false, 1572559, null), 4, null)).show();
        i0Var.b();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/gift/widget/GiftPkSelectPanelWidget$showWidget$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
