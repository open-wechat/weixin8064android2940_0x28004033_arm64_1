package dn4;

/* loaded from: classes7.dex */
public class m extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f215098d;

    public m() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "finderLiveID", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "finderUsername", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "finderObjectID", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "nickname", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "desc", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "finderNonceID", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "headUrl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "extFlag", "", 2, false, null), com.tencent.mm.protobuf.j.d(0, "media", "", 8, false, n.class, null), com.tencent.mm.protobuf.j.e(0, "liveStatus", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "sourceType", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "liveSourceTypeStr", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "ecSource", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "authIconType", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "authIconTypeStr", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "authIconUrl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "bindType", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "bizUsername", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "bizNickname", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "chargeFlag", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "liveNickname", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "liveUsername", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "byPassInfoString", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "relayIndex", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "eventNickname", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "eventHeadUrl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "eventId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "participantIdentity", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "eventStatus", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "streamStatus", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "coverEffectType", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "coverEffectText", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "replayStatus", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "tailTagURL", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "liveFlag", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "lastGMsgID", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "enterSessionId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "shareScene", "", 2, false, null), com.tencent.mm.protobuf.j.d(0, "instantDiscountActivityExtra", "", 8, false, o.class, null), com.tencent.mm.protobuf.j.e(0, "chatroomId", "", 1, false, null)});
        this.f215098d = iAppendAttrs;
        super.set__serialName("finderLive");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", null, null, null, null, null, null, 0, null, 0, 0, 0, null, 0, null, null, 0, null, null, 0, null, null, null, null, null, null, null, null, null, null, 0, null, 0, null, 0, null, null, 0, null, ""});
    }

    public String A() {
        return super.getString(this.f215098d + 24);
    }

    public String B() {
        return super.getString(this.f215098d + 28);
    }

    public String C() {
        return super.getString(this.f215098d + 0);
    }

    public String D() {
        return super.getString(this.f215098d + 5);
    }

    public String E() {
        return super.getString(this.f215098d + 2);
    }

    public o G() {
        return (o) super.getCustom(this.f215098d + 38);
    }

    public String H() {
        return super.getString(this.f215098d + 35);
    }

    public int J() {
        return super.getInteger(this.f215098d + 34);
    }

    public String K() {
        return super.getString(this.f215098d + 20);
    }

    public int L() {
        return super.getInteger(this.f215098d + 11);
    }

    public String M() {
        return super.getString(this.f215098d + 21);
    }

    public n O() {
        return (n) super.getCustom(this.f215098d + 8);
    }

    public String P() {
        return super.getString(this.f215098d + 27);
    }

    public String Q() {
        return super.getString(this.f215098d + 23);
    }

    public int R() {
        return super.getInteger(this.f215098d + 32);
    }

    public int S() {
        return super.getInteger(this.f215098d + 37);
    }

    public String U() {
        return super.getString(this.f215098d + 29);
    }

    public String W() {
        return super.getString(this.f215098d + 33);
    }

    public void X(int i16) {
        super.set(this.f215098d + 13, Integer.valueOf(i16));
    }

    public void Y(int i16) {
        super.set(this.f215098d + 9, Integer.valueOf(i16));
    }

    public void Z(int i16) {
        super.set(this.f215098d + 10, Integer.valueOf(i16));
    }

    public int getAuthIconType() {
        return super.getInteger(this.f215098d + 13);
    }

    public String getAuthIconUrl() {
        return super.getString(this.f215098d + 15);
    }

    public String getBizNickname() {
        return super.getString(this.f215098d + 18);
    }

    public String getBizUsername() {
        return super.getString(this.f215098d + 17);
    }

    public int getExtFlag() {
        return super.getInteger(this.f215098d + 7);
    }

    public String getFinderUsername() {
        return super.getString(this.f215098d + 1);
    }

    public String getHeadUrl() {
        return super.getString(this.f215098d + 6);
    }

    public int getLiveStatus() {
        return super.getInteger(this.f215098d + 9);
    }

    public String getNickname() {
        return super.getString(this.f215098d + 3);
    }

    public int getSourceType() {
        return super.getInteger(this.f215098d + 10);
    }

    public String k() {
        return super.getString(this.f215098d + 14);
    }

    public int m() {
        return super.getInteger(this.f215098d + 16);
    }

    public String o() {
        return super.getString(this.f215098d + 22);
    }

    public int p() {
        return super.getInteger(this.f215098d + 19);
    }

    public String r() {
        return super.getString(this.f215098d + 39);
    }

    public String s() {
        return super.getString(this.f215098d + 31);
    }

    public int t() {
        return super.getInteger(this.f215098d + 30);
    }

    public String u() {
        return super.getString(this.f215098d + 4);
    }

    public String w() {
        return super.getString(this.f215098d + 12);
    }

    public String x() {
        return super.getString(this.f215098d + 36);
    }

    public String y() {
        return super.getString(this.f215098d + 25);
    }

    public String z() {
        return super.getString(this.f215098d + 26);
    }
}
