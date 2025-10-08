package jk4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f280703d;

    public g(n nVar) {
        this.f280703d = nVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/fts/uic/FTSNativeTeachHistoryBoxUIC$onCreateAfter$1$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n nVar = this.f280703d;
        n.L3(nVar, nVar.f280745e ? 3204 : 3203, null, null, 6, null);
        n nVar2 = this.f280703d;
        nVar2.f280745e = !nVar2.f280745e;
        n.M3(nVar2, false, 1, null);
        nVar2.E3();
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/fts/uic/FTSNativeTeachHistoryBoxUIC$onCreateAfter$1$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
