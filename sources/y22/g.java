package y22;

import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.finder.storage.a20;
import java.util.ArrayList;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f428794d;

    public g(h hVar) {
        this.f428794d = hVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/topic/uic/FinderTopicPostUIC$initViews$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        h hVar = this.f428794d;
        boolean booleanExtra = hVar.getIntent().getBooleanExtra("KEY_FINDER_NEED_POST_TO_COMMENT", false);
        a20 a20Var = a20.f118939a;
        rj2.e eVar = new rj2.e(((Number) ((o32.g) ((oh5.n) a20.O6).getValue()).p()).intValue() == 1 ? 2 : 1, 49, 25);
        vr2 vr2Var = (vr2) hVar.f11289d;
        String string = vr2Var != null ? vr2Var.getString(0) : null;
        if (string == null) {
            string = "";
        }
        eVar.f346551e = string;
        eVar.f346550d = hVar.f428795g;
        eVar.f346559m = booleanExtra;
        bv4.m mVarC = n0.c(w00.e.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        w00.e.Hc((w00.e) mVarC, hVar.getActivity(), eVar, null, 4, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/topic/uic/FinderTopicPostUIC$initViews$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
