package kl;

import com.tencent.mm.autogen.mmdata.rpt.AndroidSendMsgFailStruct;
import com.tencent.mm.storage.i8;
import dv0.c0;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class i extends g {
    @Override // kl.g
    public void a(i8 msg, AndroidSendMsgFailStruct struct) {
        o.g(msg, "msg");
        o.g(struct, "struct");
        oh5.g gVar = m.f291243d;
        oh5.o oVar = (oh5.o) ((HashMap) ((oh5.n) m.f291243d).getValue()).get(Long.valueOf(msg.getMsgId()));
        if (oVar != null) {
            struct.f52417i = ((Number) oVar.f319916e).intValue();
            struct.f52418j = struct.b("ErrMsg", "errType:" + ((Number) oVar.f319915d).intValue() + " errMsg:" + ((String) oVar.f319917f), true);
        }
        c0 c0Var = c0.f216265a;
        oh5.o oVar2 = (oh5.o) ((LinkedHashMap) c0.f216266b).get(new g73.a(msg.getMsgId(), msg.V0()));
        if (oVar2 != null) {
            struct.f52417i = ((Number) oVar2.f319916e).intValue();
            struct.f52418j = struct.b("ErrMsg", "errType:" + ((Number) oVar2.f319915d).intValue() + " errMsg:" + ((String) oVar2.f319917f), true);
        }
    }

    @Override // kl.g
    public boolean b(i8 msg) {
        o.g(msg, "msg");
        return msg.getType() == 1;
    }
}
