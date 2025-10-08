package qb3;

import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class g extends q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ h f335206d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar) {
        super(1);
        this.f335206d = hVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return (pb3.d) this.f335206d.f335207d.get(((Number) obj).intValue());
    }
}
