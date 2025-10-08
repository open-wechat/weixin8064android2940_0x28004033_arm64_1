package j52;

import android.content.Context;
import com.tencent.mm.plugin.finder.live.widget.st;

/* loaded from: classes.dex */
public final class v2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s3 f277269d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f277270e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f277271f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f277272g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f277273h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2(s3 s3Var, Context context, long j16, long j17, di5.l lVar) {
        super(0);
        this.f277269d = s3Var;
        this.f277270e = context;
        this.f277271f = j16;
        this.f277272g = j17;
        this.f277273h = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f277270e;
        long j16 = this.f277271f;
        long j17 = this.f277272g;
        di5.l lVar = this.f277273h;
        s3 s3Var = this.f277269d;
        s3Var.getClass();
        s3Var.f277225n = new st(context, new p3(s3Var, context, j16, j17, lVar));
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePersonalCente", "showReplayCancelWidget", null);
        st stVar = s3Var.f277225n;
        if (stVar != null) {
            stVar.u();
        }
        return oh5.f0.f319900a;
    }
}
