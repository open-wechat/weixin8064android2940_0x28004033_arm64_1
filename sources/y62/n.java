package y62;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.permission.RequestFloatWindowPermissionDialog;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class n implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f431296d;

    public n(q qVar) {
        this.f431296d = qVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/AnchorMiniViewController$checkShowMiniViewBtn$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        q qVar = this.f431296d;
        tb2.e liveRoomData = qVar.getStore().getLiveRoomData();
        String str = qVar.f431508m;
        com.tencent.mm.sdk.platformtools.m2.j(str, "doMiniWindow", null);
        if (((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "doMiniWindow permission ok", null);
            Bundle bundle = new Bundle();
            bundle.putInt("PARAM_LIVE_MINI_WINDOW_GENERATE_TYPE", 2);
            bundle.putInt("PARAM_LIVE_MINI_WINDOW_OP_TYPE", 12);
            qVar.L3(aj0.b.B, bundle);
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
            yc2.h4 h4Var = yc2.h0.f433913i;
            h4Var.U = true;
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
            h4Var.V = false;
        } else {
            com.tencent.mm.sdk.platformtools.m2.e(str, "doMiniWindow, permission denied", null);
            d72.b.M3(qVar, aj0.b.D, null, 2, null);
            h70.i iVar = (h70.i) bv4.n0.c(h70.i.class);
            String string = context.getString(R.string.gff);
            p pVar = new p(qVar, liveRoomData);
            String strA = po4.a.a();
            ((g70.f) iVar).getClass();
            RequestFloatWindowPermissionDialog.J6(context, string, pVar, false, strA);
        }
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        yc2.i4 i4Var = yc2.i4.f434030x1;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("element", 1);
        jSONObject.put("type", 2);
        pp2.qa.L6(qaVar, i4Var, jSONObject.toString(), null, 4, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/AnchorMiniViewController$checkShowMiniViewBtn$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
