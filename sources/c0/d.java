package c0;

import di5.p;
import j1.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes12.dex */
public final class d extends q implements p {

    /* renamed from: d */
    public final /* synthetic */ boolean f18925d;

    /* renamed from: e */
    public final /* synthetic */ di5.a f18926e;

    /* renamed from: f */
    public final /* synthetic */ int f18927f;

    /* renamed from: g */
    public final /* synthetic */ int f18928g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(boolean z16, di5.a aVar, int i16, int i17) {
        super(2);
        this.f18925d = z16;
        this.f18926e = aVar;
        this.f18927f = i16;
        this.f18928g = i17;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f18927f | 1;
        f.a(this.f18925d, this.f18926e, (o) obj, i16, this.f18928g);
        return f0.f319900a;
    }
}
