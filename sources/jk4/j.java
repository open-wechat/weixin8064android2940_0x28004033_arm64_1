package jk4;

import android.view.View;
import java.util.ArrayList;
import java.util.List;
import mh4.z0;
import sb0.g2;

/* loaded from: classes9.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f280730d;

    public j(n nVar) {
        this.f280730d = nVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        List list;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/fts/uic/FTSNativeTeachHistoryBoxUIC$onCreateAfter$1$2$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n.L3(this.f280730d, 3208, null, null, 6, null);
        n nVar = this.f280730d;
        nVar.getClass();
        ((g2) ((z0) bv4.n0.c(z0.class))).aa().A("websearch:history14", "[]");
        b bVar = nVar.f280748h;
        if (bVar != null && (list = bVar.f280679c) != null) {
            ((ArrayList) list).clear();
        }
        n.M3(nVar, false, 1, null);
        nVar.E3();
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/fts/uic/FTSNativeTeachHistoryBoxUIC$onCreateAfter$1$2$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
