package v24;

import android.view.View;
import bv4.n0;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class j implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f377938d;

    public j(n nVar) {
        this.f377938d = nVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/subapp/ui/friend/FMessageConversationAdapter$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getTag() instanceof dq4.r) {
            final dq4.r rVar = (dq4.r) view.getTag();
            ((fr.a) ((gr.k) n0.c(gr.k.class))).da(this.f377938d.f377961o, new gr.j() { // from class: v24.j$$a
                @Override // gr.j
                public final void a(boolean z16) {
                    j jVar = this.f377939a;
                    n nVar = jVar.f377938d;
                    dq4.r rVar2 = rVar;
                    if (!z16) {
                        n.u(nVar, rVar2);
                        return;
                    }
                    ((fr.a) ((gr.k) n0.c(gr.k.class))).fa(nVar.f377961o, 3, rVar2.f215593a, new k(jVar, rVar2));
                }
            });
        }
        ie0.a.h(this, "com/tencent/mm/plugin/subapp/ui/friend/FMessageConversationAdapter$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
