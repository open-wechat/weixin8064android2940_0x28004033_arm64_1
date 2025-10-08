package u32;

import android.content.Context;
import android.view.View;
import fk2.f3;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class x1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c75.s0 f369538d;

    /* renamed from: e */
    public final /* synthetic */ String f369539e;

    /* renamed from: f */
    public final /* synthetic */ sf2.y0 f369540f;

    /* renamed from: g */
    public final /* synthetic */ w2 f369541g;

    public x1(c75.s0 s0Var, String str, sf2.y0 y0Var, w2 w2Var) {
        this.f369538d = s0Var;
        this.f369539e = str;
        this.f369540f = y0Var;
        this.f369541g = w2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert$onBindViewHolder$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        c75.s0 s0Var = this.f369538d;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        String str = this.f369539e;
        sf2.y0 y0Var = this.f369540f;
        w2 w2Var = this.f369541g;
        j0Var.Eh(context, str, y0Var, w2Var.f369371e.N(), w2Var.f369371e.W());
        bv4.m mVarC = bv4.n0.c(f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        Context context2 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        ((f3) mVarC).gf(context2, this.f369540f.f355659d.field_feedId, (8 & 4) != 0 ? false : true, (8 & 8) != 0 ? false : false, 2, (8 & 32) != 0 ? false : false);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert$onBindViewHolder$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
