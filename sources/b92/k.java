package b92;

import android.view.View;
import com.tencent.mm.plugin.finder.live.ktv.view.KTVInteractiveWidget;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ KTVInteractiveWidget f13299d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f13300e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f13301f;

    public k(KTVInteractiveWidget kTVInteractiveWidget, String str, int i16) {
        this.f13299d = kTVInteractiveWidget;
        this.f13300e = str;
        this.f13301f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        r82.r rVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/ktv/view/KTVInteractiveWidget$checkAndShowGuide$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        KTVInteractiveWidget kTVInteractiveWidget = this.f13299d;
        ka2.w wVar = kTVInteractiveWidget.f105783r;
        String str = this.f13300e;
        if (wVar != null && (rVar = (r82.r) wVar.T0(r82.r.class)) != null) {
            rVar.Q3(2, str);
        }
        KTVInteractiveWidget.b(kTVInteractiveWidget, str, this.f13301f);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = kTVInteractiveWidget.f105789x;
        if (i1Var != null) {
            i1Var.t();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/ktv/view/KTVInteractiveWidget$checkAndShowGuide$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
