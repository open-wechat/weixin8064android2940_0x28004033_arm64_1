package rn4;

import com.tencent.mm.protobuf.j;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gl.d4;

/* loaded from: classes7.dex */
public class a extends qn4.a {

    /* renamed from: d, reason: collision with root package name */
    public final int f347588d;

    public a() {
        int iAppendAttrs = super.appendAttrs(new j[]{j.a(0, "bigheadimgurl", "", 1, false, null), j.a(0, "smallheadimgurl", "", 1, false, null), j.a(0, d4.COL_USERNAME, "", 1, false, null), j.a(0, "fromusername", "", 1, false, null), j.a(0, "nickname", "", 1, false, null), j.a(0, "fromnickname", "", 1, false, null), j.a(0, "fullpy", "", 1, false, null), j.a(0, "shortpy", "", 1, false, null), j.a(0, "alias", "", 1, false, null), j.a(0, "qqnum", "", 1, false, null), j.a(0, "mhash", "", 1, false, null), j.a(0, "mfullhash", "", 1, false, null), j.a(0, "qqnickname", "", 1, false, null), j.a(0, "qqremark", "", 1, false, null), j.a(0, "imagestatus", "", 2, false, null), j.a(0, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "", 2, false, null), j.a(0, "province", "", 1, false, null), j.a(0, "city", "", 1, false, null), j.a(0, "sign", "", 1, false, null), j.a(0, "percard", "", 2, false, null), j.a(0, "sex", "", 2, false, null), j.a(0, "certflag", "", 2, false, null), j.a(0, "certinfo", "", 1, false, null), j.a(0, "certinfoext", "", 1, false, null), j.a(0, "brandIconUrl", "", 1, false, null), j.a(0, "brandHomeUrl", "", 1, false, null), j.a(0, "brandSubscriptConfigUrl", "", 1, false, null), j.a(0, "brandFlags", "", 2, false, null), j.a(0, "regionCode", "", 1, false, null), j.a(0, "biznamecardinfo", "", 1, false, null), j.a(0, "antispamticket", "", 1, false, null), j.a(0, "wechatid", "", 1, false, null), j.a(0, "openimappid", "", 1, false, null), j.a(0, "openimdesc", "", 1, false, null), j.a(0, "openimdescicon", "", 1, false, null), j.a(0, "brandType", "", 2, false, null), j.a(0, "intelligenceusername", "", 1, false, null)});
        this.f347588d = iAppendAttrs;
        super.set__serialName("msg");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", "", "", "", "", "", "", "", "", "", "", "", "", "", 0, 0, "", "", "", 0, 0, 0, "", "", "", "", "", 0, "", "", "", "", "", "", "", 0, ""});
    }

    public String A() {
        return super.getString(this.f347588d + 1);
    }

    public String B() {
        return super.getString(this.f347588d + 31);
    }

    public String getFromUsername() {
        return super.getString(this.f347588d + 3);
    }

    public String getNickname() {
        return super.getString(this.f347588d + 4);
    }

    public String getUsername() {
        return super.getString(this.f347588d + 2);
    }

    public String k() {
        return super.getString(this.f347588d + 8);
    }

    public String m() {
        return super.getString(this.f347588d + 0);
    }

    public String o() {
        return super.getString(this.f347588d + 24);
    }

    public int p() {
        return super.getInteger(this.f347588d + 35);
    }

    public int r() {
        return super.getInteger(this.f347588d + 21);
    }

    public String s() {
        return super.getString(this.f347588d + 22);
    }

    public String t() {
        return super.getString(this.f347588d + 5);
    }

    public int u() {
        return super.getInteger(this.f347588d + 14);
    }

    public String w() {
        return super.getString(this.f347588d + 36);
    }

    public String x() {
        return super.getString(this.f347588d + 32);
    }

    public String y() {
        return super.getString(this.f347588d + 33);
    }

    public String z() {
        return super.getString(this.f347588d + 34);
    }
}
