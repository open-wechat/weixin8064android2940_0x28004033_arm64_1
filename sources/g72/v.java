package g72;

import kotlinx.coroutines.flow.g3;
import y45.u1;

/* loaded from: classes9.dex */
public final class v implements u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f236574a;

    public v(w wVar) {
        this.f236574a = wVar;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) {
        w wVar = this.f236574a;
        ((ae2.e) wVar.H.a(ae2.e.class)).f2604o = !z16;
        ((g3) ((ae2.e) wVar.H.a(ae2.e.class)).f2603n).i(Boolean.valueOf(z16));
    }
}
