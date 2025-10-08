package i44;

import com.tencent.mm.plugin.taskbar.ui.section.weapp.TaskBarSectionWeAppRecyclerView;

/* loaded from: classes9.dex */
public class f0 implements td1.l0 {

    /* renamed from: a */
    public final /* synthetic */ TaskBarSectionWeAppRecyclerView f266777a;

    public f0(TaskBarSectionWeAppRecyclerView taskBarSectionWeAppRecyclerView) {
        this.f266777a = taskBarSectionWeAppRecyclerView;
    }

    public boolean a() {
        TaskBarSectionWeAppRecyclerView taskBarSectionWeAppRecyclerView = this.f266777a;
        j0 j0Var = taskBarSectionWeAppRecyclerView.f162808c2;
        if (j0Var == null) {
            return false;
        }
        if (j0Var.m()) {
            return taskBarSectionWeAppRecyclerView.f162807b2;
        }
        o oVar = (o) taskBarSectionWeAppRecyclerView.f162808c2.k();
        if (oVar == null) {
            return false;
        }
        return oVar.f266831t;
    }
}
