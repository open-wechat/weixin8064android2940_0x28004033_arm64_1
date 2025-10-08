package a50;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import r53.b4;

/* loaded from: classes.dex */
public final class c1 implements b4 {
    @Override // r53.b4
    public void Y(String subType, Map values, com.tencent.mm.modelbase.p0 addMsgInfo) {
        kotlin.jvm.internal.o.g(subType, "subType");
        kotlin.jvm.internal.o.g(values, "values");
        kotlin.jvm.internal.o.g(addMsgInfo, "addMsgInfo");
        try {
            m2.j("HandleFinderNewXmlReceived", "on new xml received: " + values, null);
            if (values.get(".sysmsg.sysmsgtemplate.content_template") != null) {
                String str = (String) values.get(".sysmsg.sysmsgtemplate.content_template.$type");
                if (kotlin.jvm.internal.o.b("tmpl_type_chatroom_finder", str)) {
                    return;
                }
                m2.s("HandleFinderNewXmlReceived", "non supported type: " + str, null);
            }
        } catch (Throwable th6) {
            m2.n("HandleFinderNewXmlReceived", th6, "onNewXmlReceived", new Object[0]);
        }
    }
}
