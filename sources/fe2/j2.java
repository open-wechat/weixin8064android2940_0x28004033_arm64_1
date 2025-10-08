package fe2;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class j2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228121d;

    public j2(l5 l5Var) {
        this.f228121d = l5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/viewmodel/state/visitor/FinderLiveVisitorLivingUIC$lazyInitPlugins$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l5 l5Var = this.f228121d;
        AppCompatActivity activity = l5Var.f389182b;
        kotlin.jvm.internal.o.g(activity, "activity");
        if (((bd2.v) d05.z.f207384a.a(activity).a(bd2.v.class)).f14521e) {
            AppCompatActivity activity2 = l5Var.f389182b;
            kotlin.jvm.internal.o.g(activity2, "activity");
            bd2.q qVar = ((bd2.v) d05.z.f207384a.a(activity2).a(bd2.v.class)).f14522f;
            if (qVar != null) {
                bd2.q.e(qVar, 0L, null, 3, null);
            }
            AppCompatActivity activity3 = l5Var.f389182b;
            kotlin.jvm.internal.o.g(activity3, "activity");
            ((bd2.v) d05.z.f207384a.a(activity3).a(bd2.v.class)).f14525i.f14517h = 3;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/viewmodel/state/visitor/FinderLiveVisitorLivingUIC$lazyInitPlugins$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
