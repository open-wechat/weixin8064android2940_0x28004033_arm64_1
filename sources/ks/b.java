package ks;

import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import rg0.j1;

/* loaded from: classes7.dex */
public final class b extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ c f293818d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar) {
        super(0);
        this.f293818d = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        ((a) this.f293818d).getClass();
        String strJ = j1.b().j();
        o.f(strJ, "getUinString(...)");
        return vj0.b.i0(strJ.concat("_AppMsgUploadFSC"));
    }
}
