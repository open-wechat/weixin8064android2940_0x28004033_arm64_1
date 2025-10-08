package d74;

import com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerSurfaceView;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class r0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f208631d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ThumbPlayerSurfaceView f208632e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(ThumbPlayerSurfaceView thumbPlayerSurfaceView, Continuation continuation) {
        super(2, continuation);
        this.f208632e = thumbPlayerSurfaceView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r0(this.f208632e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0024 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:12:0x0025). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r6.f208631d
            r2 = 1
            if (r1 == 0) goto L16
            if (r1 != r2) goto Le
            kotlin.ResultKt.throwOnFailure(r7)
            r7 = r6
            goto L25
        Le:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L16:
            kotlin.ResultKt.throwOnFailure(r7)
            r7 = r6
        L1a:
            r7.f208631d = r2
            r3 = 500(0x1f4, double:2.47E-321)
            java.lang.Object r1 = kotlinx.coroutines.j1.b(r3, r7)
            if (r1 != r0) goto L25
            return r0
        L25:
            com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerSurfaceView r1 = r7.f208632e
            y64.c r3 = r1.f164581e
            if (r3 == 0) goto L3d
            y64.f0 r3 = (y64.f0) r3
            long r3 = r3.getCurrentPositionMs()
            r1.getProgressListener()
            d74.q0 r5 = new d74.q0
            r5.<init>(r3)
            r1.k(r5)
            goto L1a
        L3d:
            oh5.f0 r7 = oh5.f0.f319900a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: d74.r0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
