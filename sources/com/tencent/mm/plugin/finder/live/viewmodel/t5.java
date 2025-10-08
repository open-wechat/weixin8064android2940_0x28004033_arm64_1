package com.tencent.mm.plugin.finder.live.viewmodel;

import android.content.res.Resources;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import qb2.nc;
import y62.aa;

/* loaded from: classes.dex */
public final class t5 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public tb2.e f110960d;

    /* renamed from: e, reason: collision with root package name */
    public cc2.p8 f110961e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t5(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public final void B3() throws JSONException, Resources.NotFoundException {
        cc2.l8 l8Var;
        aa aaVar;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
        if (k0Var != null && (aaVar = (aa) k0Var.getController(aa.class)) != null) {
            d72.c0 c0Var = aaVar.f430215m;
            if (c0Var != null) {
                c0Var.c(8);
            }
            kotlinx.coroutines.q2 q2Var = aaVar.f430216n;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
        }
        cc2.p8 p8Var = this.f110961e;
        if (p8Var != null && (l8Var = p8Var.f22527g) != null) {
            l8Var.b();
        }
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.j5((qa) mVarC, yc2.q1.f434282e, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434239e), null, null, null, null, false, 124, null);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "2");
        bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        qa qaVar = (qa) mVarC2;
        yc2.a1 a1Var = yc2.a1.f433727e;
        qa.wf(qaVar, 31L, jSONObject.toString(), null, 4, null);
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        View view = ((h4) d05.z.f207384a.a(activity).a(h4.class)).f110680e;
        View viewFindViewById = view != null ? view.findViewById(R.id.qrv) : null;
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            View view2 = viewFindViewById;
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderLiveNewPostGuideUIC", "hideBubble", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/viewmodel/FinderLiveNewPostGuideUIC", "hideBubble", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_NEW_POST_MODE_GUIDE_BUBBLE_PAY_MIC_BOOLEAN_SYNC, Boolean.TRUE);
    }
}
