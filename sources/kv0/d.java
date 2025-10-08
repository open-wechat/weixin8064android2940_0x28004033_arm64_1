package kv0;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes7.dex */
public class d extends c {

    /* renamed from: l, reason: collision with root package name */
    public final LinkedList f294197l;

    /* renamed from: m, reason: collision with root package name */
    public String f294198m;

    /* renamed from: n, reason: collision with root package name */
    public String f294199n;

    /* renamed from: o, reason: collision with root package name */
    public String f294200o;

    public d(Map map, i8 i8Var) {
        super(map, i8Var);
        this.f294197l = new LinkedList();
        this.f294198m = null;
        this.f294199n = null;
        this.f294200o = null;
    }

    @Override // kv0.c
    public boolean b() {
        Map map = this.f294188a;
        if (map == null) {
            m2.e("MicroMsg.ChatroomAccessVerifyApprovalNewXmlMsg", "[parseXml] values == null ", null);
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
        m2.j("MicroMsg.ChatroomAccessVerifyApprovalNewXmlMsg", "[parseXml] type:%s, values size:%s", objArr);
        if (x8.K0(this.f294191d) || !this.f294191d.equalsIgnoreCase("NewXmlChatRoomAccessVerifyApproval")) {
            Object[] objArr2 = new Object[1];
            String str2 = this.f294191d;
            objArr2[0] = str2 != null ? str2 : "";
            m2.e("MicroMsg.ChatroomAccessVerifyApprovalNewXmlMsg", "[parseXml] type err :%s", objArr2);
            return false;
        }
        if (map.containsKey(c.f294186j)) {
            String str3 = (String) map.get(c.f294186j);
            if (str3 == null) {
                str3 = "";
            }
            this.f294198m = str3;
        }
        if (map.containsKey(".sysmsg.NewXmlChatRoomAccessVerifyApproval.link.text")) {
            String str4 = (String) map.get(".sysmsg.NewXmlChatRoomAccessVerifyApproval.link.text");
            if (str4 == null) {
                str4 = "";
            }
            this.f294199n = str4;
        }
        if (map.containsKey(".sysmsg.NewXmlChatRoomAccessVerifyApproval.link.ticket")) {
            String str5 = (String) map.get(".sysmsg.NewXmlChatRoomAccessVerifyApproval.link.ticket");
            this.f294200o = str5 != null ? str5 : "";
        }
        this.f294190c = this.f294198m;
        if (this.f294189b.K2()) {
            this.f294190c += " " + a3.f181960a.getString(R.string.fw7);
        } else {
            this.f294194g.add(this.f294199n);
            this.f294195h.add(Integer.valueOf(this.f294190c.length()));
            String str6 = this.f294190c + this.f294199n;
            this.f294190c = str6;
            this.f294196i.add(Integer.valueOf(str6.length()));
        }
        for (String str7 : map.keySet()) {
            if (str7.startsWith(".sysmsg.NewXmlChatRoomAccessVerifyApproval.link.memberlist.username")) {
                this.f294197l.add((String) map.get(str7));
            }
        }
        return true;
    }
}
