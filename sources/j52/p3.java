package j52;

import android.content.Context;

/* loaded from: classes.dex */
public final class p3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s3 f277168d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f277169e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f277170f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f277171g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f277172h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p3(s3 s3Var, Context context, long j16, long j17, di5.l lVar) {
        super(1);
        this.f277168d = s3Var;
        this.f277169e = context;
        this.f277170f = j16;
        this.f277171g = j17;
        this.f277172h = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePersonalCente", "onReplayCancelCallBack triggered with isEnabled=" + zBooleanValue, null);
        if (zBooleanValue) {
            s3 s3Var = this.f277168d;
            Context context = this.f277169e;
            long j16 = this.f277170f;
            kotlinx.coroutines.l.d(us4.m.b(s3Var.getActivity()), null, null, new p2(context, j16, new o3(s3Var, context, j16, this.f277171g, this.f277172h), null), 3, null);
        }
        return oh5.f0.f319900a;
    }
}
