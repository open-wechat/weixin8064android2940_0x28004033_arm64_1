package cm2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class s0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c75.s0 f25216d;

    /* renamed from: e */
    public final /* synthetic */ String f25217e;

    /* renamed from: f */
    public final /* synthetic */ fm2.i f25218f;

    public s0(c75.s0 s0Var, String str, fm2.i iVar) {
        this.f25216d = s0Var;
        this.f25217e = str;
        this.f25218f = iVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/uniComments/convert/UniFeedCommentLevel2Convert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Fh(this.f25216d, this.f25217e, this.f25218f);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/uniComments/convert/UniFeedCommentLevel2Convert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
