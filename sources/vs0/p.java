package vs0;

import com.tencent.mm.mj_template.sns.compose.widget.l7;

/* loaded from: classes12.dex */
public final class p extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l7 f385837d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f385838e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f385839f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(l7 l7Var, float f16, int i16) {
        super(2);
        this.f385837d = l7Var;
        this.f385838e = f16;
        this.f385839f = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f385839f | 1;
        k1.d(this.f385837d, this.f385838e, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}
