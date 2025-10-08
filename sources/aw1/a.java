package aw1;

import android.os.RemoteException;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;
import yv1.k1;
import yv1.n0;

/* loaded from: classes10.dex */
public class a implements c {

    /* renamed from: a, reason: collision with root package name */
    public final mv1.d f10047a;

    /* renamed from: b, reason: collision with root package name */
    public d f10048b;

    /* renamed from: c, reason: collision with root package name */
    public o f10049c = null;

    public a(mv1.d dVar, d dVar2) {
        this.f10047a = null;
        this.f10047a = dVar;
        this.f10048b = dVar2;
    }

    public boolean b(n0 n0Var) {
        long jXg;
        if (n0Var == null) {
            m2.e("MicroMsg.exdevice.ExDeviceTask", "dispatcher is null", null);
            return false;
        }
        if (this.f10049c != null) {
            m2.e("MicroMsg.exdevice.ExDeviceTask", "Prev task is still working!!!", null);
            return false;
        }
        mv1.d dVar = this.f10047a;
        m2.j("MicroMsg.exdevice.ExDeviceTask", "------startTask begin------cmdReqId = %d, cmdRespId = %d, deviceId = %d", Short.valueOf(dVar.b()), Short.valueOf(dVar.f307297b), Long.valueOf(dVar.f307296a));
        o oVar = new o(dVar, this);
        try {
            jXg = ((k1) n0Var).f439925a.Xg(oVar);
        } catch (RemoteException e16) {
            m2.e("MicroMsg.exdevice.RDeviceTaskDispatcher", "startTask failed!!! %s", e16.getMessage());
            m2.n("MicroMsg.exdevice.RDeviceTaskDispatcher", e16, "", new Object[0]);
            jXg = -1;
        }
        if (-1 == jXg) {
            m2.e("MicroMsg.exdevice.ExDeviceTask", "dispatcher.startTask Failed!!!", null);
            return false;
        }
        this.f10049c = oVar;
        n nVar = oVar.f10077e;
        nh5.a.d(null, nVar);
        nVar.f10074f = false;
        j1.e().d().postDelayed(nVar.f10075g, 15000L);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(long r10, int r12, int r13, java.lang.String r14, yv1.w0 r15) {
        /*
            r9 = this;
            java.lang.Long r0 = java.lang.Long.valueOf(r10)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r12)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r13)
            mv1.d r7 = r9.f10047a
            long r3 = r7.f307296a
            java.lang.Long r4 = java.lang.Long.valueOf(r3)
            short r3 = r7.b()
            java.lang.Short r5 = java.lang.Short.valueOf(r3)
            short r3 = r7.f307297b
            java.lang.Short r6 = java.lang.Short.valueOf(r3)
            r3 = r14
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r1, r2, r3, r4, r5, r6}
            java.lang.String r1 = "MicroMsg.exdevice.ExDeviceTask"
            java.lang.String r2 = "------onTaskEnd------ taskId = %d, errType = %d, errCode = %d, errMsg = %s, deviceId = %d, reqCmdId = %d, respCmdId = %d"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r0)
            long r2 = r7.f307296a
            r0 = 1
            r4 = 0
            if (r12 != 0) goto L36
            r5 = r0
            goto L37
        L36:
            r5 = r4
        L37:
            xv1.a.a(r2, r5)
            r2 = 0
            if (r15 == 0) goto L47
            aw1.o r3 = r9.f10049c
            if (r15 == r3) goto L47
            java.lang.String r10 = "netCmd != mRemoteTask"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r10, r2)
            return
        L47:
            r15 = -1
            if (r15 != r12) goto L52
            r15 = -2
            if (r15 != r13) goto L52
            java.lang.String r15 = "Time Out in local!!!"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r15, r2)
        L52:
            sv1.e r15 = r7.f307298c
            if (r15 == 0) goto L59
            int r3 = r15.f359322d
            goto L5a
        L59:
            r3 = r4
        L5a:
            r5 = -5
            if (r5 == r3) goto L63
            r5 = -3
            if (r5 == r3) goto L63
            r5 = -4
            if (r5 != r3) goto L9a
        L63:
            int r15 = r15.f359322d
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)
            long r5 = r7.f307296a
            java.lang.Long r3 = java.lang.Long.valueOf(r5)
            java.lang.Object[] r15 = new java.lang.Object[]{r15, r3}
            java.lang.String r3 = "ErrorCode = %d, destroy channel(deviceId = %d)"
            com.tencent.mm.sdk.platformtools.m2.s(r1, r3, r15)
            com.tencent.mm.plugin.exdevice.model.o r15 = yv1.h1.c()
            yv1.n0 r15 = r15.f93461a
            if (r15 == 0) goto L91
            com.tencent.mm.plugin.exdevice.model.o r15 = yv1.h1.c()
            yv1.n0 r15 = r15.f93461a
            long r5 = r7.f307296a
            yv1.k1 r15 = (yv1.k1) r15
            boolean r15 = r15.e(r5)
            if (r15 == 0) goto L91
            goto L92
        L91:
            r0 = r4
        L92:
            if (r0 != 0) goto L9a
            java.lang.String r15 = "stopChannel Failed!!!"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r15, r2)
        L9a:
            aw1.d r3 = r9.f10048b
            if (r3 == 0) goto La5
            r4 = r10
            r6 = r12
            r7 = r13
            r8 = r14
            r3.a(r4, r6, r7, r8)
        La5:
            r9.f10049c = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: aw1.a.c(long, int, int, java.lang.String, yv1.w0):void");
    }
}
