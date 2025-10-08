package sm3;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.wechat.rtos.WeChatApi;
import kotlin.jvm.internal.h0;

/* loaded from: classes10.dex */
public final class v implements WeChatApi.Callback {

    /* renamed from: a */
    public final /* synthetic */ x f357529a;

    public v(x xVar) {
        this.f357529a = xVar;
    }

    @Override // com.tencent.wechat.rtos.WeChatApi.Callback
    public void onAnswerVoIPEvent() {
        m2.j("MicroMsg.Rtos.RtosWatchService", "onAnswerVoIPEvent", null);
        d0.f(z9.f182649a, new IPCVoid(), om3.q.class);
    }

    @Override // com.tencent.wechat.rtos.WeChatApi.Callback
    public void onCancelLoginEvent() {
        m2.j("MicroMsg.Rtos.RtosWatchService", "receive watch cancel login", null);
        nm3.a aVar = this.f357529a.f357533a;
        if (aVar != null) {
            ((nm3.d) aVar).b();
        }
        d0.f(z9.f182649a, new IPCVoid(), om3.y.class);
    }

    @Override // com.tencent.wechat.rtos.WeChatApi.Callback
    public void onCannotLoginEvent() {
        m2.s("MicroMsg.Rtos.RtosWatchService", "onCannotLoginEvent", null);
        r rVar = this.f357529a.f357539g;
        if (rVar != null) {
            ((om3.e) rVar).a("", "");
        }
    }

    @Override // com.tencent.wechat.rtos.WeChatApi.Callback
    public void onChannelHandshakeSuccessEvent() {
        WeChatApi weChatApi;
        m2.j("MicroMsg.Rtos.RtosWatchService", "onChannelHandshakeSuccessEvent", null);
        x xVar = this.f357529a;
        if (xVar.f357542j && (weChatApi = xVar.f357534b) != null) {
            weChatApi.notifyUnbindWechat();
        }
        xVar.f357537e = true;
        WeChatApi weChatApi2 = xVar.f357534b;
        if (weChatApi2 != null) {
            nm3.a aVar = xVar.f357533a;
            weChatApi2.updateDeviceName(aVar != null ? ((nm3.d) aVar).e() : "RtosWatch");
        }
        q qVar = xVar.f357538f;
        if (qVar != null) {
            boolean z16 = xVar.f357537e;
            nm3.a aVar2 = xVar.f357533a;
            ((om3.c) qVar).a(z16, aVar2 != null ? ((nm3.d) aVar2).e() : "");
        }
        xVar.f357538f = null;
    }

    @Override // com.tencent.wechat.rtos.WeChatApi.Callback
    public void onCloseChannelEvent(long j16) {
        nm3.j jVar;
        m2.j("MicroMsg.Rtos.RtosWatchService", "onCloseChannelEvent " + j16, null);
        nm3.a aVar = this.f357529a.f357533a;
        if (aVar == null || (jVar = ((nm3.d) aVar).f312744c) == null) {
            return;
        }
        jVar.a();
    }

    @Override // com.tencent.wechat.rtos.WeChatApi.Callback
    public void onCloudHandShakeEvent(int i16, String str) {
        m2.j("MicroMsg.Rtos.RtosWatchService", "begin handShake cgi " + str, null);
        Bundle bundle = new Bundle();
        qx2.e.c(bundle, "taskid", i16);
        if (str == null) {
            str = "";
        }
        qx2.e.d(bundle, "handshke", str);
        d0.d(z9.f182649a, bundle, om3.b.class, new u(this.f357529a));
    }

