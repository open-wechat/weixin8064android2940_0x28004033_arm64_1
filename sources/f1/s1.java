package f1;

import java.util.List;

/* loaded from: classes12.dex */
public final class s1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ w2.d f225301d;

    /* renamed from: e */
    public final /* synthetic */ List f225302e;

    /* renamed from: f */
    public final /* synthetic */ int f225303f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(w2.d dVar, List list, int i16) {
        super(2);
        this.f225301d = dVar;
        this.f225302e = list;
        this.f225303f = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f225303f | 1;
        t1.a(this.f225301d, this.f225302e, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}
