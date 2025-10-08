package dn4;

import gl.d4;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class l extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f215097d;

    public l() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "objectId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "objectNonceId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "feedType", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "nickname", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, d4.COL_USERNAME, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "avatar", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "desc", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "mediaCount", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, d4.COL_LOCALID, "", 3, false, null), com.tencent.mm.protobuf.j.e(0, "authIconType", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "authIconUrl", "", 1, false, null), com.tencent.mm.protobuf.j.d(0, "mediaList", "media", 8, true, a.class, null), com.tencent.mm.protobuf.j.d(0, "megaVideo", "", 8, false, p.class, null), com.tencent.mm.protobuf.j.e(0, "bizUsername", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "bizNickname", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "bizAvatar", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "bizUsernameV2", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "bizAuthIconType", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "bizAuthIconUrl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "coverEffectType", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "coverEffectText", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "finderForwardSource", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "contactJumpInfoStr", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "ecSource", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "lastGMsgID", "", 1, false, null), com.tencent.mm.protobuf.j.d(0, "newlifeShareExtInfo", "", 8, false, q.class, null), com.tencent.mm.protobuf.j.e(0, "sourceCommentScene", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "finderShareExtInfo", "", 1, false, null)});
        this.f215097d = iAppendAttrs;
        super.set__serialName("finderFeed");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null, null, 0, null, null, null, null, 0, 0L, 0, null, new LinkedList(), null, null, null, null, null, 0, null, 0, null, null, null, null, null, null, 0, null});
    }

    public String A() {
        return super.getString(this.f215097d + 27);
    }

    public String B() {
        return super.getString(this.f215097d + 24);
    }

    public long C() {
        return super.getLong(this.f215097d + 8);
    }

    public int D() {
        return super.getInteger(this.f215097d + 7);
    }

    public p E() {
        return (p) super.getCustom(this.f215097d + 12);
    }

    public q G() {
        return (q) super.getCustom(this.f215097d + 25);
    }

    public String H() {
        return super.getString(this.f215097d + 0);
    }

    public int J() {
        return super.getInteger(this.f215097d + 26);
    }

    public void K(int i16) {
        super.set(this.f215097d + 9, Integer.valueOf(i16));
    }

    public void L(String str) {
        super.set(this.f215097d + 10, str);
    }

    public void M(String str) {
        super.set(this.f215097d + 5, str);
    }

    public void O(int i16) {
        super.set(this.f215097d + 17, Integer.valueOf(i16));
    }

    public void P(String str) {
        super.set(this.f215097d + 18, str);
    }

    public void Q(String str) {
        super.set(this.f215097d + 15, str);
    }

    public void R(String str) {
        super.set(this.f215097d + 14, str);
    }

    public void S(String str) {
        super.set(this.f215097d + 13, str);
    }

    public void U(String str) {
        super.set(this.f215097d + 16, str);
    }

    public void W(String str) {
        super.set(this.f215097d + 22, str);
    }

    public void X(String str) {
        super.set(this.f215097d + 20, str);
    }

    public void Y(int i16) {
        super.set(this.f215097d + 19, Integer.valueOf(i16));
    }

    public void Z(String str) {
        super.set(this.f215097d + 6, str);
    }

    public void a0(String str) {
        super.set(this.f215097d + 23, str);
    }

    public void b0(int i16) {
        super.set(this.f215097d + 2, Integer.valueOf(i16));
    }

    public void c0(String str) {
        super.set(this.f215097d + 21, str);
    }

    public void d0(String str) {
        super.set(this.f215097d + 27, str);
    }

    public void e0(String str) {
        super.set(this.f215097d + 24, str);
    }

    public void f0(long j16) {
        super.set(this.f215097d + 8, Long.valueOf(j16));
    }

    public void g0(int i16) {
        super.set(this.f215097d + 7, Integer.valueOf(i16));
    }

    public int getAuthIconType() {
        return super.getInteger(this.f215097d + 9);
    }

    public String getAuthIconUrl() {
        return super.getString(this.f215097d + 10);
    }

    public String getBizNickname() {
        return super.getString(this.f215097d + 14);
    }

    public String getBizUsername() {
        return super.getString(this.f215097d + 13);
    }

    public LinkedList getMediaList() {
        return super.getLinkedList(this.f215097d + 11);
    }

    public String getNickname() {
        return super.getString(this.f215097d + 3);
    }

    public String getObjectNonceId() {
        return super.getString(this.f215097d + 1);
    }

    public String getUsername() {
        return super.getString(this.f215097d + 4);
    }

    public void h0(p pVar) {
        super.set(this.f215097d + 12, pVar);
    }

    public void i0(q qVar) {
        super.set(this.f215097d + 25, qVar);
    }

    public void j0(String str) {
        super.set(this.f215097d + 3, str);
    }

    public String k() {
        return super.getString(this.f215097d + 5);
    }

    public void k0(String str) {
        super.set(this.f215097d + 0, str);
    }

    public void l0(String str) {
        super.set(this.f215097d + 1, str);
    }

    public int m() {
        return super.getInteger(this.f215097d + 17);
    }

    public void m0(int i16) {
        super.set(this.f215097d + 26, Integer.valueOf(i16));
    }

    public void n0(String str) {
        super.set(this.f215097d + 4, str);
    }

    public String o() {
        return super.getString(this.f215097d + 18);
    }

    public String p() {
        return super.getString(this.f215097d + 15);
    }

    public String r() {
        return super.getString(this.f215097d + 16);
    }

    public String s() {
        return super.getString(this.f215097d + 22);
    }

    public String t() {
        return super.getString(this.f215097d + 20);
    }

    public int u() {
        return super.getInteger(this.f215097d + 19);
    }

    public String w() {
        return super.getString(this.f215097d + 6);
    }

    public String x() {
        return super.getString(this.f215097d + 23);
    }

    public int y() {
        return super.getInteger(this.f215097d + 2);
    }

    public String z() {
        return super.getString(this.f215097d + 21);
    }
}
