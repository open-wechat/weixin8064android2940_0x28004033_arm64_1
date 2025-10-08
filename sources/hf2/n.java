package hf2;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import pp2.n7;
import pp2.qa;
import wd2.p4;
import yc2.n3;

/* loaded from: classes.dex */
public final class n implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f261183d;

    public n(x xVar) {
        this.f261183d = xVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/member/area/uic/FinderMemberAreaHeaderUIC$initViews$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((yc2.h0) ((qa) bv4.n0.c(qa.class))).getClass();
        yc2.h0.f433913i.m(n3.f434165m);
        bv4.m mVarC = bv4.n0.c(qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa qaVar = (qa) mVarC;
        yc2.a1 a1Var = yc2.a1.f433727e;
        qa.wf(qaVar, 2L, "", null, 4, null);
        Intent intent = new Intent();
        intent.putExtra("KEY_WHITE_LIST_MODE", 8);
        ((p4) ((n7) ((oh5.n) this.f261183d.f261224J).getValue())).C3(intent, false);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/member/area/uic/FinderMemberAreaHeaderUIC$initViews$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
