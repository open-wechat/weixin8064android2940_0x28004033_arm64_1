package j1;

import java.util.Arrays;

/* loaded from: classes12.dex */
public final class m1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h3[] f275709d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.p f275710e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f275711f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(h3[] h3VarArr, di5.p pVar, int i16) {
        super(2);
        this.f275709d = h3VarArr;
        this.f275710e = pVar;
        this.f275711f = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        h3[] h3VarArr = this.f275709d;
        h3[] h3VarArr2 = (h3[]) Arrays.copyOf(h3VarArr, h3VarArr.length);
        int i16 = this.f275711f | 1;
        n1.a(h3VarArr2, this.f275710e, (o) obj, i16);
        return oh5.f0.f319900a;
    }
}
