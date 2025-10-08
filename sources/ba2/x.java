package ba2;

import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.LinkedList;
import tw4.u7;

/* loaded from: classes3.dex */
public final class x implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f13887d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c0 f13888e;

    public x(z zVar, c0 c0Var) {
        this.f13887d = zVar;
        this.f13888e = c0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/pk/FinderLiveAnchorTeamPkApplyPanelWidget$TeamViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z zVar = this.f13887d;
        if (zVar.f13902k) {
            c0 c0Var = this.f13888e;
            c0Var.getClass();
            qa2.k kVar = zVar.f13897f;
            qa2.k kVar2 = qa2.k.f334070d;
            LinkedList linkedList = c0Var.f13741p;
            LinkedList linkedList2 = c0Var.f13740o;
            if (kVar == kVar2) {
                if (linkedList.size() <= 2) {
                    zVar.a(qa2.k.f334071e);
                    v72.f fVar = c0Var.f13739n;
                    if (fVar == null) {
                        kotlin.jvm.internal.o.o("uiBinding");
                        throw null;
                    }
                    LinearLayout blueTeamLayout = fVar.f379689b;
                    kotlin.jvm.internal.o.f(blueTeamLayout, "blueTeamLayout");
                    c0Var.x(zVar, blueTeamLayout);
                    xd2.p pVar = zVar.f13898g;
                    if (pVar != null) {
                        linkedList2.remove(pVar);
                        linkedList.add(pVar);
                    }
                }
            } else if (linkedList2.size() <= 2) {
                zVar.a(kVar2);
                v72.f fVar2 = c0Var.f13739n;
                if (fVar2 == null) {
                    kotlin.jvm.internal.o.o("uiBinding");
                    throw null;
                }
                LinearLayout redTeamLayout = fVar2.f379694g;
                kotlin.jvm.internal.o.f(redTeamLayout, "redTeamLayout");
                c0Var.x(zVar, redTeamLayout);
                xd2.p pVar2 = zVar.f13898g;
                if (pVar2 != null) {
                    linkedList.remove(pVar2);
                    linkedList2.add(pVar2);
                }
            }
            c0Var.A();
        } else {
            u7.makeText(zVar.f13892a.getContext(), R.string.eg9, 0).show();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/pk/FinderLiveAnchorTeamPkApplyPanelWidget$TeamViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
