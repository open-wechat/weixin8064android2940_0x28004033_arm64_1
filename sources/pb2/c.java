package pb2;

import kotlin.jvm.internal.q;
import oh5.f0;
import y62.wk;

/* loaded from: classes3.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f326354d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(o oVar) {
        super(0);
        this.f326354d = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        wk wkVar = (wk) this.f326354d.controller(wk.class);
        if (wkVar != null) {
            wkVar.N3();
        }
        return f0.f319900a;
    }
}
