package cc2;

import android.view.View;
import java.util.ArrayList;
import pp2.qa;

/* loaded from: classes.dex */
public final class b5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c5 f22107d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p8 f22108e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.view.w2 f22109f;

    public b5(c5 c5Var, p8 p8Var, com.tencent.mm.plugin.finder.view.w2 w2Var) {
        this.f22107d = c5Var;
        this.f22108e = p8Var;
        this.f22109f = w2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/moreaction/AssistantFastCommentOption$addItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        dc2.e.e(this.f22107d, false, 1, null);
        this.f22108e.j(aj0.b.f3832w4, null);
        this.f22109f.h();
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.j5((qa) mVarC, yc2.q1.D, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434240f), null, null, null, null, false, 124, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/moreaction/AssistantFastCommentOption$addItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
