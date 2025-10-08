package kv0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes7.dex */
public class f extends c {

    /* renamed from: l, reason: collision with root package name */
    public final LinkedList f294211l;

    /* renamed from: m, reason: collision with root package name */
    public String f294212m;

    /* renamed from: n, reason: collision with root package name */
    public String f294213n;

    public f(Map map, i8 i8Var) {
        super(map, i8Var);
        this.f294211l = new LinkedList();
    }

    @Override // kv0.c
    public boolean b() {
        Map map = this.f294188a;
        if (map == null) {
            m2.e("MicroMsg.DelChatroomMemberNewXmlMsg", "[parseXml] values == null ", null);
            return false;
        }
        Object[] objArr = new Object[2];
        String str = this.f294191d;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        objArr[0] = str;
        objArr[1] = Integer.valueOf(map.size());
        m2.j("MicroMsg.DelChatroomMemberNewXmlMsg", "[parseXml] type:%s, values size:%s", objArr);
        if (x8.K0(this.f294191d) || !this.f294191d.equalsIgnoreCase("delchatroommember")) {
            Object[] objArr2 = new Object[1];
            String str2 = this.f294191d;
            objArr2[0] = str2 != null ? str2 : "";
            m2.e("MicroMsg.DelChatroomMemberNewXmlMsg", "[parseXml] type err :%s", objArr2);
            return false;
        }
        String str3 = (String) map.get(".sysmsg.delchatroommember.url");
        if (str3 == null) {
            str3 = "";
        }
        this.f294213n = str3;
        String str4 = (String) map.get(".sysmsg.delchatroommember.link.qrcode");
        this.f294212m = str4 != null ? str4 : "";
        LinkedList linkedList = this.f294211l;
        linkedList.add((String) map.get(".sysmsg.delchatroommember.link.memberlist.username"));
        for (String str5 : map.keySet()) {
            if (str5.startsWith(".sysmsg.delchatroommember.link.memberlist.username#")) {
                linkedList.add((String) map.get(str5));
            }
        }
        StringBuilder sb6 = new StringBuilder();
        int length = 0;
        for (String str6 : map.keySet()) {
            if (str6.startsWith(c.f294186j)) {
                if (sb6.length() > 0) {
                    sb6.insert(0, (String) map.get(str6));
                } else {
                    sb6.append((String) map.get(str6));
                }
            } else if (str6.startsWith(".sysmsg.delchatroommember.link.text")) {
                sb6.append((String) map.get(str6));
                this.f294194g.add((String) map.get(str6));
                length = ((String) map.get(str6)).length();
            }
        }
        this.f294195h.addFirst(Integer.valueOf(sb6.length() - length));
        this.f294196i.add(Integer.valueOf(sb6.length()));
        this.f294190c = sb6.toString();
        m2.j("MicroMsg.DelChatroomMemberNewXmlMsg", "[parseXml] url:%s, qrcode:%s, members size :%s", this.f294213n, this.f294212m, Integer.valueOf(linkedList.size()));
        return true;
    }
}
