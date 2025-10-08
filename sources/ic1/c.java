package ic1;

import com.tencent.mm.plugin.appbrand.jsapi.n0;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.plugin.appbrand.tipsmsg.TipsMsgInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ph5.b1;
import ph5.c1;

/* loaded from: classes8.dex */
public final class c extends n0 {
    public static final int CTRL_INDEX = 1326;
    public static final String NAME = "onGetNewXmlMsgEvent";

    public final void x(c0 service, List infoList) {
        kotlin.jvm.internal.o.g(service, "service");
        kotlin.jvm.internal.o.g(infoList, "infoList");
        if (infoList.isEmpty()) {
            m2.e("MicroMsg.EventOnGetNewXmlMsg", "empty list.", null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = infoList.iterator();
        while (it.hasNext()) {
            TipsMsgInfo tipsMsgInfo = (TipsMsgInfo) it.next();
            arrayList.add(c1.j(new oh5.l("msg_id", tipsMsgInfo.field_msgId), new oh5.l("create_time", Long.valueOf(tipsMsgInfo.field_createTime)), new oh5.l("expire_time", Long.valueOf(tipsMsgInfo.field_expireTime)), new oh5.l("busi_type", Integer.valueOf(tipsMsgInfo.field_busiType)), new oh5.l("msg_type", Integer.valueOf(tipsMsgInfo.field_msgType)), new oh5.l("data_json", tipsMsgInfo.field_dataJson)));
            m.b(tipsMsgInfo, 1);
            m.a(tipsMsgInfo);
        }
        t(b1.d(new oh5.l("msgList", arrayList)));
        u(service);
        m();
    }
}
