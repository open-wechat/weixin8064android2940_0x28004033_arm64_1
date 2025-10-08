package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import wq4.al2;

/* loaded from: classes2.dex */
public final class ui implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pi f128021d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ fl f128022e;

    public ui(pi piVar, fl flVar) {
        this.f128021d = piVar;
        this.f128022e = flVar;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC$buildTab$1$1$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i16 = 1;
        if (jCurrentTimeMillis - q52.i.f333220a >= 500) {
            z16 = false;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderFastClickHandler", "[isFastClick] true, currentClickTime:" + jCurrentTimeMillis + ", lastClickTime:" + q52.i.f333220a, null);
            z16 = true;
        }
        q52.i.f333220a = jCurrentTimeMillis;
        if (!z16) {
            pi piVar = this.f128021d;
            int i17 = piVar.f127413b;
            AppCompatActivity context = this.f128022e.getActivity();
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
            al2 al2VarK3 = jzVar != null ? jzVar.K3(piVar.f127413b) : null;
            int i18 = piVar.f127422k.f127515a == oi.f127299e ? 1 : 0;
            if (al2VarK3 != null) {
                lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
                oh5.l lVar = new oh5.l("finder_tab_context_id", al2VarK3.getString(2));
                oh5.l lVar2 = new oh5.l("finder_context_id", al2VarK3.getString(1));
                oh5.l lVar3 = new oh5.l("comment_scene", Integer.valueOf(al2VarK3.getInteger(5)));
                if (i17 == 1) {
                    i16 = 2;
                } else if (i17 == 3) {
                    i16 = 3;
                } else if (i17 != 4) {
                    i16 = 0;
                }
                ((kq1.a) vVar).gc("finder_timeline_tab", "view_clk", ph5.c1.j(lVar, lVar2, lVar3, new oh5.l("finder_tab_type", Integer.valueOf(i16)), new oh5.l("finder_tab_clk_state", Integer.valueOf(i18))), 1, false);
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC$buildTab$1$1$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
