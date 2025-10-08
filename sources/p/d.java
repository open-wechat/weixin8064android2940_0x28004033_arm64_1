package p;

import ka2.w;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.k;
import oh5.f0;
import zd2.v0;

/* loaded from: classes15.dex */
public final class d implements k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f323550d;

    public d(w wVar) {
        this.f323550d = wVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        w wVar = this.f323550d;
        v0 v0Var = (v0) wVar.P0(v0.class);
        if (!v0Var.Q4() && v0Var.Y3()) {
            wVar.z1(wVar.f287995r, true);
        }
        return f0.f319900a;
    }
}
