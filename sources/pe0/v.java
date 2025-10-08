package pe0;

import com.tencent.mm.sdk.platformtools.f4;
import rd5.t0;

/* loaded from: classes7.dex */
public final class v extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f326738d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(w wVar) {
        super(1);
        this.f326738d = wVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ct4.z state = (ct4.z) obj;
        kotlin.jvm.internal.o.g(state, "state");
        w wVar = this.f326738d;
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof s)) {
            u uVar = new u((s) dVar, state, wVar);
            if (state.e("Common_MakeSureUIThread", false)) {
                f4.f182064b.f182065a.d(uVar);
            } else {
                ((t0) t0.f344539d).B(uVar);
            }
        }
        return oh5.f0.f319900a;
    }
}
