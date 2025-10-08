package be3;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes13.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f14797d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y f14798e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(y yVar, Continuation continuation) {
        super(2, continuation);
        this.f14798e = yVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t(this.f14798e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0045  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r5.f14797d
            r2 = 1
            r3 = 0
            be3.y r4 = r5.f14798e
            if (r1 == 0) goto L18
            if (r1 != r2) goto L10
            kotlin.ResultKt.throwOnFailure(r6)
            goto L2b
        L10:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L18:
            kotlin.ResultKt.throwOnFailure(r6)
            r4.E3()
            com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitRecordViewLayout r6 = r4.f14807g
            if (r6 == 0) goto L2e
            r5.f14797d = r2
            java.lang.Object r6 = r6.j(r5)
            if (r6 != r0) goto L2b
            return r0
        L2b:
            oh5.l r6 = (oh5.l) r6
            goto L2f
        L2e:
            r6 = r3
        L2f:
            if (r6 == 0) goto L36
            java.lang.Object r0 = r6.f319907d
            java.lang.Integer r0 = (java.lang.Integer) r0
            goto L37
        L36:
            r0 = r3
        L37:
            if (r0 != 0) goto L3a
            goto L45
        L3a:
            int r1 = r0.intValue()
            if (r1 != 0) goto L45
            java.lang.Object r6 = r6.f319908e
            java.lang.String r6 = (java.lang.String) r6
            goto L47
        L45:
            java.lang.String r6 = ""
        L47:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "record video ret:"
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = ", video source:"
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "MicroMsg.PalmPrintCameraSettingUIC"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r3)
            r0 = 2
            java.lang.String r1 = "CANCEL_PALM_TIME_EXPIRED_PROCESS"
            r4.D3(r0, r1, r6)
            oh5.f0 r6 = oh5.f0.f319900a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: be3.t.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
