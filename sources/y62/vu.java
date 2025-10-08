package y62;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.ui.MMActivity;
import com.tencent.rtmp.TXLiveConstants;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class vu implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xu f432022d;

    public vu(xu xuVar) {
        this.f432022d = xuVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ul2.t tVar;
        ul2.u uVar;
        Intent intent;
        com.tencent.mm.plugin.finder.live.widget.dk dkVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/MoreActionController$enableBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        yc2.h0 h0Var = (yc2.h0) bv4.n0.c(yc2.h0.class);
        StringBuilder sb6 = new StringBuilder();
        xu xuVar = this.f432022d;
        sb6.append(((zd2.x0) xuVar.business(zd2.x0.class)).f444316p.f411172e);
        sb6.append('_');
        sb6.append(System.currentTimeMillis());
        String shareId = sb6.toString();
        h0Var.getClass();
        kotlin.jvm.internal.o.g(shareId, "shareId");
        yc2.h4 h4Var = yc2.h0.f433913i;
        h4Var.getClass();
        h4Var.F = shareId;
        md2.k4 k4Var = md2.k4.f304092a;
        if (k4Var.A1()) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa.j5((pp2.qa) mVarC, yc2.q1.f434282e, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434240f), null, null, null, null, false, 124, null);
        } else {
            bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            pp2.qa.j5((pp2.qa) mVarC2, yc2.q1.f434282e, null, null, null, null, null, false, 126, null);
        }
        xuVar.Q3();
        cs csVar = (cs) xuVar.controller(cs.class);
        if (csVar != null) {
            csVar.R3();
            kotlinx.coroutines.q2 q2Var = csVar.f430397n;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
        }
        t9 t9Var = (t9) xuVar.controller(t9.class);
        if (t9Var != null && (dkVar = (com.tencent.mm.plugin.finder.live.widget.dk) t9Var.f431768n.remove(2)) != null) {
            dkVar.dismiss();
        }
        MMActivity mMActivityA3 = xuVar.A3();
        if (mMActivityA3 != null && (intent = mMActivityA3.getIntent()) != null) {
            intent.putExtra("KEY_PARAMS_DO_ACTION", 0);
        }
        if (((zd2.v0) xuVar.business(zd2.v0.class)).C4() && (tVar = (ul2.t) xuVar.E3(ul2.t.class)) != null && (uVar = tVar.f374017r) != null) {
            uVar.a();
            uVar.c(TXLiveConstants.PLAY_EVT_VOD_PLAY_PREPARED);
        }
        if (!k4Var.C1(xuVar.getStore().getLiveRoomData())) {
            e72.d0.f219520z.a(1, 3);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/MoreActionController$enableBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
