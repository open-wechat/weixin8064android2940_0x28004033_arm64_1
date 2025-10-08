package cz1;

import com.tencent.mm.autogen.events.RequestRecogQBarInYuvEvent;
import com.tencent.mm.sdk.platformtools.f8;
import com.tencent.mm.sdk.platformtools.m2;
import dl.or;

/* loaded from: classes9.dex */
public class l extends f8 {

    /* renamed from: h */
    public final /* synthetic */ i f207013h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(p pVar, long j16, o oVar, boolean z16, i iVar) {
        super(j16, oVar, z16);
        this.f207013h = iVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        i iVar = this.f207013h;
        try {
            if (iVar != null) {
                RequestRecogQBarInYuvEvent requestRecogQBarInYuvEvent = new RequestRecogQBarInYuvEvent();
                or orVar = requestRecogQBarInYuvEvent.f52045g;
                orVar.f213784b = iVar.f207006b;
                orVar.f213785c = iVar.f207007c;
                orVar.f213783a = iVar.f207005a;
                orVar.f213786d = new k(this);
                requestRecogQBarInYuvEvent.e();
            } else {
                m2.s("MicroMsg.ExtQrCodeHandler", "hy: qrcode data not retrieved", null);
                c(null);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.ExtQrCodeHandler", e16, "hy: error when syncTaskScanQrCode", new Object[0]);
            c(null);
        }
        return null;
    }
}
