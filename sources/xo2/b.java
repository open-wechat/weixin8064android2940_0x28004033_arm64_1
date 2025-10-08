package xo2;

import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.finder.assist.j0;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f425717d;

    public b(f fVar) {
        this.f425717d = fVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/teenmode/FinderTeenModeFloatPageUIC$checkTeenModeIcon$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv4.m mVarC = n0.c(j0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        j0.Oe((j0) mVarC, this.f425717d.getContext(), null, 2, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/teenmode/FinderTeenModeFloatPageUIC$checkTeenModeIcon$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
