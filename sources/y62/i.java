package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f430867d;

    /* renamed from: e, reason: collision with root package name */
    public int f430868e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k f430869f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(k kVar, Continuation continuation) {
        super(2, continuation);
        this.f430869f = kVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f430869f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002a -> B:12:0x002d). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r10.f430868e
            r2 = 1
            if (r1 == 0) goto L1a
            if (r1 != r2) goto L12
            java.lang.Object r1 = r10.f430867d
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            kotlin.ResultKt.throwOnFailure(r11)
            r11 = r10
            goto L2d
        L12:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L1a:
            kotlin.ResultKt.throwOnFailure(r11)
            r11 = 0
            r1 = r11
            r11 = r10
        L20:
            r11.f430867d = r1
            r11.f430868e = r2
            r3 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r3 = kotlinx.coroutines.j1.b(r3, r11)
            if (r3 != r0) goto L2d
            return r0
        L2d:
            fi0.h r3 = fi0.s.f229505b
            r4 = 0
            if (r3 == 0) goto L34
            r3 = r2
            goto L35
        L34:
            r3 = r4
        L35:
            if (r1 == 0) goto L7c
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r3)
            boolean r1 = kotlin.jvm.internal.o.b(r1, r5)
            if (r1 != 0) goto L7c
            java.lang.String r1 = "toString(...)"
            java.lang.String r5 = ""
            java.lang.String r6 = "message"
            java.lang.String r7 = "error_code"
            y62.k r8 = r11.f430869f
            if (r3 == 0) goto L65
            org.json.JSONObject r9 = new org.json.JSONObject
            r9.<init>()
            r9.put(r7, r4)
            r9.put(r6, r5)
            java.lang.String r4 = r9.toString()
            kotlin.jvm.internal.o.f(r4, r1)
            java.lang.String r1 = "recoverRecord"
            r8.O3(r1, r4)
            goto L7c
        L65:
            org.json.JSONObject r9 = new org.json.JSONObject
            r9.<init>()
            r9.put(r7, r4)
            r9.put(r6, r5)
            java.lang.String r4 = r9.toString()
            kotlin.jvm.internal.o.f(r4, r1)
            java.lang.String r1 = "pauseRecord"
            r8.O3(r1, r4)
        L7c:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r3)
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.i.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
