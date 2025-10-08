package g32;

import com.tencent.mm.autogen.events.FinderLiveNoticeStateEvent;
import dl.rb;
import dz0.pa;
import java.util.LinkedList;
import java.util.Map;
import wq4.al2;
import wq4.aq0;
import wq4.zp0;

/* loaded from: classes2.dex */
public final class s4 extends qp2.u {

    /* renamed from: g */
    public final String f235709g;

    /* renamed from: h */
    public final String f235710h;

    /* renamed from: i */
    public final int f235711i;

    /* renamed from: m */
    public final com.tencent.mm.modelbase.o f235712m;

    /* renamed from: n */
    public com.tencent.mm.modelbase.u0 f235713n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s4(String userName, String noticeId, int i16, al2 al2Var, String str, Integer num, Long l16, Integer num2, String str2, String str3, com.tencent.mm.protobuf.g gVar, LinkedList linkedList, String str4, int i17, kotlin.jvm.internal.i iVar) {
        String str5;
        String str6;
        long jLongValue;
        com.tencent.mm.protobuf.g gVar2;
        int integer;
        super(al2Var);
        String str7 = (i17 & 16) != 0 ? "" : str;
        Integer num3 = (i17 & 32) != 0 ? -1 : num;
        Long l17 = (i17 & 64) != 0 ? -1L : l16;
        Integer num4 = (i17 & 128) != 0 ? 0 : num2;
        String str8 = (i17 & 256) != 0 ? "" : str2;
        String fromQrcode = (i17 & 512) != 0 ? "" : str3;
        com.tencent.mm.protobuf.g gVar3 = (i17 & 1024) != 0 ? null : gVar;
        LinkedList noticeTypeList = (i17 & 2048) != 0 ? new LinkedList() : linkedList;
        String gmsgId = (i17 & 4096) != 0 ? "" : str4;
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(noticeId, "noticeId");
        kotlin.jvm.internal.o.g(fromQrcode, "fromQrcode");
        kotlin.jvm.internal.o.g(noticeTypeList, "noticeTypeList");
        kotlin.jvm.internal.o.g(gmsgId, "gmsgId");
        this.f235709g = userName;
        this.f235710h = noticeId;
        this.f235711i = i16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        String str9 = gmsgId;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderaudiencereservelive";
        lVar.f66577d = 6276;
        zp0 zp0Var = new zp0();
        int iIntValue = num3 != null ? num3.intValue() : -1;
        int iIntValue2 = num4 != null ? num4.intValue() : 0;
        pa paVar = (pa) bv4.n0.c(pa.class);
        if (l17 != null) {
            str5 = "";
            str6 = fromQrcode;
            jLongValue = l17.longValue();
        } else {
            str5 = "";
            str6 = fromQrcode;
            jLongValue = -1;
        }
        if (al2Var != null) {
            gVar2 = gVar3;
            integer = al2Var.getInteger(5);
        } else {
            gVar2 = gVar3;
            integer = 0;
        }
        String strBa = ((dz0.d2) paVar).Ba(jLongValue, integer);
        int integer2 = al2Var != null ? al2Var.getInteger(8) : 0;
        String str10 = str6;
        g4.a(zp0Var, userName, noticeId, i16, l17 != null ? l17.longValue() : 0L, null, str7, iIntValue, integer2, strBa, str8 == null ? str5 : str8, iIntValue2, str10, noticeTypeList, str9, 16, null);
        zp0Var.set(14, gVar2);
        aq0 aq0Var = new aq0();
        lVar.f66574a = zp0Var;
        lVar.f66575b = aq0Var;
        this.f235712m = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.com.tencent.mm.plugin.finder.cgi.NetSceneAudienceReserveLive", "com.tencent.mm.plugin.finder.cgi.NetSceneAudienceReserveLive init userName:" + userName + ", noticeId:" + noticeId + " ,optype:" + i16 + " ,promoToken:" + str7 + ",scene:" + num3 + ", fromQrcode = " + str10 + ", live_cookies:" + zp0Var.getByteString(14), null);
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.com.tencent.mm.plugin.finder.cgi.NetSceneAudienceReserveLive", "errType " + i17 + ", errCode " + i18 + ", errMsg " + str, null);
        com.tencent.mm.modelbase.u0 u0Var = this.f235713n;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
        if (i17 == 0 && i18 == 0) {
            String username = this.f235709g;
            int i19 = this.f235711i;
            if (i19 == 3 || i19 == 4) {
                pp2.y6 y6Var = (pp2.y6) bv4.n0.c(pp2.y6.class);
                int i26 = i19 == 3 ? 1 : 0;
                v52.j1 j1Var = (v52.j1) y6Var;
                j1Var.getClass();
                kotlin.jvm.internal.o.g(username, "username");
                for (Map.Entry entry : j1Var.f378517e.entrySet()) {
                    if (kotlin.jvm.internal.o.b(((v52.h1) entry.getKey()).f378492a, username)) {
                        ((v52.i1) entry.getValue()).f378504a.set(1, Integer.valueOf(i26 ^ 1));
                    }
                }
            } else {
                ((v52.j1) ((pp2.y6) bv4.n0.c(pp2.y6.class))).aa(username, this.f235710h, i19 == 1);
            }
            FinderLiveNoticeStateEvent finderLiveNoticeStateEvent = new FinderLiveNoticeStateEvent();
            rb rbVar = finderLiveNoticeStateEvent.f51633g;
            rbVar.getClass();
            rbVar.getClass();
            finderLiveNoticeStateEvent.e();
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235713n = u0Var;
        com.tencent.mm.modelbase.o oVar = this.f235712m;
        if (oVar != null) {
            return dispatch(sVar, oVar, this);
        }
        kotlin.jvm.internal.o.o("rr");
        throw null;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 6276;
    }
}
