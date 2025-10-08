package b92;

import android.view.View;
import com.tencent.mm.plugin.finder.live.ktv.view.KTVInteractiveWidget;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ KTVInteractiveWidget f13294d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f13295e;

    public j(KTVInteractiveWidget kTVInteractiveWidget, String str) {
        this.f13294d = kTVInteractiveWidget;
        this.f13295e = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        r82.r rVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/ktv/view/KTVInteractiveWidget$checkAndShowGuide$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        KTVInteractiveWidget kTVInteractiveWidget = this.f13294d;
        ka2.w wVar = kTVInteractiveWidget.f105783r;
        if (wVar != null && (rVar = (r82.r) wVar.T0(r82.r.class)) != null) {
            rVar.Q3(3, this.f13295e);
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var = kTVInteractiveWidget.f105789x;
        if (i1Var != null) {
            i1Var.t();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/ktv/view/KTVInteractiveWidget$checkAndShowGuide$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
