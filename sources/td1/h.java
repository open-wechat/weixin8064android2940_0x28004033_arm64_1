package td1;

import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.widget.desktop.AppBrandDesktopDragView;
import com.tencent.mm.plugin.taskbar.ui.section.weapp.TaskBarSectionMyWeAppRecyclerView;
import com.tencent.mm.plugin.taskbar.ui.section.weapp.TaskBarSectionWeAppRecyclerView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class h implements ud1.a {

    /* renamed from: a */
    public final /* synthetic */ AppBrandDesktopDragView f363647a;

    public h(AppBrandDesktopDragView appBrandDesktopDragView) {
        this.f363647a = appBrandDesktopDragView;
    }

    public ImageView a() {
        i44.j0 j0Var;
        View viewK;
        l0 l0Var = this.f363647a.I;
        if (l0Var == null || (j0Var = ((i44.f0) l0Var).f266777a.f162808c2) == null || (viewK = j0Var.k()) == null) {
            return null;
        }
        return (ImageView) viewK.findViewById(R.id.jr6);
    }

    public boolean b(RecyclerView recyclerView) {
        AppBrandDesktopDragView appBrandDesktopDragView = this.f363647a;
        l0 l0Var = appBrandDesktopDragView.I;
        if (l0Var == null) {
            m2.j("MicroMsg.AppBrandDesktopDragView", "isInAreaAndFromCommonUsedWeAppRecyclerView jacob InAreaFalse", null);
            return false;
        }
        if (!((i44.f0) l0Var).a()) {
            return false;
        }
        ((i44.f0) appBrandDesktopDragView.I).getClass();
        return recyclerView.getId() == R.id.r8w;
    }

    public boolean c(RecyclerView recyclerView) {
        AppBrandDesktopDragView appBrandDesktopDragView = this.f363647a;
        l0 l0Var = appBrandDesktopDragView.I;
        if (l0Var == null) {
            m2.j("MicroMsg.AppBrandDesktopDragView", "jacob InAreaFalse", null);
            return false;
        }
        if (!((i44.f0) l0Var).a()) {
            return false;
        }
        ((i44.f0) appBrandDesktopDragView.I).getClass();
        return recyclerView.getId() == R.id.nz1;
    }

    public int d() {
        TaskBarSectionMyWeAppRecyclerView taskBarSectionMyWeAppRecyclerView;
        TaskBarSectionWeAppRecyclerView taskBarSectionWeAppRecyclerView = ((i44.f0) this.f363647a.I).f266777a;
        i44.j0 j0Var = taskBarSectionWeAppRecyclerView.f162808c2;
        if (j0Var == null) {
            return -1;
        }
        if (j0Var.m()) {
            return taskBarSectionWeAppRecyclerView.f162808c2.i();
        }
        i44.o oVar = (i44.o) taskBarSectionWeAppRecyclerView.f162808c2.k();
        if (oVar == null || (taskBarSectionMyWeAppRecyclerView = (TaskBarSectionMyWeAppRecyclerView) oVar.findViewById(R.id.nz0)) == null) {
            return -1;
        }
        return taskBarSectionMyWeAppRecyclerView.getDataList().size();
    }
}
