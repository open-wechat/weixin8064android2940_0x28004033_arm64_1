package j52;

import android.content.Context;

/* loaded from: classes.dex */
public final class r3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s3 f277204d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f277205e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f277206f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f277207g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f277208h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f277209i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f277210m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r3(s3 s3Var, Context context, long j16, long j17, boolean z16, boolean z17, boolean z18) {
        super(1);
        this.f277204d = s3Var;
        this.f277205e = context;
        this.f277206f = j16;
        this.f277207g = j17;
        this.f277208h = z16;
        this.f277209i = z17;
        this.f277210m = z18;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLivePersonalCente", "set auto replay gen", null);
            s3 s3Var = this.f277204d;
            Context context = this.f277205e;
            s3.D3(s3Var, context, this.f277206f, this.f277207g, this.f277208h, this.f277209i, this.f277210m, true, new q3(s3Var, context));
        }
        return oh5.f0.f319900a;
    }
}
