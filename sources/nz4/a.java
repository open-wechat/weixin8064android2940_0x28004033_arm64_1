package nz4;

import android.os.Looper;
import com.tencent.mm.pluginsdk.model.app.l5;
import r53.i3;

/* loaded from: classes13.dex */
public final class a extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ b f315627d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar) {
        super(1);
        this.f315627d = bVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        jy4.e state = (jy4.e) obj;
        kotlin.jvm.internal.o.g(state, "state");
        jy4.i iVar = (jy4.i) state.a(jy4.i.class);
        b bVar = this.f315627d;
        if (iVar != null) {
            bVar.K3(iVar.f284753b);
        }
        if (((jy4.h) state.a(jy4.h.class)) != null) {
            bVar.getClass();
            l5.aa().add(bVar);
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().s0(bVar, Looper.getMainLooper());
        }
        return oh5.f0.f319900a;
    }
}
