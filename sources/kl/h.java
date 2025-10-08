package kl;

import com.tencent.mm.autogen.mmdata.rpt.AndroidSendMsgFailStruct;
import com.tencent.mm.storage.i8;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.o;
import wk5.i0;

/* loaded from: classes7.dex */
public final class h extends g {
    @Override // kl.g
    public void a(i8 msg, AndroidSendMsgFailStruct struct) {
        o.g(msg, "msg");
        o.g(struct, "struct");
        g73.c cVar = (g73.c) ((LinkedHashMap) g73.b.f236582a).get(Long.valueOf(msg.getMsgId()));
        if (cVar != null) {
            struct.f52417i = cVar.f236583a;
            String str = cVar.f236584b;
            struct.f52418j = struct.b("ErrMsg", str != null ? i0.r(str, ",", ";", false) : "", true);
        }
    }

    @Override // kl.g
    public boolean b(i8 msg) {
        o.g(msg, "msg");
        return msg.getType() == 3;
    }
}
