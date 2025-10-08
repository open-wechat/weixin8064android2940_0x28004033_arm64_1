package od2;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;
import pp2.qa;

/* loaded from: classes3.dex */
public final class c4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ int f318048d;

    /* renamed from: e */
    public final /* synthetic */ f4 f318049e;

    public c4(int i16, f4 f4Var) {
        this.f318048d = i16;
        this.f318049e = f4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveFastCommentInputAdapter$bindInputFastComment$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((yc2.p0) mVarC).Jd(2, 7, null);
        bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        qa qaVar = (qa) mVarC2;
        yc2.q1 q1Var = yc2.q1.E;
        oh5.l lVar = new oh5.l("button_type", "0");
        int i16 = this.f318048d;
        oh5.l lVar2 = new oh5.l("quick_reply_index", String.valueOf(i16));
        f4 f4Var = this.f318049e;
        qa.j5(qaVar, q1Var, ph5.c1.k(lVar, lVar2, new oh5.l("quick_reply_content", ((b4) f4Var.f318121e.get(i16)).f318010a)), null, null, null, null, false, 124, null);
        f4.v(f4Var, (b4) ph5.n0.Y(f4Var.f318121e, i16));
        di5.a aVar = f4Var.f318122f;
        if (aVar != null) {
            aVar.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveFastCommentInputAdapter$bindInputFastComment$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
