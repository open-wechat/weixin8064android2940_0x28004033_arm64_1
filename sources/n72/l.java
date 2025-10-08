package n72;

import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.finder.live.view.cd;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import org.json.JSONException;
import pp2.qa;
import yc2.h0;
import zd2.x0;

/* loaded from: classes3.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ p f309226d;

    public l(p pVar) {
        this.f309226d = pVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/screencast/AnchorScreenCastLivingStatusController$onViewMount$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((h0) ((qa) n0.c(qa.class))).ic(7);
        m2.j("FinderLiveAnchorScreenCastLivingStatusController", "#enableBtn click ", null);
        p pVar = this.f309226d;
        pVar.getClass();
        th0.q qVar = th0.q.Q1;
        boolean z16 = false;
        if (qVar != null) {
            if (qVar == null) {
                th0.q.Q1 = new th0.q(ci0.a.f23895a.a());
            }
            th0.q qVar2 = th0.q.Q1;
            kotlin.jvm.internal.o.d(qVar2);
            boolean z17 = fi0.s.f229505b != null;
            boolean zH = qVar2.D.h();
            boolean zR3 = ((x0) pVar.business(x0.class)).R3();
            m2.j("FinderLiveAnchorScreenCastLivingStatusController", "#canExecuteScreenCast isScreenCastRunning=" + z17 + " isLiving=" + zH + " isScreenCastGameMode=" + zR3, null);
            if (!z17 && zH && zR3) {
                z16 = true;
            }
        } else {
            m2.j("FinderLiveAnchorScreenCastLivingStatusController", "#canExecuteScreenCast not instance", null);
        }
        if (z16) {
            cd cdVar = new cd(pVar.B3(), null, 2, null);
            cdVar.f109839m = f.f309216d;
            cdVar.f109837h = g.f309217d;
            cdVar.f109838i = new h(pVar);
            cdVar.u();
            ((h0) ((qa) n0.c(qa.class))).ic(1);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/screencast/AnchorScreenCastLivingStatusController$onViewMount$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
