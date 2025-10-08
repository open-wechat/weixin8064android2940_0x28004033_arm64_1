package hu4;

import di5.p;
import j1.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes12.dex */
public final class g extends q implements p {

    /* renamed from: d */
    public final /* synthetic */ p f265254d;

    /* renamed from: e */
    public final /* synthetic */ int f265255e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(p pVar, int i16) {
        super(2);
        this.f265254d = pVar;
        this.f265255e = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f265255e | 1;
        h.a(this.f265254d, (o) obj, i16);
        return f0.f319900a;
    }
}
