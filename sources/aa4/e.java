package aa4;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import wq4.ma6;

/* loaded from: classes9.dex */
public class e implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ma6 f2085d;

    /* renamed from: e */
    public final /* synthetic */ h f2086e;

    public e(h hVar, ma6 ma6Var) {
        this.f2086e = hVar;
        this.f2085d = ma6Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/topstory/ui/widget/FeedbackPopupWindow$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", this.f2085d.T.f403009e);
        oq4.l.j(this.f2086e.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/topstory/ui/widget/FeedbackPopupWindow$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
