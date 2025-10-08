package ou1;

import com.tencent.mm.ui.widget.dialog.m3;
import rg0.j1;

/* loaded from: classes10.dex */
public final class d implements m3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f322483a;

    public d(g gVar) {
        this.f322483a = gVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.m3
    public final void dismiss() {
        g gVar = this.f322483a;
        String str = gVar.C;
        j1.n().f345592b.s(521, gVar);
        j1.n().f345592b.s(239, gVar);
        j1.n().f345592b.s(412, gVar);
        di5.a aVar = gVar.f322506y;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
