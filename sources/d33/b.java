package d33;

import l23.x;
import xp4.m3;

/* loaded from: classes.dex */
public final class b implements m3 {

    /* renamed from: a */
    public final /* synthetic */ c f207787a;

    public b(c cVar) {
        this.f207787a = cVar;
    }

    @Override // xp4.m3
    public final void a(int i16) {
        c cVar = this.f207787a;
        if (i16 == -2) {
            cVar.r().invoke(cVar.h(3, "added"));
            return;
        }
        if (i16 == 0) {
            cVar.r().invoke(cVar.i(x.f295368b));
        } else if (i16 != 1) {
            cVar.r().invoke(cVar.h(2, "fail"));
        } else {
            cVar.r().invoke(cVar.k());
        }
    }
}
