package xn4;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;

/* loaded from: classes7.dex */
public class k extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f425633d;

    public k() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "feedCount", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "collectionTopicType", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "paidCollectionType", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, oa.b.PRICE, "", 2, false, null), com.tencent.mm.protobuf.j.e(0, FFmpegMetadataRetriever.METADATA_KEY_TITLE, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "collectionId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "thumbUrl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "collectionDesc", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "authorUsername", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "nickname", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "avatarURL", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "authIconURL", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "authIconType", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "sourceCommentScene", "", 2, false, null)});
        this.f425633d = iAppendAttrs;
        super.set__serialName("RecordFinderCollectionItem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0, 0, 0, 0, "", "", "", "", "", "", "", "", 0, 0});
    }

    public void A(int i16) {
        super.set(this.f425633d + 1, Integer.valueOf(i16));
    }

    public void B(int i16) {
        super.set(this.f425633d + 0, Integer.valueOf(i16));
    }

    public void C(String str) {
        super.set(this.f425633d + 9, str);
    }

    public void D(int i16) {
        super.set(this.f425633d + 2, Integer.valueOf(i16));
    }

    public void E(int i16) {
        super.set(this.f425633d + 3, Integer.valueOf(i16));
    }

    public void G(String str) {
        super.set(this.f425633d + 6, str);
    }

    public void H(String str) {
        super.set(this.f425633d + 4, str);
    }

    public int getFeedCount() {
        return super.getInteger(this.f425633d + 0);
    }

    public String getNickname() {
        return super.getString(this.f425633d + 9);
    }

    public int getPrice() {
        return super.getInteger(this.f425633d + 3);
    }

    public String getThumbUrl() {
        return super.getString(this.f425633d + 6);
    }

    public String getTitle() {
        return super.getString(this.f425633d + 4);
    }

    public String k() {
        return super.getString(this.f425633d + 8);
    }

    public String m() {
        return super.getString(this.f425633d + 10);
    }

    public String o() {
        return super.getString(this.f425633d + 7);
    }

    public String p() {
        return super.getString(this.f425633d + 5);
    }

    public int r() {
        return super.getInteger(this.f425633d + 1);
    }

    public int s() {
        return super.getInteger(this.f425633d + 2);
    }

    public void t(int i16) {
        super.set(this.f425633d + 12, Integer.valueOf(i16));
    }

    public void u(String str) {
        super.set(this.f425633d + 11, str);
    }

    public void w(String str) {
        super.set(this.f425633d + 8, str);
    }

    public void x(String str) {
        super.set(this.f425633d + 10, str);
    }

    public void y(String str) {
        super.set(this.f425633d + 7, str);
    }

    public void z(String str) {
        super.set(this.f425633d + 5, str);
    }
}
