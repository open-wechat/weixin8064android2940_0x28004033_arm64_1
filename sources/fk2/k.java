package fk2;

import com.tencent.mm.autogen.mmdata.rpt.FinderChatSendClickStruct;
import wq4.al2;

/* loaded from: classes9.dex */
public final class k {

    /* renamed from: a */
    public String f230390a = "";

    /* renamed from: b */
    public String f230391b = "";

    /* renamed from: c */
    public String f230392c = "";

    public static void a(k kVar, al2 al2Var, long j16, long j17, Long l16, int i16, Object obj) {
        if ((i16 & 8) != 0) {
            l16 = 1L;
        }
        kVar.getClass();
        FinderChatSendClickStruct finderChatSendClickStruct = new FinderChatSendClickStruct();
        finderChatSendClickStruct.f53780d = finderChatSendClickStruct.b("finderUsername", kVar.f230390a, true);
        finderChatSendClickStruct.f53781e = finderChatSendClickStruct.b("toUsername", kVar.f230391b, true);
        finderChatSendClickStruct.f53782f = finderChatSendClickStruct.b("toFinderUsername", kVar.f230392c, true);
        finderChatSendClickStruct.f53783g = 2L;
        finderChatSendClickStruct.f53784h = j17;
        finderChatSendClickStruct.f53787k = j16;
        if (al2Var != null) {
            String string = al2Var.getString(0);
            if (string == null) {
                string = "";
            }
            finderChatSendClickStruct.f53785i = finderChatSendClickStruct.b("sessionid", string, true);
            String string2 = al2Var.getString(2);
            if (string2 == null) {
                string2 = "";
            }
            finderChatSendClickStruct.f53786j = finderChatSendClickStruct.b("clicktabcontextid", string2, true);
        }
        String str = finderChatSendClickStruct.f53785i;
        if (str == null) {
            str = "";
        }
        finderChatSendClickStruct.f53785i = finderChatSendClickStruct.b("sessionid", str, true);
        String str2 = finderChatSendClickStruct.f53786j;
        finderChatSendClickStruct.f53786j = finderChatSendClickStruct.b("clicktabcontextid", str2 != null ? str2 : "", true);
        finderChatSendClickStruct.f53788l = l16 != null ? l16.longValue() : 1L;
        finderChatSendClickStruct.k();
        p.a(p.f230534a, "onClickFinderChat", finderChatSendClickStruct);
    }

    public static void b(k kVar, al2 al2Var, long j16, Long l16, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            l16 = 1L;
        }
        kVar.getClass();
        FinderChatSendClickStruct finderChatSendClickStruct = new FinderChatSendClickStruct();
        finderChatSendClickStruct.f53780d = finderChatSendClickStruct.b("finderUsername", kVar.f230390a, true);
        finderChatSendClickStruct.f53781e = finderChatSendClickStruct.b("toUsername", kVar.f230391b, true);
        finderChatSendClickStruct.f53782f = finderChatSendClickStruct.b("toFinderUsername", kVar.f230392c, true);
        finderChatSendClickStruct.f53783g = 1L;
        finderChatSendClickStruct.f53784h = 0L;
        if (al2Var != null) {
            String string = al2Var.getString(0);
            if (string == null) {
                string = "";
            }
            finderChatSendClickStruct.f53785i = finderChatSendClickStruct.b("sessionid", string, true);
            String string2 = al2Var.getString(2);
            finderChatSendClickStruct.f53786j = finderChatSendClickStruct.b("clicktabcontextid", string2 != null ? string2 : "", true);
        }
        finderChatSendClickStruct.f53787k = j16;
        finderChatSendClickStruct.f53788l = l16 != null ? l16.longValue() : 1L;
        finderChatSendClickStruct.k();
        p.a(p.f230534a, "onExpose", finderChatSendClickStruct);
    }

    public final void c(String finderUserName, String toUserName, String toFinderUserName) {
        kotlin.jvm.internal.o.g(finderUserName, "finderUserName");
        kotlin.jvm.internal.o.g(toUserName, "toUserName");
        kotlin.jvm.internal.o.g(toFinderUserName, "toFinderUserName");
        this.f230390a = finderUserName;
        this.f230391b = toUserName;
        this.f230392c = toFinderUserName;
    }
}
