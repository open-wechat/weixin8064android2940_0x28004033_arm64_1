package xn4;

/* loaded from: classes7.dex */
public class z extends gp3.j {

    /* renamed from: d */
    public final int f425648d;

    public z() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "mvObjectId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "mvNonceId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "mvCoverUrl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "mvMakerFinderNickname", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "mvSingerName", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "mvAlbumName", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "mvMusicGenre", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "mvIssueDate", "", 3, false, null), com.tencent.mm.protobuf.j.e(0, "mvIdentification", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "musicDuration", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "mvExtInfo", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "mvOperationUrl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "mid", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "listenType", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "appIdForSourceDisplay", "", 1, false, null)});
        this.f425648d = iAppendAttrs;
        super.set__serialName("RecordMusicItem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", "", "", "", "", "", "", 0L, "", 0, "", "", "", 0, ""});
    }

    public void A(String str) {
        super.set(this.f425648d + 2, str);
    }

    public void B(String str) {
        super.set(this.f425648d + 10, str);
    }

    public void C(String str) {
        super.set(this.f425648d + 8, str);
    }

    public void D(long j16) {
        super.set(this.f425648d + 7, Long.valueOf(j16));
    }

    public void E(String str) {
        super.set(this.f425648d + 3, str);
    }

    public void G(String str) {
        super.set(this.f425648d + 6, str);
    }

    public void H(String str) {
        super.set(this.f425648d + 1, str);
    }

    public void J(String str) {
        super.set(this.f425648d + 0, str);
    }

    public void K(String str) {
        super.set(this.f425648d + 11, str);
    }

    public void L(String str) {
        super.set(this.f425648d + 4, str);
    }

    public int k() {
        return super.getInteger(this.f425648d + 13);
    }

    public String m() {
        return super.getString(this.f425648d + 12);
    }

    public int o() {
        return super.getInteger(this.f425648d + 9);
    }

    public String p() {
        return super.getString(this.f425648d + 5);
    }

    public String r() {
        return super.getString(this.f425648d + 10);
    }

    public String s() {
        return super.getString(this.f425648d + 8);
    }

    public String t() {
        return super.getString(this.f425648d + 6);
    }

    public String u() {
        return super.getString(this.f425648d + 4);
    }

    public void w(String str) {
        super.set(this.f425648d + 14, str);
    }

    public void x(String str) {
        super.set(this.f425648d + 12, str);
    }

    public void y(int i16) {
        super.set(this.f425648d + 9, Integer.valueOf(i16));
    }

    public void z(String str) {
        super.set(this.f425648d + 5, str);
    }
}
