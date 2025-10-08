package xn4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes7.dex */
public class g extends gp3.j {

    /* renamed from: d */
    public final int f425627d;

    public g() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, TPReportKeys.Common.COMMON_VID, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "videourl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "mpurl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "bizusrname", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "biznickname", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "thumburl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "thumbwidth", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "thumbheight", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "duration", "", 2, false, null)});
        this.f425627d = iAppendAttrs;
        super.set__serialName("RecordBrandMpVideoItem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", "", "", "", "", "", 0, 0, 0});
    }

    public void A(String str) {
        super.set(this.f425627d + 1, str);
    }

    public String getBizNickname() {
        return super.getString(this.f425627d + 4);
    }

    public String getBizUsername() {
        return super.getString(this.f425627d + 3);
    }

    public int getThumbHeight() {
        return super.getInteger(this.f425627d + 7);
    }

    public String getThumbUrl() {
        return super.getString(this.f425627d + 5);
    }

    public int getThumbWidth() {
        return super.getInteger(this.f425627d + 6);
    }

    public int k() {
        return super.getInteger(this.f425627d + 8);
    }

    public String m() {
        return super.getString(this.f425627d + 2);
    }

    public String o() {
        return super.getString(this.f425627d + 0);
    }

    public String p() {
        return super.getString(this.f425627d + 1);
    }

    public void r(String str) {
        super.set(this.f425627d + 4, str);
    }

    public void s(String str) {
        super.set(this.f425627d + 3, str);
    }

    public void t(int i16) {
        super.set(this.f425627d + 8, Integer.valueOf(i16));
    }

    public void u(String str) {
        super.set(this.f425627d + 2, str);
    }

    public void w(int i16) {
        super.set(this.f425627d + 7, Integer.valueOf(i16));
    }

    public void x(String str) {
        super.set(this.f425627d + 5, str);
    }

    public void y(int i16) {
        super.set(this.f425627d + 6, Integer.valueOf(i16));
    }

    public void z(String str) {
        super.set(this.f425627d + 0, str);
    }
}
