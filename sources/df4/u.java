package df4;

import com.tencent.mm.sdk.platformtools.m2;
import i90.t0;

/* loaded from: classes6.dex */
public class u implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ af4.o f211065a;

    public u(y yVar, af4.o oVar) {
        this.f211065a = oVar;
    }

    @Override // i90.t0
    public void a() {
        m2.j("MicroMsg.WeCoinManagerImplement", "changeSwitchWechatForStatus2CommonTips onCancalBtn.", null);
        af4.o oVar = this.f211065a;
        if (oVar != null) {
            oVar.a(3, -3, "\u6388\u6743\u5fae\u4fe1\u8c46\u5931\u8d25");
        }
    }

    @Override // i90.t0
    public void onSuccess() {
        m2.j("MicroMsg.WeCoinManagerImplement", "changeSwitchWechatForStatus2CommonTips onPositionBtn.", null);
        af4.o oVar = this.f211065a;
        if (oVar != null) {
            oVar.onSuccess(null);
        }
    }
}
