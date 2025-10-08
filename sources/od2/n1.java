package od2;

import android.view.View;
import java.util.ArrayList;
import qb2.ee;

/* loaded from: classes3.dex */
public final class n1 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o1 f318394d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f318395e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ee f318396f;

    public n1(o1 o1Var, int i16, ee eeVar) {
        this.f318394d = o1Var;
        this.f318395e = i16;
        this.f318396f = eeVar;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorSingSongListAdapter$onBindSingSongHolder$4", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        o1 o1Var = this.f318394d;
        String str = o1Var.f318420f;
        StringBuilder sb6 = new StringBuilder("onLongClickListener position:");
        int i16 = this.f318395e;
        sb6.append(i16);
        sb6.append(",dataList.size:");
        sb6.append(o1Var.f318422h.size());
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        di5.q qVar = o1Var.f318424m;
        if (qVar != null) {
            kotlin.jvm.internal.o.d(view);
            qVar.invoke(view, Integer.valueOf(i16), this.f318396f);
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorSingSongListAdapter$onBindSingSongHolder$4", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