    @Override // com.tencent.wechat.rtos.WeChatApi.Callback
    public String onGetExtSpamInfoEvent(int i16) {
        try {
            byte[] bArrQ2 = xc3.r.INSTANCE.Q2(16);
            if (bArrQ2 != null) {
                if (!(bArrQ2.length == 0)) {
                    String str = new String(bArrQ2, wk5.c.f393260a);
                    m2.j("MicroMsg.Rtos.RtosWatchService", "spamInfo size in java = " + str.length(), null);
                    return str;
                }
            }
        } catch (NullPointerException unused) {
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0032  */
    @Override // com.tencent.wechat.rtos.WeChatApi.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int onGetLicenseEvent(java.lang.String r5, java.lang.String r6) {
        /*
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "onGetLicense "
            r0.<init>(r1)
            r0.append(r6)
            r1 = 32
            r0.append(r1)
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            r1 = 0
            java.lang.String r2 = "MicroMsg.Rtos.RtosWatchService"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r1)
            sm3.x r0 = r4.f357529a
            com.tencent.mm.sdk.platformtools.e4 r1 = r0.f357535c
            if (r1 == 0) goto L25
            r1.d()
        L25:
            r1 = 0
            if (r6 == 0) goto L32
            java.lang.String r2 = "TEST"
            boolean r2 = r6.equals(r2)
            r3 = 1
            if (r2 != r3) goto L32
            goto L33
        L32:
            r3 = r1
        L33:
            if (r3 == 0) goto L42
            sm3.r r6 = r0.f357539g
            if (r6 == 0) goto L4b
            om3.e r6 = (om3.e) r6
            java.lang.String r0 = "{\n    \"product_id\": 3682,\n    \"key_version\": 1,\n    \"device_sn\": \"66:66:88:11:12:05\",\n    \"device_signature\": \"MEQCIDh9+NQL09DDOm0ks/HqliGigkom/NYQsLGWQqWgeV0HAiBNhDZiDHyTgCwrtZdKa0PPC0B0fBaP5G6u4yZcTPiTdQ==\"\n}"
            r6.a(r5, r0)
            goto L4b
        L42:
            sm3.r r0 = r0.f357539g
            if (r0 == 0) goto L4b
            om3.e r0 = (om3.e) r0
            r0.a(r5, r6)
        L4b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: sm3.v.onGetLicenseEvent(java.lang.String, java.lang.String):int");
    }

    @Override // com.tencent.wechat.rtos.WeChatApi.Callback
    public String onGetLoginAvatarEvent() {
        String str = this.f357529a.f357541i;
        return str == null ? "" : str;
    }

    @Override // com.tencent.wechat.rtos.WeChatApi.Callback
    public void onHangupVoIPEvent() {
        m2.j("MicroMsg.Rtos.RtosWatchService", "onHangupVoIPEvent", null);
        d0.f(z9.f182649a, new IPCVoid(), om3.v.class);
    }

    @Override // com.tencent.wechat.rtos.WeChatApi.Callback
    public boolean onIsForegroundEvent() {
        return true;
    }

    @Override // com.tencent.wechat.rtos.WeChatApi.Callback
    public boolean onIsPhysicalLinkConnectedEvent() {
        return true;
    }

    @Override // com.tencent.wechat.rtos.WeChatApi.Callback
    public void onListenServiceEvent(String service_name) {
        kotlin.jvm.internal.o.g(service_name, "service_name");
        m2.j("MicroMsg.Rtos.RtosWatchService", "onListenServiceEvent ".concat(service_name), null);
        nm3.a aVar = this.f357529a.f357533a;
        if (aVar != null) {
            ((nm3.d) aVar).d();
        }
    }

    @Override // com.tencent.wechat.rtos.WeChatApi.Callback
    public void onLoginResultEvent(int i16) {
        x xVar = this.f357529a;
        if (i16 == 0) {
            s sVar = xVar.f357540h;
            if (sVar != null) {
                om3.m mVar = (om3.m) sVar;
                h0 h0Var = mVar.f321041a;
                ((Bundle) h0Var.f292782d).putBoolean("result", true);
                com.tencent.mm.ipcinvoker.r rVar = mVar.f321042b;
                if (rVar != null) {
                    rVar.a(h0Var.f292782d);
                }
            }
            xVar.f357540h = null;
            return;
        }
        s sVar2 = xVar.f357540h;
        if (sVar2 != null) {
            om3.m mVar2 = (om3.m) sVar2;
            h0 h0Var2 = mVar2.f321041a;
            ((Bundle) h0Var2.f292782d).putBoolean("result", false);
            com.tencent.mm.ipcinvoker.r rVar2 = mVar2.f321042b;
            if (rVar2 != null) {
                rVar2.a(h0Var2.f292782d);
            }
        }
        xVar.f357540h = null;
    }

    @Override // com.tencent.wechat.rtos.WeChatApi.Callback
    public void onLogoutEvent() {
        m2.j("MicroMsg.Rtos.RtosWatchService", "onLogoutEvent", null);
        d0.f(z9.f182649a, new IPCVoid(), om3.r.class);
        this.f357529a.a();
    }

    @Override // com.tencent.wechat.rtos.WeChatApi.Callback
    public boolean onRequestUseCloudHandShakeEvent() {
        return true;
    }

    @Override // com.tencent.wechat.rtos.WeChatApi.Callback
    public void onWriteChannelDataEvent(long j16, byte[] bArr) {
        nm3.a aVar;
        nm3.j jVar;
        nm3.i iVar;
        if (bArr == null || (aVar = this.f357529a.f357533a) == null || (jVar = ((nm3.d) aVar).f312744c) == null || (iVar = jVar.f312773d) == null) {
            return;
        }
        if (iVar.f312765g == null) {
            m2.e("MicroMsg.Rtos.SendThread", "Send thread has been close. Send data abort", null);
            return;
        }
        synchronized (iVar.f312768m) {
            iVar.f312766h.add(bArr);
            iVar.f312768m.notify();
        }
    }

    @Override // com.tencent.wechat.rtos.WeChatApi.Callback
    public boolean onisNetworkConnectedEvent() {
        this.f357529a.getClass();
        return w4.s(a3.f181960a);
    }
}
