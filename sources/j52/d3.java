package j52;

import android.content.Context;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class d3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f276952d;

    /* renamed from: e, reason: collision with root package name */
    public Object f276953e;

    /* renamed from: f, reason: collision with root package name */
    public int f276954f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f276955g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f276956h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ s3 f276957i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f276958m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ di5.l f276959n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3(Context context, long j16, s3 s3Var, long j17, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f276955g = context;
        this.f276956h = j16;
        this.f276957i = s3Var;
        this.f276958m = j17;
        this.f276959n = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d3(this.f276955g, this.f276956h, this.f276957i, this.f276958m, this.f276959n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00af  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 205
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j52.d3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
