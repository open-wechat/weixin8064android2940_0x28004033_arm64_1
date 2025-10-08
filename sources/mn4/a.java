package mn4;

import gp3.j;

/* loaded from: classes7.dex */
public class a extends j {

    /* renamed from: d, reason: collision with root package name */
    public final int f306014d;

    public a() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.a(0, "datastatus", "", 2, false, null), com.tencent.mm.protobuf.j.a(0, "dataid", "", 1, false, null), com.tencent.mm.protobuf.j.a(0, "htmlid", "", 1, false, null), com.tencent.mm.protobuf.j.a(0, "datatype", "", 2, false, null), com.tencent.mm.protobuf.j.a(0, "dataillegaltype", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "datatitle", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "datadesc", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "datafmt", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "filetype", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "thumbfiletype", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "cdn_thumbkey", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "cdn_thumburl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "thumbfullmd5", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "thumbhead256md5", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "thumbfullsize", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "thumb_width", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "thumb_height", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "cdn_datakey", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "cdn_dataurl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "fullmd5", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "fullsize", "", 2, false, null)});
        this.f306014d = iAppendAttrs;
        super.set__serialName("dataitem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0, "", "", 0, 0, "", "", "", 0, 0, "", "", "", "", 0, 0, 0, "", "", "", 0});
    }

    public String getMd5() {
        return super.getString(this.f306014d + 19);
    }

    public String k() {
        return super.getString(this.f306014d + 7);
    }

    public String m() {
        return super.getString(this.f306014d + 1);
    }

    public String o() {
        return super.getString(this.f306014d + 5);
    }

    public int p() {
        return super.getInteger(this.f306014d + 3);
    }
}
