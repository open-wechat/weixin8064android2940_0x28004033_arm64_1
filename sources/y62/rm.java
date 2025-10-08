package y62;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.plugin.ld0;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class rm implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ vm f431639d;

    public rm(vm vmVar) {
        this.f431639d = vmVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        ld0 ld0Var;
        ViewGroup viewGroupH1;
        Boolean bool = (Boolean) obj;
        kotlin.jvm.internal.o.d(bool);
        boolean zBooleanValue = bool.booleanValue();
        vm vmVar = this.f431639d;
        if (zBooleanValue) {
            vmVar.Q3("onCardVisibleLiveData", false);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(vmVar.f431995m, "[onCardVisibleLiveData] try show bubble", null);
        View view = vmVar.f431996n;
        if (view != null) {
            int i16 = vmVar.f432004v;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/LivePkgGiftBubbleGuideViewController$onViewMount$3$1", "onChanged", "(Ljava/lang/Boolean;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/controller/LivePkgGiftBubbleGuideViewController$onViewMount$3$1", "onChanged", "(Ljava/lang/Boolean;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (vmVar.f432004v != 0 || (ld0Var = (ld0) vmVar.E3(ld0.class)) == null || (viewGroupH1 = ld0Var.H1()) == null) {
            return;
        }
        ViewGroup viewGroup = viewGroupH1.isShown() ? viewGroupH1 : null;
        if (viewGroup == null || vmVar.P3(viewGroup)) {
            return;
        }
        vmVar.Q3("onCardVisibleLiveData", false);
    }
}
