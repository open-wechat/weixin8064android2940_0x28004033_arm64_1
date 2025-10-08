package vs2;

import android.view.ViewGroup;
import gi4.d;
import gi4.e;
import ji4.i;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class b implements at4.a {

    /* renamed from: d */
    public final /* synthetic */ c f385884d;

    public b(c cVar) {
        this.f385884d = cVar;
    }

    @Override // at4.a
    public void onChanged(Object obj) {
        ViewGroup viewGroup;
        e eVar;
        os2.a state = (os2.a) obj;
        o.g(state, "state");
        os2.e eVar2 = (os2.e) state.a(os2.e.class);
        c cVar = this.f385884d;
        if (eVar2 != null && (eVar = ((i) cVar.f385885d).f23916b) != null) {
            boolean z16 = eVar2.f322122b;
            eVar.f247271f = z16;
            if (z16) {
                eVar.f247269d.post(new d(eVar));
            }
        }
        os2.e eVar3 = (os2.e) state.a(os2.e.class);
        if (eVar3 == null || (viewGroup = ((ci4.e) cVar.f385885d).f23917c) == null) {
            return;
        }
        viewGroup.setVisibility(eVar3.f322122b ? 0 : 8);
    }
}
