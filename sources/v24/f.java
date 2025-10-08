package v24;

import android.view.View;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f377928d;

    public f(n nVar) {
        this.f377928d = nVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/subapp/ui/friend/FMessageConversationAdapter$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getTag() instanceof dq4.r) {
            final dq4.r rVar = (dq4.r) view.getTag();
            if (rVar == null || x8.K0(rVar.f215593a)) {
                m2.e("MicroMsg.FMessageConversationUI", "cpan add contact failed. username is null.", null);
                ie0.a.h(this, "com/tencent/mm/plugin/subapp/ui/friend/FMessageConversationAdapter$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            } else {
                ((fr.a) ((gr.k) n0.c(gr.k.class))).da(this.f377928d.f377961o, new gr.j() { // from class: v24.f$$a
                    @Override // gr.j
                    public final void a(boolean z16) {
                        f fVar = this.f377929a;
                        n nVar = fVar.f377928d;
                        dq4.r rVar2 = rVar;
                        if (!z16) {
                            n.t(nVar, rVar2);
                            return;
                        }
                        ((fr.a) ((gr.k) n0.c(gr.k.class))).fa(nVar.f377961o, 1, rVar2.f215593a, new g(fVar, rVar2));
                    }
                });
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/subapp/ui/friend/FMessageConversationAdapter$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
