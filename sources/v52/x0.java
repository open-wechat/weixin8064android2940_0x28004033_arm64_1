package v52;

import android.content.Context;
import android.content.Intent;
import kotlin.coroutines.Continuation;
import wq4.zg0;
import wq4.zx3;

/* loaded from: classes9.dex */
public final class x0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f378709d;

    /* renamed from: e, reason: collision with root package name */
    public Object f378710e;

    /* renamed from: f, reason: collision with root package name */
    public Object f378711f;

    /* renamed from: g, reason: collision with root package name */
    public Object f378712g;

    /* renamed from: h, reason: collision with root package name */
    public Object f378713h;

    /* renamed from: i, reason: collision with root package name */
    public int f378714i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Intent f378715m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ zx3 f378716n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f378717o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Context f378718p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ f1 f378719q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ zb5.d0 f378720r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ zg0 f378721s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(Intent intent, zx3 zx3Var, boolean z16, Context context, f1 f1Var, zb5.d0 d0Var, zg0 zg0Var, Continuation continuation) {
        super(2, continuation);
        this.f378715m = intent;
        this.f378716n = zx3Var;
        this.f378717o = z16;
        this.f378718p = context;
        this.f378719q = f1Var;
        this.f378720r = d0Var;
        this.f378721s = zg0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x0(this.f378715m, this.f378716n, this.f378717o, this.f378718p, this.f378719q, this.f378720r, this.f378721s, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b0 A[Catch: Exception -> 0x00e9, TryCatch #0 {Exception -> 0x00e9, blocks: (B:29:0x00a5, B:31:0x00b0, B:39:0x00de, B:44:0x00eb, B:45:0x00f6), top: B:85:0x00a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00eb A[Catch: Exception -> 0x00e9, TryCatch #0 {Exception -> 0x00e9, blocks: (B:29:0x00a5, B:31:0x00b0, B:39:0x00de, B:44:0x00eb, B:45:0x00f6), top: B:85:0x00a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0203  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r32) {
        /*
            Method dump skipped, instructions count: 578
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v52.x0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
