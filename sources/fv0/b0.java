package fv0;

import com.tencent.mm.autogen.events.SendMsgFailEvent;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.i8;
import java.util.List;
import r53.i3;
import rg0.j1;
import uv.j0;

@cv4.b
/* loaded from: classes7.dex */
public final class b0 extends ug0.o implements j0 {

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f233760m = oh5.h.a(new x(this));

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f233761n = oh5.h.a(new w(this));

    /* renamed from: o, reason: collision with root package name */
    public boolean f233762o;

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object Ca(fv0.b0 r9, kotlin.coroutines.Continuation r10) {
        /*
            r9.getClass()
            boolean r0 = r10 instanceof fv0.z
            if (r0 == 0) goto L16
            r0 = r10
            fv0.z r0 = (fv0.z) r0
            int r1 = r0.f233805g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f233805g = r1
            goto L1b
        L16:
            fv0.z r0 = new fv0.z
            r0.<init>(r9, r10)
        L1b:
            java.lang.Object r10 = r0.f233803e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f233805g
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 0
            r5 = 1
            r6 = 0
            java.lang.String r7 = "MicroMsg.SendMsgService"
            if (r2 == 0) goto L3c
            if (r2 != r5) goto L34
            java.lang.Object r9 = r0.f233802d
            fv0.b0 r9 = (fv0.b0) r9
            kotlin.ResultKt.throwOnFailure(r10)
            goto La4
        L34:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3c:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.String r10 = "startSendLooper() called"
            com.tencent.mm.sdk.platformtools.m2.j(r7, r10, r4)
            boolean r10 = r9.f233762o
            if (r10 == 0) goto L50
            java.lang.String r9 = "startSendLooper but isSending"
            com.tencent.mm.sdk.platformtools.m2.j(r7, r9, r4)
            goto Lb2
        L50:
            r9.f233762o = r5
            fv0.s r10 = new fv0.s
            r10.<init>(r6, r5, r4)
        L57:
            boolean r2 = r10 instanceof fv0.s
            if (r2 == 0) goto La7
            fv0.s r10 = (fv0.s) r10
            int r10 = r10.f233777a
            r0.f233802d = r9
            r0.f233805g = r5
            r9.getClass()
            java.lang.String r2 = "_ppcmsg startSendMsg"
            com.tencent.mm.sdk.platformtools.m2.j(r7, r2, r4)
            java.lang.Class<r53.i3> r2 = r53.i3.class
            wg0.a r2 = rg0.j1.s(r2)
            r53.i3 r2 = (r53.i3) r2
            com.tencent.mm.plugin.messenger.foundation.u1 r2 = (com.tencent.mm.plugin.messenger.foundation.u1) r2
            com.tencent.mm.storage.k8 r2 = r2.Ka()
            java.util.List r10 = r2.e7(r10)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r8 = "startSendMsg with lastSendingList, size="
            r2.<init>(r8)
            int r8 = r10.size()
            r2.append(r8)
            java.lang.String r2 = r2.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r7, r2, r4)
            boolean r2 = r10.isEmpty()
            if (r2 == 0) goto L9c
            fv0.t r10 = fv0.t.f233778a
            goto La0
        L9c:
            java.lang.Object r10 = r9.Fa(r10, r0)
        La0:
            if (r10 != r1) goto La4
            r3 = r1
            goto Lb2
        La4:
            fv0.u r10 = (fv0.u) r10
            goto L57
        La7:
            boolean r2 = r10 instanceof fv0.t
            if (r2 == 0) goto L57
            java.lang.String r10 = "SendLooper stop"
            com.tencent.mm.sdk.platformtools.m2.j(r7, r10, r4)
            r9.f233762o = r6
        Lb2:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: fv0.b0.Ca(fv0.b0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x0399 -> B:69:0x03b2). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object Fa(java.util.List r42, kotlin.coroutines.Continuation r43) {
        /*
            Method dump skipped, instructions count: 1926
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fv0.b0.Fa(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void Ia(i8 i8Var) {
        i8Var.C1(5);
        ((u1) ((i3) j1.s(i3.class))).Ka().vb(i8Var.getMsgId(), i8Var, true);
        ql3.f.INSTANCE.idkeyStat(111L, 30L, 1L, true);
    }

    public final void Ka(List list) {
        int size = list.size();
        for (int i16 = 0; i16 < size; i16++) {
            Ia((i8) list.get(i16));
        }
    }

    public final void Ma(List list) {
        int size = list.size();
        for (int i16 = 0; i16 < size; i16++) {
            i8 i8Var = (i8) list.get(i16);
            SendMsgFailEvent sendMsgFailEvent = new SendMsgFailEvent();
            sendMsgFailEvent.f52095g.f213711a = i8Var;
            sendMsgFailEvent.e();
            i8Var.getMsgId();
        }
    }
}
