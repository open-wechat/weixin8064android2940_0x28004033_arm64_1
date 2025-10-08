package jk4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f280731d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f280732e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f280733f;

    public k(n nVar, c cVar, int i16) {
        this.f280731d = nVar;
        this.f280732e = cVar;
        this.f280733f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/fts/uic/FTSNativeTeachHistoryBoxUIC$updateHistoryBox$1$1$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = this.f280733f;
        Integer numValueOf = Integer.valueOf(i16);
        n nVar = this.f280731d;
        c cVar = this.f280732e;
        nVar.K3(3210, cVar, numValueOf);
        nVar.I3(cVar, i16);
        n.M3(nVar, false, 1, null);
        nVar.E3();
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/fts/uic/FTSNativeTeachHistoryBoxUIC$updateHistoryBox$1$1$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
