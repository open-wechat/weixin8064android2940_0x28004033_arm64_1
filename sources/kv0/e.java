package kv0;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes7.dex */
public class e extends c {

    /* renamed from: l, reason: collision with root package name */
    public String f294201l;

    /* renamed from: m, reason: collision with root package name */
    public String f294202m;

    /* renamed from: n, reason: collision with root package name */
    public int f294203n;

    /* renamed from: o, reason: collision with root package name */
    public final LinkedList f294204o;

    /* renamed from: p, reason: collision with root package name */
    public final LinkedList f294205p;

    /* renamed from: q, reason: collision with root package name */
    public final LinkedList f294206q;

    /* renamed from: r, reason: collision with root package name */
    public String f294207r;

    /* renamed from: s, reason: collision with root package name */
    public String f294208s;

    /* renamed from: t, reason: collision with root package name */
    public String f294209t;

    /* renamed from: u, reason: collision with root package name */
    public String f294210u;

    public e(Map map, i8 i8Var) {
        super(map, i8Var);
        this.f294204o = new LinkedList();
        this.f294205p = new LinkedList();
        this.f294206q = new LinkedList();
        this.f294207r = null;
        this.f294208s = null;
        this.f294209t = null;
        this.f294210u = null;
    }

    @Override // kv0.c
    public boolean b() {
        Map map = this.f294188a;
        if (map == null) {
            m2.e("MicroMsg.ChatroomAccessVerifyApplicationNewXmlMsg", "[parseXml] values == null ", null);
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
        m2.j("MicroMsg.ChatroomAccessVerifyApplicationNewXmlMsg", "[parseXml] type:%s, values size:%s", objArr);
        if (x8.K0(this.f294191d) || !this.f294191d.equalsIgnoreCase("NewXmlChatRoomAccessVerifyApplication")) {
            Object[] objArr2 = new Object[1];
            String str2 = this.f294191d;
            objArr2[0] = str2 != null ? str2 : "";
            m2.e("MicroMsg.ChatroomAccessVerifyApplicationNewXmlMsg", "[parseXml] type err :%s", objArr2);
            return false;
        }
        this.f294201l = (String) map.get(".sysmsg.NewXmlChatRoomAccessVerifyApplication.RoomName");
        if (map.containsKey(".sysmsg.NewXmlChatRoomAccessVerifyApplication.link.text")) {
            String str3 = (String) map.get(".sysmsg.NewXmlChatRoomAccessVerifyApplication.link.text");
            if (str3 == null) {
                str3 = "";
            }
            this.f294209t = str3;
        }
        if (map.containsKey(".sysmsg.NewXmlChatRoomAccessVerifyApplication.link.inviterusername")) {
            String str4 = (String) map.get(".sysmsg.NewXmlChatRoomAccessVerifyApplication.link.inviterusername");
            if (str4 == null) {
                str4 = "";
            }
            this.f294207r = str4;
        }
        if (map.containsKey(".sysmsg.NewXmlChatRoomAccessVerifyApplication.link.invitationreason")) {
            String str5 = (String) map.get(".sysmsg.NewXmlChatRoomAccessVerifyApplication.link.invitationreason");
            if (str5 == null) {
                str5 = "";
            }
            this.f294208s = str5;
        }
        if (map.containsKey(c.f294186j)) {
            String str6 = (String) map.get(c.f294186j);
            if (str6 == null) {
                str6 = "";
            }
            this.f294210u = str6;
        }
        if (map.containsKey(".sysmsg.NewXmlChatRoomAccessVerifyApplication.link.ticket")) {
            this.f294202m = (String) map.get(".sysmsg.NewXmlChatRoomAccessVerifyApplication.link.ticket");
        }
        if (map.containsKey(".sysmsg.NewXmlChatRoomAccessVerifyApplication.link.memberlist.memberlistsize")) {
            this.f294203n = x8.O((String) map.get(".sysmsg.NewXmlChatRoomAccessVerifyApplication.link.memberlist.memberlistsize"), 0);
        }
        boolean zK2 = this.f294189b.K2();
        LinkedList linkedList = this.f294196i;
        LinkedList linkedList2 = this.f294195h;
        LinkedList linkedList3 = this.f294194g;
        if (zK2) {
            linkedList3.clear();
            linkedList2.clear();
            linkedList.clear();
            String str7 = this.f294210u + " ";
            this.f294190c = str7;
            linkedList2.add(Integer.valueOf(str7.length()));
            linkedList3.add(a3.f181960a.getString(R.string.f48107fw3));
            String str8 = this.f294190c + a3.f181960a.getString(R.string.f48107fw3);
            this.f294190c = str8;
            linkedList.add(Integer.valueOf(str8.length()));
        } else {
            linkedList2.add(Integer.valueOf(this.f294210u.length()));
            linkedList3.add(this.f294209t);
            String str9 = this.f294210u + this.f294209t;
            this.f294190c = str9;
            linkedList.add(Integer.valueOf(str9.length()));
        }
        for (int i16 = 0; i16 < this.f294203n; i16++) {
            LinkedList linkedList4 = this.f294206q;
            LinkedList linkedList5 = this.f294205p;
            LinkedList linkedList6 = this.f294204o;
            if (i16 == 0) {
                String str10 = (String) map.get(".sysmsg.NewXmlChatRoomAccessVerifyApplication.link.memberlist.member.username");
                if (str10 == null) {
                    str10 = "";
                }
                linkedList6.add(str10);
                String str11 = (String) map.get(".sysmsg.NewXmlChatRoomAccessVerifyApplication.link.memberlist.member.nickname");
                if (str11 == null) {
                    str11 = "";
                }
                linkedList5.add(str11);
                String str12 = (String) map.get(".sysmsg.NewXmlChatRoomAccessVerifyApplication.link.memberlist.member.headimgurl");
                if (str12 == null) {
                    str12 = "";
                }
                linkedList4.add(str12);
            } else {
                String str13 = (String) map.get(".sysmsg.NewXmlChatRoomAccessVerifyApplication.link.memberlist.member" + i16 + ".username");
                if (str13 == null) {
                    str13 = "";
                }
                linkedList6.add(str13);
                String str14 = (String) map.get(".sysmsg.NewXmlChatRoomAccessVerifyApplication.link.memberlist.member" + i16 + ".nickname");
                if (str14 == null) {
                    str14 = "";
                }
                linkedList5.add(str14);
                String str15 = (String) map.get(".sysmsg.NewXmlChatRoomAccessVerifyApplication.link.memberlist.member" + i16 + ".headimgurl");
                if (str15 == null) {
                    str15 = "";
                }
                linkedList4.add(str15);
            }
        }
        return true;
    }
}
