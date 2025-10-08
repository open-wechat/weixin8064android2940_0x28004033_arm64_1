package kl;

import com.tencent.mm.autogen.mmdata.rpt.AndroidSendMsgFailStruct;
import com.tencent.mm.storage.i8;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.o;
import wk5.i0;

/* loaded from: classes7.dex */
public final class a extends g {
    @Override // kl.g
    public void a(i8 msg, AndroidSendMsgFailStruct struct) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        o.g(msg, "msg");
        o.g(struct, "struct");
        String strJ = msg.j();
        ym4.j jVar = new ym4.j();
        o.d(strJ);
        jVar.fromXml(strJ, true);
        struct.f52414f = jVar.getInteger(jVar.f437858d + 6);
        struct.f52413e = 49L;
        ms.b bVar = (ms.b) ((LinkedHashMap) ms.a.f306462a).get(Long.valueOf(msg.getMsgId()));
        if (bVar == null) {
            bVar = new ms.b();
        }
        struct.f52417i = bVar.f306463a;
        struct.f52418j = struct.b("ErrMsg", i0.t(bVar.f306464b, ",", ";", false, 4, null), true);
    }

    @Override // kl.g
    public boolean b(i8 msg) {
        o.g(msg, "msg");
        return msg.n2();
    }
}
