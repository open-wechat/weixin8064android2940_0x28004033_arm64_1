package xq0;

import com.tencent.maas.camerafun.MJAuditCaptureSettings;
import com.tencent.maas.instamovie.MJRecordingSettings;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class t0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f426722d;

    /* renamed from: e, reason: collision with root package name */
    public Object f426723e;

    /* renamed from: f, reason: collision with root package name */
    public Object f426724f;

    /* renamed from: g, reason: collision with root package name */
    public Object f426725g;

    /* renamed from: h, reason: collision with root package name */
    public Object f426726h;

    /* renamed from: i, reason: collision with root package name */
    public int f426727i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ e1 f426728m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ di5.l f426729n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f426730o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f426731p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ MJRecordingSettings f426732q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ MJAuditCaptureSettings f426733r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(e1 e1Var, di5.l lVar, String str, String str2, MJRecordingSettings mJRecordingSettings, MJAuditCaptureSettings mJAuditCaptureSettings, Continuation continuation) {
        super(2, continuation);
        this.f426728m = e1Var;
        this.f426729n = lVar;
        this.f426730o = str;
        this.f426731p = str2;
        this.f426732q = mJRecordingSettings;
        this.f426733r = mJAuditCaptureSettings;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t0(this.f426728m, this.f426729n, this.f426730o, this.f426731p, this.f426732q, this.f426733r, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f426727i;
        e1 e1Var = this.f426728m;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.f426730o;
            String str2 = this.f426731p;
            MJRecordingSettings mJRecordingSettings = this.f426732q;
            MJAuditCaptureSettings mJAuditCaptureSettings = this.f426733r;
            this.f426722d = e1Var;
            this.f426723e = str;
            this.f426724f = str2;
            this.f426725g = mJRecordingSettings;
            this.f426726h = mJAuditCaptureSettings;
            this.f426727i = 1;
            th5.n nVar = new th5.n(uh5.f.b(this));
            e1Var.f426316a.i0(str, str2, mJRecordingSettings, mJAuditCaptureSettings, new s0(nVar));
            obj = nVar.a();
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        e1Var.f(zBooleanValue ? d0.f426288q : d0.f426278d);
        e1Var.f426323h = true;
        this.f426729n.invoke(Boolean.valueOf(zBooleanValue));
        return oh5.f0.f319900a;
    }
}
