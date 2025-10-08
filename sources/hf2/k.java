package hf2;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import wq4.jn0;

/* loaded from: classes2.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f261147d;

    public k(x xVar) {
        this.f261147d = xVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/member/area/uic/FinderMemberAreaHeaderUIC$initViews$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        x xVar = this.f261147d;
        jn0 jn0Var = (jn0) xVar.f11289d;
        String str = jn0Var != null ? jn0Var.f402557r : null;
        if (!(str == null || str.length() == 0)) {
            jn0 jn0Var2 = (jn0) xVar.f11289d;
            intent.putExtra("rawUrl", jn0Var2 != null ? jn0Var2.f402557r : null);
            oq4.l.j(xVar.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/member/area/uic/FinderMemberAreaHeaderUIC$initViews$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
