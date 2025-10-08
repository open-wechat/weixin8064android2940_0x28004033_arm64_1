package jr0;

import com.tencent.maas.camerafun.MJAuditCaptureSettings;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class v5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f282973d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f282974e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f282975f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z7 f282976g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ MJAuditCaptureSettings f282977h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f282978i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ di5.l f282979m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v5(int i16, boolean z16, z7 z7Var, MJAuditCaptureSettings mJAuditCaptureSettings, String str, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f282974e = i16;
        this.f282975f = z16;
        this.f282976g = z7Var;
        this.f282977h = mJAuditCaptureSettings;
        this.f282978i = str;
        this.f282979m = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v5(this.f282974e, this.f282975f, this.f282976g, this.f282977h, this.f282978i, this.f282979m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e0  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.IllegalStateException {
        /*
            Method dump skipped, instructions count: 232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.v5.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
