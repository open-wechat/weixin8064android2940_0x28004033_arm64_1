package ol2;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f320508d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f320509e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r f320510f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(r rVar, Continuation continuation) {
        super(2, continuation);
        this.f320510f = rVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        p pVar = new p(this.f320510f, continuation);
        pVar.f320509e = obj;
        return pVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0083 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[LOOP:0: B:10:0x0022->B:29:?, LOOP_END, SYNTHETIC] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r8.f320508d
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            java.lang.Object r1 = r8.f320509e
            kotlinx.coroutines.x0 r1 = (kotlinx.coroutines.x0) r1
            kotlin.ResultKt.throwOnFailure(r9)
            goto L21
        L11:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L19:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Object r9 = r8.f320509e
            kotlinx.coroutines.x0 r9 = (kotlinx.coroutines.x0) r9
            r1 = r9
        L21:
            r9 = r8
        L22:
            boolean r3 = kotlinx.coroutines.y0.h(r1)
            if (r3 == 0) goto L84
            ol2.r r3 = r9.f320510f
            r3.getClass()
            r4 = 0
            android.content.Context r5 = com.tencent.mm.sdk.platformtools.a3.f181960a     // Catch: java.lang.Throwable -> L4d
            android.content.IntentFilter r6 = new android.content.IntentFilter     // Catch: java.lang.Throwable -> L4d
            java.lang.String r7 = "android.intent.action.BATTERY_CHANGED"
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L4d
            android.content.Intent r5 = r5.registerReceiver(r4, r6)     // Catch: java.lang.Throwable -> L4d
            if (r5 != 0) goto L40
            r3.f320516d = r2     // Catch: java.lang.Throwable -> L4d
            goto L4d
        L40:
            java.lang.String r6 = "temperature"
            r7 = 0
            int r5 = r5.getIntExtra(r6, r7)     // Catch: java.lang.Throwable -> L4d
            float r5 = (float) r5
            r6 = 1092616192(0x41200000, float:10.0)
            float r5 = r5 / r6
            goto L4e
        L4d:
            r5 = 0
        L4e:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "collect temperature hasBadCase="
            r6.<init>(r7)
            boolean r7 = r3.f320516d
            r6.append(r7)
            java.lang.String r7 = " temperature="
            r6.append(r7)
            r6.append(r5)
            java.lang.String r6 = r6.toString()
            java.lang.String r7 = "TemperatureCollector"
            com.tencent.mm.sdk.platformtools.m2.j(r7, r6, r4)
            java.util.List r3 = r3.f320515c
            java.lang.Float r4 = new java.lang.Float
            r4.<init>(r5)
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            r3.add(r4)
            r9.f320509e = r1
            r9.f320508d = r2
            r3 = 30000(0x7530, double:1.4822E-319)
            java.lang.Object r3 = kotlinx.coroutines.j1.b(r3, r9)
            if (r3 != r0) goto L22
            return r0
        L84:
            oh5.f0 r9 = oh5.f0.f319900a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: ol2.p.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
