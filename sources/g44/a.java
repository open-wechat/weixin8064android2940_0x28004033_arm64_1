package g44;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.taskbar.ui.TaskBarView;
import com.tencent.mm.plugin.taskbar.ui.a2;
import com.tencent.mm.plugin.taskbar.ui.b2;
import com.tencent.mm.plugin.taskbar.ui.o2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;
import o55.r;

/* loaded from: classes9.dex */
public final class a extends c2 {

    /* renamed from: d */
    public final /* synthetic */ e f236043d;

    public a(e eVar) {
        this.f236043d = eVar;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return ((ArrayList) this.f236043d.getViewModel().f19559d).size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        b viewHolder = (b) h3Var;
        o.g(viewHolder, "viewHolder");
        long jCurrentTimeMillis = System.currentTimeMillis();
        e eVar = this.f236043d;
        MultiTaskInfo multiTaskInfo = (MultiTaskInfo) ((ArrayList) eVar.getViewModel().f19559d).get(i16);
        m2.j("MicroMsg.TaskBarSectionBaseView", "configItemViewHolderOnBind %d %d", Integer.valueOf(viewHolder.getAdapterPosition()), Integer.valueOf(eVar.f19548e));
        View view = viewHolder.itemView;
        view.setTag(R.id.cvq, new r(eVar.getContext(), view));
        view.setOnClickListener(new c44.c(viewHolder, eVar));
        view.setOnLongClickListener(new c44.g(eVar, viewHolder));
        MultiTaskInfo multiTaskInfo2 = (MultiTaskInfo) ((ArrayList) eVar.getViewModel().f19559d).get(i16);
        o.g(multiTaskInfo2, "multiTaskInfo");
        TaskBarView taskBarView = (TaskBarView) eVar.f19547d;
        if (!taskBarView.f162636s2) {
            o2 o2Var = taskBarView.W1;
            o2Var.getClass();
            m2.j("MicroMsg.TaskBarViewPresenter", "reportOnItemAppear type:%d,multiTaskId:%s", Integer.valueOf(multiTaskInfo2.field_type), multiTaskInfo2.field_id);
            int iA = o2Var.f162770t.a(multiTaskInfo2.field_type);
            a2 a2Var = o2Var.f162751a;
            if (a2Var != null && ((TaskBarView) a2Var).f162633p2) {
                o2Var.f162770t.d(2, iA, multiTaskInfo2.field_id, 1, "", "", 0, o2Var.f162762l, "");
            } else {
                b2 b2Var = new b2();
                b2Var.f162666a = 1;
                b2Var.f162667b = iA;
                b2Var.f162668c = multiTaskInfo2.field_id;
                b2Var.f162669d = multiTaskInfo2;
                o2Var.f162773w.add(b2Var);
            }
        }
        j jVar = (j) eVar.f236057o.get(Integer.valueOf(multiTaskInfo.field_type));
        if (jVar != null) {
            jVar.d(i16, viewHolder, eVar.getViewModel());
        }
        View view2 = viewHolder.itemView;
        StringBuilder sb6 = new StringBuilder();
        sb6.append((Object) viewHolder.f236047g.getText());
        sb6.append(',');
        sb6.append((Object) viewHolder.f236046f.getText());
        view2.setContentDescription(sb6.toString());
        m2.j("MicroMsg.TaskBarSectionOtherView", "onBindViewHolder end " + multiTaskInfo.field_type + ' ' + (System.currentTimeMillis() - jCurrentTimeMillis) + ' ' + multiTaskInfo.E0().getString(1), null);
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup p06, int i16) {
        o.g(p06, "p0");
        View viewInflate = LayoutInflater.from(p06.getContext()).inflate(R.layout.cxx, p06, false);
        o.f(viewInflate, "inflate(...)");
        return new b(viewInflate);
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16, List payloads) {
        b holder = (b) h3Var;
        o.g(holder, "holder");
        o.g(payloads, "payloads");
        if (payloads.isEmpty()) {
            super.onBindViewHolder(holder, i16, payloads);
        }
    }
}
