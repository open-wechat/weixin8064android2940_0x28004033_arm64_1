package cc2;

import android.view.View;
import java.util.ArrayList;
import pp2.qa;

/* loaded from: classes.dex */
public final class z4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a5 f22815d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p8 f22816e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.view.w2 f22817f;

    public z4(a5 a5Var, p8 p8Var, com.tencent.mm.plugin.finder.view.w2 w2Var) {
        this.f22815d = a5Var;
        this.f22816e = p8Var;
        this.f22817f = w2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/moreaction/AssistantEditTitleOption$addItem$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        dc2.e.e(this.f22815d, false, 1, null);
        this.f22816e.j(aj0.b.f3827v4, null);
        this.f22817f.h();
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.hb((yc2.p0) mVarC, 1, null, 2, null);
        bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        qa.j5((qa) mVarC2, yc2.q1.L, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434240f), null, null, null, null, false, 124, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/moreaction/AssistantEditTitleOption$addItem$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
