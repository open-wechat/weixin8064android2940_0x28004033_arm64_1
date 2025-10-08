package xn4;

/* loaded from: classes10.dex */
public class j extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f425632d;

    public j() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "md5", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "uiemoticontype", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "uigametype", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "uigamecontent", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "productid", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "designerid", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "cdnurlstring", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "encrypturlstring", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "aeskey", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "externurl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "externmd5", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "tpurlstring", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "authkey", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "activityid", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "linkid", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "thumbimgurl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "showrewardtips", "", 7, false, null), com.tencent.mm.protobuf.j.e(0, "uiemoticonwidth", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "uiemoticonheight", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "attachedtext", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "attachedtextcolor", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "lensid", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "emoticonsvrdescstr", "", 1, false, null)});
        this.f425632d = iAppendAttrs;
        super.set__serialName("RecordEmojiItem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", 0, 0, "", "", "", "", "", "", "", "", "", "", "", "", "", Boolean.FALSE, 0, 0, "", "", "", ""});
    }

    public String getAesKey() {
        return super.getString(this.f425632d + 8);
    }

    public String getAttachedText() {
        return super.getString(this.f425632d + 19);
    }

    public String getAttachedTextColor() {
        return super.getString(this.f425632d + 20);
    }

    public String getExternMd5() {
        return super.getString(this.f425632d + 10);
    }

    public String getExternUrl() {
        return super.getString(this.f425632d + 9);
    }

    public String getLensId() {
        return super.getString(this.f425632d + 21);
    }

    public String getMd5() {
        return super.getString(this.f425632d + 0);
    }

    public String k() {
        return super.getString(this.f425632d + 13);
    }

    public String m() {
        return super.getString(this.f425632d + 12);
    }

    public String o() {
        return super.getString(this.f425632d + 6);
    }

    public String p() {
        return super.getString(this.f425632d + 5);
    }

    public String r() {
        return super.getString(this.f425632d + 7);
    }

    public String s() {
        return super.getString(this.f425632d + 15);
    }

    public String t() {
        return super.getString(this.f425632d + 11);
    }

    public int u() {
        return super.getInteger(this.f425632d + 18);
    }

    public int w() {
        return super.getInteger(this.f425632d + 1);
    }

    public int x() {
        return super.getInteger(this.f425632d + 17);
    }
}
