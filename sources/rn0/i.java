package rn0;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes7.dex */
public final class i extends h {

    /* renamed from: e, reason: collision with root package name */
    public boolean f347294e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f347295f;

    /* renamed from: g, reason: collision with root package name */
    public double f347296g;

    /* renamed from: b, reason: collision with root package name */
    public String f347291b = "";

    /* renamed from: c, reason: collision with root package name */
    public String f347292c = "";

    /* renamed from: d, reason: collision with root package name */
    public String f347293d = "";

    /* renamed from: h, reason: collision with root package name */
    public String f347297h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f347298i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f347299j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f347300k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f347301l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f347302m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f347303n = "";

    /* renamed from: o, reason: collision with root package name */
    public String f347304o = "";

    @Override // rn0.h
    public h a() {
        i iVar = new i();
        iVar.f347291b = this.f347291b;
        iVar.f347292c = this.f347292c;
        iVar.f347293d = this.f347293d;
        iVar.f347294e = this.f347294e;
        iVar.f347295f = this.f347295f;
        iVar.f347296g = this.f347296g;
        iVar.f347297h = this.f347297h;
        iVar.f347298i = this.f347298i;
        iVar.f347299j = this.f347299j;
        iVar.f347300k = this.f347300k;
        iVar.f347303n = this.f347303n;
        return iVar;
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, q qVar, String str, dm.g gVar, int i16, int i17) {
        if (qVar == null || sb6 == null || qVar.f347435i != 110) {
            return;
        }
        sb6.append("<pocketmoney>");
        StringBuilder sbJ = j(j(i(i(i(sb6, "appid", this.f347291b, false), "apppath", this.f347292c, true), "appquery", this.f347293d, true), "ishalfscreen", this.f347294e), ConstantsKinda.INTENT_LITEAPP_TRANSPARENT, this.f347295f);
        double d16 = this.f347296g;
        if (!(d16 == 0.0d)) {
            sbJ.append("<heightpercent>");
            sbJ.append(d16);
            sbJ.append("</heightpercent>");
        }
        i(i(i(i(i(i(i(i(sbJ, "minversion", this.f347297h, false), "animin", this.f347298i, false), "animout", this.f347299j, false), "extradata", this.f347300k, true), "senderdigest", this.f347301l, false), "receiverdigest", this.f347302m, false), "sourceicon", this.f347303n, true), "paymsgid", this.f347304o, false).append("</pocketmoney>");
    }

    @Override // rn0.h
    public void d(Map map, q qVar) {
        if (map == null) {
            return;
        }
        String str = (String) map.get(".msg.appmsg.pocketmoney.appid");
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        this.f347291b = str;
        String str2 = (String) map.get(".msg.appmsg.pocketmoney.apppath");
        if (str2 == null) {
            str2 = "";
        }
        this.f347292c = str2;
        String str3 = (String) map.get(".msg.appmsg.pocketmoney.appquery");
        if (str3 == null) {
            str3 = "";
        }
        this.f347293d = str3;
        this.f347294e = x8.D1((String) map.get(".msg.appmsg.pocketmoney.ishalfscreen"), 0) == 1;
        this.f347295f = x8.D1((String) map.get(".msg.appmsg.pocketmoney.transparent"), 0) == 1;
        this.f347296g = x8.A1((String) map.get(".msg.appmsg.pocketmoney.heightpercent"));
        String str4 = (String) map.get(".msg.appmsg.pocketmoney.minversion");
        if (str4 == null) {
            str4 = "";
        }
        this.f347297h = str4;
        String str5 = (String) map.get(".msg.appmsg.pocketmoney.animin");
        if (str5 == null) {
            str5 = "";
        }
        this.f347298i = str5;
        String str6 = (String) map.get(".msg.appmsg.pocketmoney.animout");
        if (str6 == null) {
            str6 = "";
        }
        this.f347299j = str6;
        String str7 = (String) map.get(".msg.appmsg.pocketmoney.extradata");
        if (str7 == null) {
            str7 = "";
        }
        this.f347300k = str7;
        String str8 = (String) map.get(".msg.appmsg.pocketmoney.senderdigest");
        if (str8 == null) {
            str8 = "";
        }
        this.f347301l = str8;
        String str9 = (String) map.get(".msg.appmsg.pocketmoney.receiverdigest");
        if (str9 == null) {
            str9 = "";
        }
        this.f347302m = str9;
        String str10 = (String) map.get(".msg.appmsg.pocketmoney.sourceicon");
        if (str10 == null) {
            str10 = "";
        }
        this.f347303n = str10;
        String str11 = (String) map.get(".msg.appmsg.pocketmoney.paymsgid");
        this.f347304o = str11 != null ? str11 : "";
        m2.j("MicroMsg.AppContentPocketMoneyPiece", toString(), null);
    }

    public final String f() {
        return this.f347304o;
    }

    public final String g() {
        return this.f347302m;
    }

    public final String h() {
        return this.f347301l;
    }

    public final StringBuilder i(StringBuilder sb6, String str, String str2, boolean z16) {
        if (str2.length() == 0) {
            return sb6;
        }
        sb6.append("<" + str + '>');
        if (z16) {
            str2 = q.g(str2);
        }
        sb6.append(str2);
        sb6.append("</" + str + '>');
        return sb6;
    }

    public final StringBuilder j(StringBuilder sb6, String str, boolean z16) {
        if (!z16) {
            return sb6;
        }
        sb6.append("<" + str + ">1</" + str + '>');
        return sb6;
    }

    public String toString() {
        return "AppContentPocketMoney,appId=" + this.f347291b + ",appPath=" + this.f347292c + ",appQuery=" + this.f347293d + ",payMsgId=" + this.f347304o;
    }
}
