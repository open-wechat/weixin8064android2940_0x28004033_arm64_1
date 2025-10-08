package h84;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import vj.aa;

/* loaded from: classes9.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f259895d;

    public c(g gVar) {
        this.f259895d = gVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ting/playapp/base/floatball/TingBaseFloatBallHelper$onCoverClickListener$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g gVar = this.f259895d;
        m2.j(gVar.f259899n, "TingBaseFloatBallHelper onFloatBallCoverClick %s", gVar.f259900o);
        gVar.x2(aa.f382942e);
        if (gVar.f259908w == null) {
            gVar.f259908w = gVar.h2();
        }
        q74.a aVar = gVar.f259908w;
        if (aVar != null) {
            aVar.setOnCoverClickListener(null);
        }
        gVar.k();
        ie0.a.h(this, "com/tencent/mm/plugin/ting/playapp/base/floatball/TingBaseFloatBallHelper$onCoverClickListener$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
