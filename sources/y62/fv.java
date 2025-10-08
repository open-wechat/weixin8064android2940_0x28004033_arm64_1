package y62;

import android.content.Context;
import kotlin.coroutines.Continuation;
import wq4.mu1;

/* loaded from: classes.dex */
public final class fv extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f430672d;

    /* renamed from: e, reason: collision with root package name */
    public Object f430673e;

    /* renamed from: f, reason: collision with root package name */
    public int f430674f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f430675g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ iv f430676h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f430677i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f430678m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ mu1 f430679n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fv(Context context, iv ivVar, String str, kotlin.jvm.internal.h0 h0Var, mu1 mu1Var, Continuation continuation) {
        super(2, continuation);
        this.f430675g = context;
        this.f430676h = ivVar;
        this.f430677i = str;
        this.f430678m = h0Var;
        this.f430679n = mu1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new fv(this.f430675g, this.f430676h, this.f430677i, this.f430678m, this.f430679n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((fv) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0121  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.fv.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
