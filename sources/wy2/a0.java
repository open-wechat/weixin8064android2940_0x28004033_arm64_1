package wy2;

import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.r0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.util.Map;
import nt0.ac;
import nt0.n8;
import wq4.b4;
import yy0.j1;

/* loaded from: classes4.dex */
public class a0 implements ac {
    @Override // nt0.ac
    public void D0(p0 p0Var) {
        m2.j("WeChatOutMsgListener", "WeChatOutMsg onRecieveMsg", null);
        b4 b4Var = p0Var.f66635a;
        String strG = j1.g(b4Var.f395287h);
        if (strG == null || strG.length() == 0) {
            m2.e("WeChatOutMsgListener", "WeChatOutMsg onReceiveMsg, msgContent is null", null);
            return;
        }
        Map mapC = da.c(strG, "sysmsg", null);
        if (mapC == null) {
            m2.e("WeChatOutMsgListener", "WeChatOutMsg onReceiveMsg, values is null", null);
            return;
        }
        bz2.h hVarSa = com.tencent.mm.plugin.ipcall.model.r.sa();
        long j16 = b4Var.f395283d;
        hVarSa.getClass();
        bz2.g gVar = new bz2.g();
        gVar.field_svrId = j16;
        String str = (String) mapC.get(".sysmsg.WeChatOutMsg.Title");
        gVar.field_title = str;
        if (str == null) {
            gVar.field_title = "";
        }
        String str2 = (String) mapC.get(".sysmsg.WeChatOutMsg.Content");
        gVar.field_content = str2;
        if (str2 == null) {
            gVar.field_content = "";
        }
        int iO = x8.O((String) mapC.get(".sysmsg.WeChatOutMsg.MsgType"), 0);
        gVar.field_msgType = iO;
        gVar.field_pushTime = x8.U((String) mapC.get(".sysmsg.WeChatOutMsg.PushTime"), 0L);
        String str3 = (String) mapC.get(".sysmsg.WeChatOutMsg.DescUrl");
        gVar.field_descUrl = str3;
        if (str3 == null) {
            gVar.field_descUrl = "";
        }
        m2.j("MicroMsg.IPCallMsgStorage", "insertNewXml svrId:%s,title:%s,content:%s,msgType:%s,pushTime:%s,descUrl=%s", gVar.field_svrId + "", gVar.field_title, gVar.field_content, gVar.field_msgType + "", gVar.field_pushTime + "", gVar.field_descUrl);
        hVarSa.insert(gVar);
        if (iO != -1) {
            n8.b().q().x(y2.USERFINO_IPCALL_MSG_CENTER_SHOW_REDDOT_TYPE_INT, Integer.valueOf(iO));
        }
        n8.b().q().x(y2.USERINFO_IPCALL_MSG_CENTER_SHOW_REDDOT_BOOLEAN, Boolean.TRUE);
        g0.INSTANCE.c(13254, 4, 0, 0, -1, Integer.valueOf(iO), -1);
    }

    @Override // nt0.ac
    public void U0(r0 r0Var) {
    }
}
