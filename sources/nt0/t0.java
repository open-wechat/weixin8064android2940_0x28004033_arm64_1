package nt0;

import java.util.Map;

/* loaded from: classes7.dex */
public final class t0 extends kv0.c {

    /* renamed from: l, reason: collision with root package name */
    public final Map f314465l;

    public t0(Map map, com.tencent.mm.storage.i8 i8Var) {
        super(map, i8Var);
        this.f314465l = map;
    }

    @Override // kv0.c
    public boolean b() {
        Map map = this.f314465l;
        if (map == null) {
            return false;
        }
        if (!kotlin.jvm.internal.o.b(this.f294191d, "biz_sys_msg_tips")) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BizSysMsgTipsNetXML", "illegal type", null);
            return false;
        }
        String str = (String) map.get(".sysmsg.biz_sys_msg_tips.text");
        String str2 = (String) map.get(".sysmsg.biz_sys_msg_tips.link.text");
        boolean z16 = true;
        if (!(str == null || str.length() == 0)) {
            if (str2 != null && str2.length() != 0) {
                z16 = false;
            }
            if (!z16) {
                String str3 = str + str2;
                this.f294190c = str3;
                this.f294194g.add(str2);
                this.f294195h.addFirst(Integer.valueOf(str3.length() - str2.length()));
                this.f294196i.add(Integer.valueOf(str3.length()));
                return false;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BizSysMsgTipsNetXML", "illegal data", null);
        return false;
    }
}
