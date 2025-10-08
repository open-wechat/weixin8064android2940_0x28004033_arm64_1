package xn4;

import gl.d4;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class m extends gp3.j {

    /* renamed from: d */
    public final int f425635d;

    public m() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "objectId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "objectNonceId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "feedType", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "nickname", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, d4.COL_USERNAME, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "avatar", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "desc", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "mediaCount", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, d4.COL_LOCALID, "", 3, false, null), com.tencent.mm.protobuf.j.e(0, "authIconType", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "authIconUrl", "", 1, false, null), com.tencent.mm.protobuf.j.d(0, "mediaList", "media", 8, true, n.class, null), com.tencent.mm.protobuf.j.d(0, "megaVideo", "", 8, false, o.class, null), com.tencent.mm.protobuf.j.e(0, "bizUsername", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "bizNickname", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "bizAvatar", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "bizUsernameV2", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "bizAuthIconType", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "bizAuthIconUrl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "coverEffectType", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "coverEffectText", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "finderForwardSource", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "contactJumpInfoStr", "", 1, false, null), com.tencent.mm.protobuf.j.d(0, "newlifeShareExtInfo", "", 8, false, d.class, null), com.tencent.mm.protobuf.j.e(0, "sourceCommentScene", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "finderShareExtInfo", "", 1, false, null)});
        this.f425635d = iAppendAttrs;
        super.set__serialName("RecordFinderFeedItem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", "", 0, "", "", "", "", 0, 0L, 0, "", new LinkedList(), null, "", "", "", "", 0, "", 0, "", "", "", null, 0, ""});
    }

    public String A() {
        return super.getString(this.f425635d + 0);
    }

    public int B() {
        return super.getInteger(this.f425635d + 24);
    }

    public void C(int i16) {
        super.set(this.f425635d + 9, Integer.valueOf(i16));
    }

    public void D(String str) {
        super.set(this.f425635d + 10, str);
    }

    public void E(String str) {
        super.set(this.f425635d + 5, str);
    }

    public void G(int i16) {
        super.set(this.f425635d + 17, Integer.valueOf(i16));
    }

    public void H(String str) {
        super.set(this.f425635d + 18, str);
    }

    public void J(String str) {
        super.set(this.f425635d + 15, str);
    }

    public void K(String str) {
        super.set(this.f425635d + 14, str);
    }

    public void L(String str) {
        super.set(this.f425635d + 13, str);
    }

    public void M(String str) {
        super.set(this.f425635d + 16, str);
    }

    public void O(String str) {
        super.set(this.f425635d + 22, str);
    }

    public void P(String str) {
        super.set(this.f425635d + 20, str);
    }

    public void Q(int i16) {
        super.set(this.f425635d + 19, Integer.valueOf(i16));
    }

    public void R(String str) {
        super.set(this.f425635d + 6, str);
    }

    public void S(int i16) {
        super.set(this.f425635d + 2, Integer.valueOf(i16));
    }

    public void U(String str) {
        super.set(this.f425635d + 21, str);
    }

    public void W(String str) {
        super.set(this.f425635d + 25, str);
    }

    public void X(long j16) {
        super.set(this.f425635d + 8, Long.valueOf(j16));
    }

    public void Y(int i16) {
        super.set(this.f425635d + 7, Integer.valueOf(i16));
    }

    public void Z(LinkedList linkedList) {
        super.set(this.f425635d + 11, linkedList);
    }

    public void a0(o oVar) {
        super.set(this.f425635d + 12, oVar);
    }

    public void b0(d dVar) {
        super.set(this.f425635d + 23, dVar);
    }

    public void c0(String str) {
        super.set(this.f425635d + 3, str);
    }

    public void d0(String str) {
        super.set(this.f425635d + 0, str);
    }

    public void e0(String str) {
        super.set(this.f425635d + 1, str);
    }

    public void f0(int i16) {
        super.set(this.f425635d + 24, Integer.valueOf(i16));
    }

    public void g0(String str) {
        super.set(this.f425635d + 4, str);
    }

    public int getAuthIconType() {
        return super.getInteger(this.f425635d + 9);
    }

    public String getAuthIconUrl() {
        return super.getString(this.f425635d + 10);
    }

    public String getNickname() {
        return super.getString(this.f425635d + 3);
    }

    public String getObjectNonceId() {
        return super.getString(this.f425635d + 1);
    }

    public String getUsername() {
        return super.getString(this.f425635d + 4);
    }

    public String k() {
        return super.getString(this.f425635d + 5);
    }

    public int m() {
        return super.getInteger(this.f425635d + 17);
    }

    public String o() {
        return super.getString(this.f425635d + 18);
    }

    public String p() {
        return super.getString(this.f425635d + 15);
    }

    public String r() {
        return super.getString(this.f425635d + 16);
    }

    public String s() {
        return super.getString(this.f425635d + 6);
    }

    public int t() {
        return super.getInteger(this.f425635d + 2);
    }

    public long u() {
        return super.getLong(this.f425635d + 8);
    }

    public int w() {
        return super.getInteger(this.f425635d + 7);
    }

    public LinkedList x() {
        return super.getLinkedList(this.f425635d + 11);
    }

    public o y() {
        return (o) super.getCustom(this.f425635d + 12);
    }

    public d z() {
        return (d) super.getCustom(this.f425635d + 23);
    }
}
