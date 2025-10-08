package q52;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Activity f333222d;

    /* renamed from: e */
    public final /* synthetic */ oh5.l f333223e;

    /* renamed from: f */
    public final /* synthetic */ int f333224f;

    public j(Activity activity, oh5.l lVar, int i16) {
        this.f333222d = activity;
        this.f333223e = lVar;
        this.f333224f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/helper/FinderJumpErrHelper$getCustomView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String str = (String) this.f333223e.f319908e;
        Activity context = this.f333222d;
        kotlin.jvm.internal.o.g(context, "context");
        if (!(str == null || str.length() == 0)) {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", str);
            oq4.l.n(context, "webview", ".ui.tools.WebViewUI", intent, this.f333224f);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/helper/FinderJumpErrHelper$getCustomView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
