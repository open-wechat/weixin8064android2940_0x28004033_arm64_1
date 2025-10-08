package fm0;

import com.tencent.mm.media.camera.view.control.CameraFocusAndMeteringView;
import di5.p;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class f extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f231628d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CameraFocusAndMeteringView f231629e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f231630f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f231631g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(CameraFocusAndMeteringView cameraFocusAndMeteringView, float f16, float f17, Continuation continuation) {
        super(2, continuation);
        this.f231629e = cameraFocusAndMeteringView;
        this.f231630f = f16;
        this.f231631g = f17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f231629e, this.f231630f, this.f231631g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004e A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r9.f231628d
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            kotlin.ResultKt.throwOnFailure(r10)
            goto L4f
        L10:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L18:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L30
        L1c:
            kotlin.ResultKt.throwOnFailure(r10)
            com.tencent.mm.media.camera.view.control.CameraFocusAndMeteringView r10 = r9.f231629e
            fm0.a r10 = r10.f64887u
            if (r10 == 0) goto L33
            r9.f231628d = r3
            com.tencent.mm.media.camera.view.CameraKitView r10 = (com.tencent.mm.media.camera.view.CameraKitView) r10
            java.lang.Object r10 = r10.j(r9)
            if (r10 != r0) goto L30
            return r0
        L30:
            oh5.l r10 = (oh5.l) r10
            goto L34
        L33:
            r10 = 0
        L34:
            r4 = r10
            kotlinx.coroutines.o0 r10 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r10 = kotlinx.coroutines.internal.b0.f293133a
            fm0.e r1 = new fm0.e
            com.tencent.mm.media.camera.view.control.CameraFocusAndMeteringView r5 = r9.f231629e
            float r6 = r9.f231630f
            float r7 = r9.f231631g
            r8 = 0
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8)
            r9.f231628d = r2
            java.lang.Object r10 = kotlinx.coroutines.l.g(r10, r1, r9)
            if (r10 != r0) goto L4f
            return r0
        L4f:
            oh5.f0 r10 = oh5.f0.f319900a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: fm0.f.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
