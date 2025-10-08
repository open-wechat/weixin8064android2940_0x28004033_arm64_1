package ax0;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import kotlin.jvm.internal.o;
import s65.x;
import yw0.n;
import yw0.p;

/* loaded from: classes7.dex */
public final class i implements n {

    /* renamed from: a, reason: collision with root package name */
    public LinearLayout f10227a;

    /* renamed from: b, reason: collision with root package name */
    public j f10228b;

    @Override // yw0.n
    public View a(Context context) {
        o.g(context, "context");
        if (this.f10227a == null) {
            this.f10227a = new LinearLayout(context);
            c(null, this.f10228b);
        }
        LinearLayout linearLayout = this.f10227a;
        o.d(linearLayout);
        return linearLayout;
    }

    @Override // yw0.n
    public void b(p pVar) {
        j jVar = (j) pVar;
        j jVar2 = this.f10228b;
        this.f10228b = jVar;
        c(jVar2, jVar);
    }

    public final void c(j jVar, j jVar2) {
        u65.d dVar;
        u65.c cVar;
        u65.d dVar2;
        u65.c cVar2;
        u65.d dVar3;
        u65.c cVar3;
        u65.d dVar4;
        u65.c cVar4;
        LinearLayout linearLayout = this.f10227a;
        if (linearLayout == null) {
            return;
        }
        linearLayout.setOrientation(jVar2 != null ? jVar2.f10229d : 0);
        linearLayout.setGravity(17);
        float f16 = 0.0f;
        int iA = x.a(linearLayout.getContext(), (jVar2 == null || (dVar4 = jVar2.f10230e) == null || (cVar4 = dVar4.f370395a) == null) ? 0.0f : cVar4.f370394a);
        int iA2 = x.a(linearLayout.getContext(), (jVar2 == null || (dVar3 = jVar2.f10230e) == null || (cVar3 = dVar3.f370396b) == null) ? 0.0f : cVar3.f370394a);
        int iA3 = x.a(linearLayout.getContext(), (jVar2 == null || (dVar2 = jVar2.f10230e) == null || (cVar2 = dVar2.f370397c) == null) ? 0.0f : cVar2.f370394a);
        Context context = linearLayout.getContext();
        if (jVar2 != null && (dVar = jVar2.f10230e) != null && (cVar = dVar.f370398d) != null) {
            f16 = cVar.f370394a;
        }
        linearLayout.setPadding(iA, iA2, iA3, x.a(context, f16));
    }

    @Override // yw0.n
    public p getViewModel() {
        return this.f10228b;
    }
}
