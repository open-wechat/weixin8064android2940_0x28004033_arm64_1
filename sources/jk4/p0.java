package jk4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class p0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f280760d;

    public p0(q0 q0Var) {
        this.f280760d = q0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/fts/uic/HalfScreenFTSActionBarUIC$onCreateAfter$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f280760d.getActivity().finish();
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/fts/uic/HalfScreenFTSActionBarUIC$onCreateAfter$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
