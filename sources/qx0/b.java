package qx0;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes7.dex */
public class b extends kv0.c {

    /* renamed from: l, reason: collision with root package name */
    public String f340832l;

    /* renamed from: m, reason: collision with root package name */
    public String f340833m;

    /* renamed from: n, reason: collision with root package name */
    public int f340834n;

    /* renamed from: o, reason: collision with root package name */
    public final LinkedList f340835o;

    /* renamed from: p, reason: collision with root package name */
    public final LinkedList f340836p;

    /* renamed from: q, reason: collision with root package name */
    public final LinkedList f340837q;

    /* renamed from: r, reason: collision with root package name */
    public final LinkedList f340838r;

    /* renamed from: s, reason: collision with root package name */
    public final LinkedList f340839s;

    /* renamed from: t, reason: collision with root package name */
    public String f340840t;

    /* renamed from: u, reason: collision with root package name */
    public String f340841u;

    /* renamed from: v, reason: collision with root package name */
    public String f340842v;

    /* renamed from: w, reason: collision with root package name */
    public String f340843w;

    /* renamed from: x, reason: collision with root package name */
    public String f340844x;

    /* renamed from: y, reason: collision with root package name */
    public String f340845y;

    public b(Map map, i8 i8Var) {
        super(map, i8Var);
        this.f340835o = new LinkedList();
        this.f340836p = new LinkedList();
        this.f340837q = new LinkedList();
        this.f340838r = new LinkedList();
        this.f340839s = new LinkedList();
        this.f340840t = null;
        this.f340841u = null;
        this.f340842v = null;
        this.f340843w = null;
        this.f340844x = null;
        this.f340845y = null;
    }

