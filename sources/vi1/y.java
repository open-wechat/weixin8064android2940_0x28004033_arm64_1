package vi1;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class y implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d0 f382172d;

    public y(d0 d0Var) {
        this.f382172d = d0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/biz/scheme/LaunchMpBottomSheet$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d0 d0Var = this.f382172d;
        d0Var.b();
        v vVar = d0Var.f382147u;
        if (vVar != null) {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", "https://a.app.qq.com/o/simple.jsp?pkgname=com.tencent.mp");
            intent.putExtra("useJs", true);
            intent.putExtra("vertical_scroll", true);
            intent.putExtra("key_enable_fts_quick", true);
            oq4.l.j(((xi1.k) vVar).f424006a, "webview", ".ui.tools.WebViewUI", intent, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/biz/scheme/LaunchMpBottomSheet$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
