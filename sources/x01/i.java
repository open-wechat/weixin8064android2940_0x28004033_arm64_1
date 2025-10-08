package x01;

import com.tencent.mm.autogen.events.EnterFindMoreFriendsUIEvent;
import com.tencent.mm.autogen.events.EnterMainUIEvent;
import com.tencent.mm.autogen.events.QuitFindMoreFriendsUIEvent;
import com.tencent.mm.autogen.events.QuitMainUIEvent;
import com.tencent.mm.autogen.mmdata.rpt.AiSessionInfoStruct;
import com.tencent.mm.sdk.platformtools.m2;
import dl.ip;
import dl.w4;
import java.util.LinkedList;

@cv4.b
/* loaded from: classes9.dex */
public class i extends bv4.w {

    /* renamed from: d */
    public final LinkedList f419131d = new LinkedList();

    /* renamed from: e */
    public b0 f419132e;

    public final void aa(String str, long j16) {
        m2.j("MicroMsg.AiSessionData", "handleSessionEvent sessionId[%s]", str);
        int[] iArrAa = f.fa().aa();
        b0 b0Var = new b0();
        b0Var.f419116a = str;
        b0Var.f419117b = j16;
        this.f419132e = b0Var;
        LinkedList linkedList = this.f419131d;
        linkedList.add(b0Var);
        int size = linkedList.size();
        if (size < 1) {
            return;
        }
        b0 b0Var2 = (b0) linkedList.get(size - 1);
        b0 b0Var3 = size >= 2 ? (b0) linkedList.get(size - 2) : null;
        b0 b0Var4 = size >= 3 ? (b0) linkedList.get(size - 3) : null;
        if (linkedList.size() > 5) {
            linkedList.removeFirst();
        }
        if (b0Var3 != null && "0".equals(b0Var3.f419116a)) {
            QuitMainUIEvent quitMainUIEvent = new QuitMainUIEvent();
            quitMainUIEvent.f51988g.getClass();
            quitMainUIEvent.e();
        }
        if (b0Var2 != null && "0".equals(b0Var2.f419116a)) {
            EnterMainUIEvent enterMainUIEvent = new EnterMainUIEvent();
            enterMainUIEvent.f51458g.getClass();
            enterMainUIEvent.e();
        }
        if (b0Var3 != null && "2".equals(b0Var3.f419116a)) {
            QuitFindMoreFriendsUIEvent quitFindMoreFriendsUIEvent = new QuitFindMoreFriendsUIEvent();
            String str2 = b0Var4 != null ? b0Var4.f419116a : "unknow";
            ip ipVar = quitFindMoreFriendsUIEvent.f51987g;
            ipVar.f213173a = str2;
            ipVar.f213174b = b0Var2 != null ? b0Var2.f419116a : "unknow";
            ipVar.f213175c = b0Var3.f419117b;
            ipVar.f213176d = b0Var2 != null ? b0Var2.f419117b : 0L;
            ipVar.f213177e = iArrAa;
            quitFindMoreFriendsUIEvent.e();
            m2.j("MicroMsg.AiSessionData", "quit find more friends ui fromSid[%s] toSid[%s]", ipVar.f213173a, ipVar.f213174b);
        }
        if (b0Var2 != null && "2".equals(b0Var2.f419116a)) {
            EnterFindMoreFriendsUIEvent enterFindMoreFriendsUIEvent = new EnterFindMoreFriendsUIEvent();
            w4 w4Var = enterFindMoreFriendsUIEvent.f51456g;
            w4Var.getClass();
            w4Var.f214443a = b0Var3 != null ? b0Var3.f419116a : "unknow";
            enterFindMoreFriendsUIEvent.e();
            m2.j("MicroMsg.AiSessionData", "enter find more friends ui fromSid[%s]", w4Var.f214443a);
        }
        AiSessionInfoStruct aiSessionInfoStruct = new AiSessionInfoStruct();
        aiSessionInfoStruct.f52365d = aiSessionInfoStruct.b("lastSessionId", b0Var4 != null ? b0Var4.f419116a : "", true);
        aiSessionInfoStruct.f52367f = aiSessionInfoStruct.b("nextSessionId", b0Var2 != null ? b0Var2.f419116a : "", true);
        aiSessionInfoStruct.f52366e = aiSessionInfoStruct.b("currSessionId", b0Var3 != null ? b0Var3.f419116a : "", true);
        long j17 = b0Var3 != null ? b0Var3.f419117b : 0L;
        aiSessionInfoStruct.f52368g = j17;
        long j18 = b0Var2 != null ? b0Var2.f419117b : 0L;
        aiSessionInfoStruct.f52369h = j18;
        aiSessionInfoStruct.f52370i = j18 - j17;
        aiSessionInfoStruct.k();
        m2.j("MicroMsg.AiSessionData", "new report size[ %d ] [%s]", Integer.valueOf(linkedList.size()), aiSessionInfoStruct.n());
    }
}