    @Override // kv0.c
    public boolean b() {
        Map map = this.f294188a;
        if (map == null) {
            m2.e("MicroMsg.OpenIMChatRoomAddChatRoomMemberApplicationNewXmlMsg", "[parseXml] values == null ", null);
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
        m2.j("MicroMsg.OpenIMChatRoomAddChatRoomMemberApplicationNewXmlMsg", "[parseXml] type:%s, values size:%s", objArr);
        if (x8.K0(this.f294191d) || !this.f294191d.equalsIgnoreCase("NewXmlOpenIMChatRoomAddChatRoomMemberApplication")) {
            Object[] objArr2 = new Object[1];
            String str2 = this.f294191d;
            objArr2[0] = str2 != null ? str2 : "";
            m2.e("MicroMsg.OpenIMChatRoomAddChatRoomMemberApplicationNewXmlMsg", "[parseXml] type err :%s", objArr2);
            return false;
        }
        this.f340832l = (String) map.get(".sysmsg.NewXmlOpenIMChatRoomAddChatRoomMemberApplication.RoomName");
        if (map.containsKey(".sysmsg.NewXmlOpenIMChatRoomAddChatRoomMemberApplication.link.text")) {
            String str3 = (String) map.get(".sysmsg.NewXmlOpenIMChatRoomAddChatRoomMemberApplication.link.text");
            if (str3 == null) {
                str3 = "";
            }
            this.f340844x = str3;
        }
        if (map.containsKey(".sysmsg.NewXmlOpenIMChatRoomAddChatRoomMemberApplication.link.inviter.username")) {
            String str4 = (String) map.get(".sysmsg.NewXmlOpenIMChatRoomAddChatRoomMemberApplication.link.inviter.username");
            if (str4 == null) {
                str4 = "";
            }
            this.f340840t = str4;
        }
        if (map.containsKey(".sysmsg.NewXmlOpenIMChatRoomAddChatRoomMemberApplication.link.inviter.appid")) {
            String str5 = (String) map.get(".sysmsg.NewXmlOpenIMChatRoomAddChatRoomMemberApplication.link.inviter.appid");
            if (str5 == null) {
                str5 = "";
            }
            this.f340841u = str5;
        }
        if (map.containsKey(".sysmsg.NewXmlOpenIMChatRoomAddChatRoomMemberApplication.link.inviter.descid")) {
            String str6 = (String) map.get(".sysmsg.NewXmlOpenIMChatRoomAddChatRoomMemberApplication.link.inviter.descid");
            if (str6 == null) {
                str6 = "";
            }
            this.f340842v = str6;
        }
        if (map.containsKey(".sysmsg.NewXmlOpenIMChatRoomAddChatRoomMemberApplication.link.invitationreason")) {
            String str7 = (String) map.get(".sysmsg.NewXmlOpenIMChatRoomAddChatRoomMemberApplication.link.invitationreason");
            if (str7 == null) {
                str7 = "";
            }
            this.f340843w = str7;
        }
        if (map.containsKey(kv0.c.f294186j)) {
            String str8 = (String) map.get(kv0.c.f294186j);
            if (str8 == null) {
                str8 = "";
            }
            this.f340845y = str8;
        }
        if (map.containsKey(".sysmsg.NewXmlOpenIMChatRoomAddChatRoomMemberApplication.link.ticket")) {
            this.f340833m = (String) map.get(".sysmsg.NewXmlOpenIMChatRoomAddChatRoomMemberApplication.link.ticket");
        }
        if (map.containsKey(".sysmsg.NewXmlOpenIMChatRoomAddChatRoomMemberApplication.link.memberlist.memberlistsize")) {
            this.f340834n = x8.O((String) map.get(".sysmsg.NewXmlOpenIMChatRoomAddChatRoomMemberApplication.link.memberlist.memberlistsize"), 0);
        }
        boolean zK2 = this.f294189b.K2();
        LinkedList linkedList = this.f294196i;
        LinkedList linkedList2 = this.f294195h;
        LinkedList linkedList3 = this.f294194g;
        if (zK2) {
            linkedList3.clear();
            linkedList2.clear();
            linkedList.clear();
            String str9 = this.f340845y + " ";
            this.f294190c = str9;
            linkedList2.add(Integer.valueOf(str9.length()));
            linkedList3.add(a3.f181960a.getString(R.string.f48107fw3));
            String str10 = this.f294190c + a3.f181960a.getString(R.string.f48107fw3);
            this.f294190c = str10;
            linkedList.add(Integer.valueOf(str10.length()));
        } else {
            linkedList2.add(Integer.valueOf(this.f340845y.length()));
            linkedList3.add(this.f340844x);
            String str11 = this.f340845y + this.f340844x;
            this.f294190c = str11;
            linkedList.add(Integer.valueOf(str11.length()));
        }
        for (int i16 = 0; i16 < this.f340834n; i16++) {
            LinkedList linkedList4 = this.f340839s;
            LinkedList linkedList5 = this.f340837q;
            LinkedList linkedList6 = this.f340838r;
            LinkedList linkedList7 = this.f340836p;
            LinkedList linkedList8 = this.f340835o;
            if (i16 == 0) {
                String str12 = (String) map.get(".sysmsg.NewXmlOpenIMChatRoomAddChatRoomMemberApplication.link.memberlist.member.username");
                if (str12 == null) {
                    str12 = "";
                }
                linkedList8.add(str12);
                String str13 = (String) map.get(".sysmsg.NewXmlOpenIMChatRoomAddChatRoomMemberApplication.link.memberlist.member.nickname");
                if (str13 == null) {
                    str13 = "";
                }
                linkedList7.add(str13);
                String str14 = (String) map.get(".sysmsg.NewXmlOpenIMChatRoomAddChatRoomMemberApplication.link.memberlist.member.descid");
                if (str14 == null) {
                    str14 = "";
                }
                linkedList5.add(str14);
                String str15 = (String) map.get(".sysmsg.NewXmlOpenIMChatRoomAddChatRoomMemberApplication.link.memberlist.member.appid");
                if (str15 == null) {
                    str15 = "";
                }
                linkedList6.add(str15);
                String str16 = (String) map.get(".sysmsg.NewXmlOpenIMChatRoomAddChatRoomMemberApplication.link.memberlist.member.headimgurl");
                if (str16 == null) {
                    str16 = "";
                }
                linkedList4.add(str16);
            } else {
                String str17 = (String) map.get(".sysmsg.NewXmlOpenIMChatRoomAddChatRoomMemberApplication.link.memberlist.member" + i16 + ".username");
                if (str17 == null) {
                    str17 = "";
                }
                linkedList8.add(str17);
                String str18 = (String) map.get(".sysmsg.NewXmlOpenIMChatRoomAddChatRoomMemberApplication.link.memberlist.member" + i16 + ".nickname");
                if (str18 == null) {
                    str18 = "";
                }
                linkedList7.add(str18);
                String str19 = (String) map.get(".sysmsg.NewXmlOpenIMChatRoomAddChatRoomMemberApplication.link.memberlist.member" + i16 + ".appid");
                if (str19 == null) {
                    str19 = "";
                }
                linkedList6.add(str19);
                String str20 = (String) map.get(".sysmsg.NewXmlOpenIMChatRoomAddChatRoomMemberApplication.link.memberlist.member" + i16 + ".descid");
                if (str20 == null) {
                    str20 = "";
                }
                linkedList5.add(str20);
                String str21 = (String) map.get(".sysmsg.NewXmlOpenIMChatRoomAddChatRoomMemberApplication.link.memberlist.member" + i16 + ".headimgurl");
                if (str21 == null) {
                    str21 = "";
                }
                linkedList4.add(str21);
            }
        }
        return true;
    }
}
