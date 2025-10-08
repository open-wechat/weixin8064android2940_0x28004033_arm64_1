package p23;

import com.tencent.mm.plugin.magicbrush.e4;

/* loaded from: classes8.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f323810d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f323811e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f323812f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f323813g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f323814h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int[] f323815i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ float[] f323816m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ float[] f323817n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(r0 r0Var, int i16, int i17, int i18, long j16, int[] iArr, float[] fArr, float[] fArr2) {
        super(0);
        this.f323810d = r0Var;
        this.f323811e = i16;
        this.f323812f = i17;
        this.f323813g = i18;
        this.f323814h = j16;
        this.f323815i = iArr;
        this.f323816m = fArr;
        this.f323817n = fArr2;
    }

    @Override // di5.a
    public Object invoke() {
        r0 r0Var = this.f323810d;
        String str = r0Var.f323899t;
        int i16 = this.f323811e;
        int i17 = this.f323812f;
        e4 e4Var = r0Var.f323900u;
        if (e4Var != null) {
            e4Var.le(r0Var.f323881b, i16, i17, this.f323813g, this.f323814h, this.f323815i, this.f323816m, this.f323817n);
        }
        return oh5.f0.f319900a;
    }
}
