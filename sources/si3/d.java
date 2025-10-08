package si3;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes12.dex */
public final class d extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ n0 f356535d;

    /* renamed from: e */
    public final /* synthetic */ int f356536e;

    /* renamed from: f */
    public final /* synthetic */ int f356537f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(n0 n0Var, int i16, int i17, Continuation continuation) {
        super(2, continuation);
        this.f356535d = n0Var;
        this.f356536e = i16;
        this.f356537f = i17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f356535d, this.f356536e, this.f356537f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d dVar = (d) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        dVar.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x002b  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            uh5.a r0 = uh5.a.f373049d
            kotlin.ResultKt.throwOnFailure(r7)
            si3.n0 r7 = r6.f356535d
            android.media.ImageReader r0 = r7.f356602p
            int r1 = r6.f356537f
            int r2 = r6.f356536e
            r3 = 1
            if (r0 == 0) goto L2b
            r4 = 0
            if (r0 == 0) goto L1b
            int r0 = r0.getWidth()
            if (r0 != r2) goto L1b
            r0 = r3
            goto L1c
        L1b:
            r0 = r4
        L1c:
            if (r0 == 0) goto L2b
            android.media.ImageReader r0 = r7.f356602p
            if (r0 == 0) goto L29
            int r0 = r0.getHeight()
            if (r0 != r1) goto L29
            r4 = r3
        L29:
            if (r4 != 0) goto L6b
        L2b:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r4 = "create imageReader:["
            r0.<init>(r4)
            r0.append(r2)
            java.lang.String r4 = ", "
            r0.append(r4)
            r0.append(r1)
            r4 = 93
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            r4 = 0
            java.lang.String r5 = "MicroMsg.ProfessionalTemplateCorePlugin"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r0, r4)
            android.media.ImageReader r0 = r7.f356602p
            if (r0 == 0) goto L53
            r0.close()
        L53:
            android.media.ImageReader r0 = android.media.ImageReader.newInstance(r2, r1, r3, r3)
            r7.f356602p = r0
            android.media.ImageReader r0 = r7.f356602p
            if (r0 == 0) goto L6b
            android.os.Handler r1 = new android.os.Handler
            android.os.HandlerThread r2 = r7.f356603q
            android.os.Looper r2 = r2.getLooper()
            r1.<init>(r2)
            r0.setOnImageAvailableListener(r7, r1)
        L6b:
            oh5.f0 r7 = oh5.f0.f319900a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: si3.d.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
