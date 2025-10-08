package dj4;

import com.tencent.mm.sdk.platformtools.f8;

/* loaded from: classes13.dex */
public class y extends f8 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f212031h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ float[] f212032i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f212033j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ c0 f212034k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(c0 c0Var, long j16, Boolean bool, int i16, float[] fArr, int i17) {
        super(j16, bool);
        this.f212034k = c0Var;
        this.f212031h = i16;
        this.f212032i = fArr;
        this.f212033j = i17;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        return Boolean.valueOf(this.f212034k.f(this.f212031h, this.f212032i, this.f212033j));
    }
}
