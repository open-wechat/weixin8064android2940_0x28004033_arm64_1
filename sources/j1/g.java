package j1;

import java.util.List;

/* loaded from: classes12.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ h f275611d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.h0 f275612e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, kotlin.jvm.internal.h0 h0Var) {
        super(1);
        this.f275611d = hVar;
        this.f275612e = h0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        h hVar = this.f275611d;
        Object obj2 = hVar.f275619e;
        kotlin.jvm.internal.h0 h0Var = this.f275612e;
        synchronized (obj2) {
            List list = hVar.f275621g;
            Object obj3 = h0Var.f292782d;
            if (obj3 == null) {
                kotlin.jvm.internal.o.o("awaiter");
                throw null;
            }
            list.remove((f) obj3);
        }
        return oh5.f0.f319900a;
    }
}
