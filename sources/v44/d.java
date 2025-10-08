package v44;

import ht4.u0;
import oh5.f0;
import ph5.n0;

/* loaded from: classes9.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f378298d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u0 f378299e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(h hVar, u0 u0Var) {
        super(0);
        this.f378298d = hVar;
        this.f378299e = u0Var;
    }

    @Override // di5.a
    public Object invoke() {
        Object obj = this.f378299e.f264845d;
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.textstatus.model.storage.TextStatusStrangerContact");
        h hVar = this.f378298d;
        y44.a aVar = (y44.a) hVar.f378307f.get(((b64.r) obj).field_sessionId);
        int iA0 = n0.a0(hVar.f378306e, aVar);
        if (aVar != null) {
            aVar.y0();
        }
        hVar.notifyItemChanged(iA0);
        return f0.f319900a;
    }
}
