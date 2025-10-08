package n72;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import wq4.gk1;
import zd2.v0;

/* loaded from: classes3.dex */
public final class n implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ p f309228d;

    public n(p pVar) {
        this.f309228d = pVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/screencast/AnchorScreenCastLivingStatusController$onViewMount$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        p pVar = this.f309228d;
        if (pVar.f309232m != null) {
            p.N3(pVar);
        } else {
            m mVar = new m(pVar);
            gk1 gk1Var = ((v0) pVar.business(v0.class)).f444216s2;
            String string = gk1Var != null ? gk1Var.getString(2) : null;
            m2.j("FinderLiveAnchorScreenCastLivingStatusController", "[requestGameUserInfo] appId = " + string, null);
            if (string != null) {
                String str = string.length() > 0 ? string : null;
                if (str != null) {
                    i62.v vVar = new i62.v(str, 0, false, null, false, null, 60, null);
                    vVar.q(pVar.B3(), pVar.B3().getResources().getString(R.string.f9y), 0L);
                    ma5.g gVarJ = vVar.j();
                    gVarJ.m((MMActivity) pVar.B3());
                    gVarJ.K(new o(pVar, mVar, str));
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/screencast/AnchorScreenCastLivingStatusController$onViewMount$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
