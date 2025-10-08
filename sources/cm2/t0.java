package cm2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class t0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c75.s0 f25221d;

    /* renamed from: e */
    public final /* synthetic */ String f25222e;

    /* renamed from: f */
    public final /* synthetic */ fm2.i f25223f;

    public t0(c75.s0 s0Var, String str, fm2.i iVar) {
        this.f25221d = s0Var;
        this.f25222e = str;
        this.f25223f = iVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/uniComments/convert/UniFeedCommentLevel2Convert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Fh(this.f25221d, this.f25222e, this.f25223f);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/uniComments/convert/UniFeedCommentLevel2Convert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
