package cm2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class d0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c75.s0 f25145d;

    /* renamed from: e */
    public final /* synthetic */ String f25146e;

    /* renamed from: f */
    public final /* synthetic */ fm2.i f25147f;

    public d0(c75.s0 s0Var, String str, fm2.i iVar) {
        this.f25145d = s0Var;
        this.f25146e = str;
        this.f25147f = iVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/uniComments/convert/UniFeedCommentConvert$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Fh(this.f25145d, this.f25146e, this.f25147f);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/uniComments/convert/UniFeedCommentConvert$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
