package m92;

import android.view.View;
import bv4.n0;
import java.util.ArrayList;
import yc2.h0;
import yc2.i3;

/* loaded from: classes3.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f303633d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f303634e;

    public f(h hVar, b bVar) {
        this.f303633d = hVar;
        this.f303634e = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/adapter/FinderLiveMicMemberLinearAdapter$bindMember$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.l lVar = this.f303633d.f303646r;
        if (lVar != null) {
            lVar.invoke(this.f303634e.f303617a);
        }
        ((h0) n0.c(h0.class)).Ad(i3.f433986e);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/adapter/FinderLiveMicMemberLinearAdapter$bindMember$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
