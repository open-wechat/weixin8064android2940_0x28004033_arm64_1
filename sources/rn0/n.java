package rn0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes7.dex */
public class n extends h {

    /* renamed from: b */
    public int f347371b = 0;

    /* renamed from: c */
    public String f347372c;

    /* renamed from: d */
    public String f347373d;

    @Override // rn0.h
    public h a() {
        return new n();
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, q qVar, String str, dm.g gVar, int i16, int i17) {
    }

    @Override // rn0.h
    public void d(Map map, q qVar) {
        int i16 = qVar.f347435i;
        if (i16 == 2000 || i16 == 2011) {
            this.f347371b = x8.O((String) map.get(".msg.appmsg.wcpayinfo.has_transfer_address"), 0);
            String str = (String) map.get(".msg.appmsg.wcpayinfo.receiver_username");
            if (str == null) {
                str = "";
            }
            this.f347372c = str;
            String str2 = (String) map.get(".msg.appmsg.wcpayinfo.payer_username");
            this.f347373d = str2 != null ? str2 : "";
            m2.j("MicroMsg.AppContentTransferMsgPiece", "hasTransferAddress: %s", Integer.valueOf(this.f347371b));
        }
    }
}
