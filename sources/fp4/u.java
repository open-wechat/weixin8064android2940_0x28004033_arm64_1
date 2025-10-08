package fp4;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.pluginsdk.model.app.l5;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import ct4.x;
import ct4.z;
import hs.y;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import nt0.u6;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public final class u extends ug0.g {

    /* renamed from: f */
    public final oh5.g f232674f;

    /* renamed from: g */
    public final oh5.g f232675g;

    /* renamed from: h */
    public final oh5.g f232676h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(ug0.o service) {
        super(service);
        kotlin.jvm.internal.o.g(service, "service");
        this.f232674f = oh5.h.a(new t(service));
        this.f232675g = oh5.h.a(n.f232654d);
        this.f232676h = oh5.h.a(o.f232655d);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object I3(fp4.u r18, fp4.v r19, kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fp4.u.I3(fp4.u, fp4.v, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object J3(fp4.u r18, fp4.v r19, kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fp4.u.J3(fp4.u, fp4.v, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // ug0.g
    public void D3(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // ug0.g
    public void G3() {
    }

    public final void K3(String talker, long j16, boolean z16, u6 u6Var) {
        kotlin.jvm.internal.o.g(talker, "talker");
        m2.j("MicroMsg.SendFileMsgSecondFSC", "add file msg, " + j16 + ", realTimeUpload:" + z16, null);
        M3().add(new v(talker, j16, z16, false, u6Var, 8, null));
        L3();
    }

    public final void L3() {
        us4.i.d((LifecycleScope) ((oh5.n) this.f232674f).getValue(), null, new l(this, null), 1, null);
    }

    public final ConcurrentLinkedQueue M3() {
        return (ConcurrentLinkedQueue) ((oh5.n) this.f232676h).getValue();
    }

    public final boolean N3(long j16) {
        Object next;
        Iterator it = M3().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((v) next).f232678b == j16) {
                break;
            }
        }
        return next != null;
    }

    public final void O3(i8 i8Var, x xVar) {
        if (xVar.f206004a == -1) {
            z zVar = xVar.f206005b;
            zVar.getClass();
            Object obj = zVar.f().get("base_pipeline_error_code");
            if ((obj instanceof Integer ? ((Number) obj).intValue() : 0) == -1000) {
                m2.s("MicroMsg.SendFileMsgSecondFSC", "upload outTime, pause file: " + i8Var.getMsgId() + ' ' + i8Var.V0(), null);
                com.tencent.mm.pluginsdk.model.app.d dVarR0 = l5.aa().R0(i8Var.getMsgId(), i8Var.V0());
                if (dVarR0 != null) {
                    xv.x xVar2 = (xv.x) n0.c(xv.x.class);
                    String field_mediaId = dVarR0.field_mediaId;
                    kotlin.jvm.internal.o.f(field_mediaId, "field_mediaId");
                    ((wv.f) xVar2).fa(field_mediaId);
                    dVarR0.field_status = 105L;
                    l5.aa().update(dVarR0, new String[0]);
                    bv4.m mVarC = n0.c(y.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    y.sf((y) mVarC, i8Var, null, 100, false, 8, null);
                    ((u1) ((i3) j1.s(i3.class))).Ka().vb(i8Var.getMsgId(), i8Var, true);
                }
            }
        }
        if (xVar.f206004a == 0) {
            com.tencent.mm.ui.report.a.f196447a.a(new g73.a(i8Var.getMsgId(), i8Var.V0()), 3, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object P3(fp4.v r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof fp4.p
            if (r0 == 0) goto L13
            r0 = r6
            fp4.p r0 = (fp4.p) r0
            int r1 = r0.f232659g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f232659g = r1
            goto L18
        L13:
            fp4.p r0 = new fp4.p
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f232657e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f232659g
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r5 = r0.f232656d
            fp4.u r5 = (fp4.u) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L5c
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            kotlin.ResultKt.throwOnFailure(r6)
            java.util.concurrent.ConcurrentLinkedQueue r6 = r4.M3()
            fp4.q r2 = new fp4.q
            r2.<init>(r5)
            ah0.v.b0(r6, r2)
            oh5.g r6 = r4.f232675g
            oh5.n r6 = (oh5.n) r6
            java.lang.Object r6 = r6.getValue()
            us4.h r6 = (us4.h) r6
            java.lang.String r5 = r5.a()
            r0.f232656d = r4
            r0.f232659g = r3
            java.lang.Object r5 = r6.d(r5, r0)
            if (r5 != r1) goto L5b
            return r1
        L5b:
            r5 = r4
        L5c:
            r5.L3()
            oh5.f0 r5 = oh5.f0.f319900a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: fp4.u.P3(fp4.v, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
