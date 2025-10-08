package bc3;

import f60.b0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f14169d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar) {
        super(1);
        this.f14169d = mVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String string;
        b0 state = (b0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        m mVar = this.f14169d;
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof g60.k)) {
            g60.k kVar = (g60.k) dVar;
            int i16 = kVar.f236177c;
            int i17 = kVar.f236178d;
            com.tencent.mm.protobuf.g gVar = kVar.f236176b;
            if (gVar == null || (string = gVar.toString()) == null) {
                string = "";
            }
            mVar.I3(4, i16, i17, false, string);
        }
        m mVar2 = this.f14169d;
        ft4.d dVar2 = state.f233567d;
        if (dVar2 != null && (dVar2 instanceof g60.j)) {
            mVar2.I3(4, 1005, 3, true, null);
        }
        m mVar3 = this.f14169d;
        ft4.d dVar3 = state.f233567d;
        if (dVar3 != null && (dVar3 instanceof g60.m)) {
            mVar3.I3(4, ((g60.m) dVar3).f236179b, 3, true, null);
        }
        m mVar4 = this.f14169d;
        ft4.d dVar4 = state.f233567d;
        if (dVar4 != null && (dVar4 instanceof g60.l)) {
            mVar4.I3(4, 1008, 7, true, null);
        }
        return f0.f319900a;
    }
}
