package jp4;

import com.tencent.mm.storage.i8;
import oh5.f0;

/* loaded from: classes7.dex */
public final class u extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ v f281900d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(v vVar) {
        super(1);
        this.f281900d = vVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ct4.z state = (ct4.z) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        v vVar = this.f281900d;
        if (dVar != null && (dVar instanceof z)) {
            z zVar = (z) dVar;
            vVar.getClass();
            boolean z16 = zVar.f281908e;
            dm.g gVar = zVar.f281907d;
            com.tencent.mm.pluginsdk.model.app.d dVar2 = zVar.f281906c;
            i8 i8Var = zVar.f281905b;
            if (z16) {
                if ((gVar != null ? gVar.field_UploadHitCacheType : 0) > 0) {
                    vVar.a(new p(i8Var, dVar2, gVar));
                } else {
                    vVar.f281902e = true;
                    vVar.m(state);
                }
            } else {
                vVar.a(new p(i8Var, dVar2, gVar));
            }
        }
        ft4.d dVar3 = state.f233567d;
        if (dVar3 != null && (dVar3 instanceof a)) {
            vVar.getClass();
            vVar.f281901d = true;
            vVar.m(state);
        }
        return f0.f319900a;
    }
}
