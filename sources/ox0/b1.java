package ox0;

import com.tencent.mm.openim.api.OpenIMKefuStartConversationRequest;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class b1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f322829d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c1 f322830e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ OpenIMKefuStartConversationRequest f322831f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(c1 c1Var, OpenIMKefuStartConversationRequest openIMKefuStartConversationRequest, Continuation continuation) {
        super(2, continuation);
        this.f322830e = c1Var;
        this.f322831f = openIMKefuStartConversationRequest;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b1(this.f322830e, this.f322831f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0069  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r10.f322829d
            r2 = 1
            ox0.c1 r3 = r10.f322830e
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            kotlin.ResultKt.throwOnFailure(r11)
            goto L3e
        Lf:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L17:
            kotlin.ResultKt.throwOnFailure(r11)
            com.tencent.mm.openim.api.OpenIMKefuStartConversationRequest r11 = r3.f322838c
            r1 = 0
            if (r11 == 0) goto L25
            boolean r11 = r11.f68088g
            if (r2 != r11) goto L25
            r11 = r2
            goto L26
        L25:
            r11 = r1
        L26:
            if (r11 == 0) goto L35
            oh5.l r11 = new oh5.l
            java.lang.Integer r0 = new java.lang.Integer
            r0.<init>(r1)
            java.lang.String r1 = ""
            r11.<init>(r0, r1)
            goto L40
        L35:
            r10.f322829d = r2
            java.lang.Object r11 = ox0.c1.a(r3, r10)
            if (r11 != r0) goto L3e
            return r0
        L3e:
            oh5.l r11 = (oh5.l) r11
        L40:
            java.lang.Object r0 = r11.f319907d
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            java.lang.Object r1 = r11.f319908e
            java.lang.Object r11 = r11.f319907d
            if (r0 != 0) goto L69
            android.os.ResultReceiver r4 = r3.k()
            long r5 = r3.l()
            r7 = 1
            java.lang.Number r11 = (java.lang.Number) r11
            int r8 = r11.intValue()
            r9 = r1
            java.lang.String r9 = (java.lang.String) r9
            ox0.w1.a(r4, r5, r7, r8, r9)
            com.tencent.mm.openim.api.OpenIMKefuStartConversationRequest r11 = r10.f322831f
            r3.e(r11)
            goto L8b
        L69:
            r0 = r11
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r2 = r1
            java.lang.String r2 = (java.lang.String) r2
            r3.g(r0, r2)
            android.os.ResultReceiver r4 = r3.k()
            long r5 = r3.l()
            r7 = 0
            java.lang.Number r11 = (java.lang.Number) r11
            int r8 = r11.intValue()
            r9 = r1
            java.lang.String r9 = (java.lang.String) r9
            ox0.w1.a(r4, r5, r7, r8, r9)
        L8b:
            oh5.f0 r11 = oh5.f0.f319900a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: ox0.b1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
