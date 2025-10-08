package hs0;

import di5.p;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes12.dex */
public final class c extends q implements p {

    /* renamed from: d */
    public final /* synthetic */ float f264661d;

    /* renamed from: e */
    public final /* synthetic */ long f264662e;

    /* renamed from: f */
    public final /* synthetic */ p f264663f;

    /* renamed from: g */
    public final /* synthetic */ int f264664g;

    /* renamed from: h */
    public final /* synthetic */ int f264665h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(float f16, long j16, p pVar, int i16, int i17) {
        super(2);
        this.f264661d = f16;
        this.f264662e = j16;
        this.f264663f = pVar;
        this.f264664g = i16;
        this.f264665h = i17;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        d.a(this.f264661d, this.f264662e, this.f264663f, (j1.o) obj, this.f264664g | 1, this.f264665h);
        return f0.f319900a;
    }
}
