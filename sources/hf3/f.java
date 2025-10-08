package hf3;

import bv4.n0;
import kotlin.jvm.internal.q;

/* loaded from: classes7.dex */
public final class f extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jf3.a f261264d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(jf3.a aVar) {
        super(0);
        this.f261264d = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        q70.l lVar = (q70.l) n0.c(q70.l.class);
        jf3.a aVar = this.f261264d;
        return ((if3.k) lVar).Fa(aVar.getMsgId(), aVar.F0(), 1);
    }
}
