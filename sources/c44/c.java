package c44;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.h3;
import bv4.n0;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.taskbar.ui.TaskBarView;
import com.tencent.mm.plugin.taskbar.ui.o2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import x34.e0;
import x34.p0;
import x34.r0;

/* loaded from: classes9.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h3 f19538d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f19539e;

    public c(h3 h3Var, h hVar) {
        this.f19538d = h3Var;
        this.f19539e = hVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/taskbar/ui/section/TaskBarSectionBaseView$configItemViewHolderOnBind$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int adapterPosition = this.f19538d.getAdapterPosition();
        if (adapterPosition >= 0) {
            h hVar = this.f19539e;
            if (adapterPosition < ((ArrayList) hVar.getViewModel().f19559d).size()) {
                TaskBarView taskBarView = (TaskBarView) hVar.getCallback();
                taskBarView.f162642y2 = hVar.f(adapterPosition);
                taskBarView.f162641x2 = true;
                b callback = hVar.getCallback();
                MultiTaskInfo multiTaskInfo = (MultiTaskInfo) ((ArrayList) hVar.getViewModel().f19559d).get(adapterPosition);
                o2 o2Var = ((TaskBarView) callback).W1;
                o2Var.getClass();
                o.g(multiTaskInfo, "multiTaskInfo");
                m2.j("MicroMsg.TaskBarViewPresenter", "reportOnItemClicked type:%d,pos:%d", Integer.valueOf(multiTaskInfo.field_type), Integer.valueOf(adapterPosition));
                int iA = o2Var.f162770t.a(multiTaskInfo.field_type);
                o2Var.f162774x = iA;
                o2Var.f162770t.e(iA, adapterPosition, multiTaskInfo.field_id, 1, null, "", o2Var.f162762l, "");
                e0 e0Var = (e0) n0.c(e0.class);
                Context context = hVar.getContext();
                MultiTaskInfo multiTaskInfo2 = (MultiTaskInfo) ((ArrayList) hVar.f19551h.f19559d).get(adapterPosition);
                e0Var.getClass();
                o.g(multiTaskInfo2, "multiTaskInfo");
                r0 r0Var = (r0) n0.c(r0.class);
                r0Var.getClass();
                m2.j("MicroMsg.TaskBarViewService", "notifyClick " + multiTaskInfo2.E0().getString(1) + ' ' + multiTaskInfo2.field_id + ' ' + multiTaskInfo2.field_type, null);
                HashSet hashSet = (HashSet) r0Var.f419893d.get(multiTaskInfo2.field_type);
                if (hashSet != null) {
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        ((y34.k) it.next()).a(multiTaskInfo2);
                    }
                }
                zq.g.c(y34.j.class, Integer.valueOf(multiTaskInfo2.field_type), new p0(context, multiTaskInfo2));
                ie0.a.h(this, "com/tencent/mm/plugin/taskbar/ui/section/TaskBarSectionBaseView$configItemViewHolderOnBind$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/taskbar/ui/section/TaskBarSectionBaseView$configItemViewHolderOnBind$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
