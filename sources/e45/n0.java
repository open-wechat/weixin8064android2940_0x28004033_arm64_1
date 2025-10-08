package e45;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.coroutines.SequenceLifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.wework.api.IWWAPI;

/* loaded from: classes7.dex */
public final class n0 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final SequenceLifecycleScope f218546d;

    /* renamed from: e, reason: collision with root package name */
    public c4 f218547e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f218546d = new SequenceLifecycleScope("ForwardNoteToWeWorkUIC", activity);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object I3(java.lang.String r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof e45.d0
            if (r0 == 0) goto L13
            r0 = r8
            e45.d0 r0 = (e45.d0) r0
            int r1 = r0.f218516g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f218516g = r1
            goto L18
        L13:
            e45.d0 r0 = new e45.d0
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f218514e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f218516g
            r3 = 0
            java.lang.String r4 = "MicroMsg.ForwardNoteToWeWorkUIC"
            r5 = 1
            if (r2 == 0) goto L36
            if (r2 != r5) goto L2e
            java.lang.Object r7 = r0.f218513d
            e45.n0 r7 = (e45.n0) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L74
        L2e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L36:
            kotlin.ResultKt.throwOnFailure(r8)
            boolean r8 = wk5.n0.K(r7)
            r8 = r8 ^ r5
            if (r8 == 0) goto L90
            c80.b r8 = new c80.b
            r8.<init>()
            java.lang.String r2 = "<set-?>"
            kotlin.jvm.internal.o.g(r7, r2)
            r8.f20637e = r7
            java.lang.Class<a80.k> r7 = a80.k.class
            bv4.m r2 = bv4.n0.c(r7)
            a80.k r2 = (a80.k) r2
            mh3.z r2 = (mh3.z) r2
            r2.getClass()
            oh3.g0 r2 = new oh3.g0
            r2.<init>()
            r8.f20639g = r2
            bv4.m r7 = bv4.n0.c(r7)
            a80.k r7 = (a80.k) r7
            r0.f218513d = r6
            r0.f218516g = r5
            mh3.z r7 = (mh3.z) r7
            java.lang.Object r8 = r7.Pa(r8, r0)
            if (r8 != r1) goto L73
            return r1
        L73:
            r7 = r6
        L74:
            c80.c r8 = (c80.c) r8
            c80.d r0 = r8.f20642a
            c80.d r1 = c80.d.f20644d
            if (r0 != r1) goto L8c
            java.lang.String r7 = r8.f20643b     // Catch: java.lang.Exception -> L7f
            return r7
        L7f:
            r8 = move-exception
            r7.K3()
            r7 = 0
            java.lang.Object[] r7 = new java.lang.Object[r7]
            java.lang.String r0 = "record_attach_upload_xml"
            com.tencent.mm.sdk.platformtools.m2.n(r4, r8, r0, r7)
            goto L95
        L8c:
            r7.K3()
            goto L95
        L90:
            java.lang.String r7 = "dealUpload: xml is blank"
            com.tencent.mm.sdk.platformtools.m2.s(r4, r7, r3)
        L95:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: e45.n0.I3(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void J3(String xml, long j16, String str, boolean z16, IWWAPI.WWAppType wwAppType) {
        kotlin.jvm.internal.o.g(xml, "xml");
        kotlin.jvm.internal.o.g(wwAppType, "wwAppType");
        StringBuilder sb6 = new StringBuilder("dealUploadAndForward() called with: xml = ");
        sb6.append(!wk5.n0.K(xml));
        sb6.append(", originMsgId = ");
        sb6.append(j16);
        sb6.append(", isFromFav = ");
        sb6.append(z16);
        sb6.append(", wwAppType = ");
        sb6.append(wwAppType);
        m2.j("MicroMsg.ForwardNoteToWeWorkUIC", sb6.toString(), null);
        if (!(!wk5.n0.K(xml))) {
            m2.s("MicroMsg.ForwardNoteToWeWorkUIC", "dealUploadAndForward: xml is blank", null);
        } else {
            us4.i.d(this.f218546d, null, new h0(xml, z16, j16, str, this, wwAppType, null), 1, null);
        }
    }

    public final void K3() {
        s65.a1.f(new m0(this));
    }
}
