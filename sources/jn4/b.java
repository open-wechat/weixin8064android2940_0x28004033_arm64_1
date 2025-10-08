package jn4;

/* loaded from: classes7.dex */
public class b extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f281528d;

    public b() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "mvObjectId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "mvNonceId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "mvMakerFinderNickname", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "mvIdentification", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "mvExtInfo", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "mvOperationUrl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "appIdForSourceDisplay", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "mvCoverUrl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "mvSingerName", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "mvAlbumName", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "mvMusicGenre", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "mvIssueDate", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "musicDuration", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "mid", "", 1, false, null)});
        this.f281528d = iAppendAttrs;
        super.set__serialName("musicShareItem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null, null, null, null, null, null, null, null, null, null, null, null, 0, null});
    }

    public String A() {
        return super.getString(this.f281528d + 8);
    }

    public void B(int i16) {
        super.set(this.f281528d + 12, Integer.valueOf(i16));
    }

    public void C(String str) {
        super.set(this.f281528d + 9, str);
    }

    public void D(String str) {
        super.set(this.f281528d + 11, str);
    }

    public void E(String str) {
        super.set(this.f281528d + 10, str);
    }

    public void G(String str) {
        super.set(this.f281528d + 8, str);
    }

    public String k() {
        return super.getString(this.f281528d + 13);
    }

    public int m() {
        return super.getInteger(this.f281528d + 12);
    }

    public String o() {
        return super.getString(this.f281528d + 9);
    }

    public String p() {
        return super.getString(this.f281528d + 7);
    }

    public String r() {
        return super.getString(this.f281528d + 4);
    }

    public String s() {
        return super.getString(this.f281528d + 3);
    }

    public String t() {
        return super.getString(this.f281528d + 11);
    }

    public String u() {
        return super.getString(this.f281528d + 2);
    }

    public String w() {
        return super.getString(this.f281528d + 10);
    }

    public String x() {
        return super.getString(this.f281528d + 1);
    }

    public String y() {
        return super.getString(this.f281528d + 0);
    }

    public String z() {
        return super.getString(this.f281528d + 5);
    }
}
