package xn4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes7.dex */
public class f extends gp3.j {

    /* renamed from: d */
    public final int f425625d;

    public f() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, TPReportKeys.Common.COMMON_VID, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "srcusername", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "srcdisplayname", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "cover", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "itemshowtype", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "ispaysubscribe", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "nativepage", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "width", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "height", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "pubtime", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "duration", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "funcflag", "", 2, false, null)});
        this.f425625d = iAppendAttrs;
        super.set__serialName("appmsgshareitem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", "", "", "", 0, 0, 0, 0, 0, 0, 0, 0});
    }

    public void A(String str) {
        super.set(this.f425625d + 0, str);
    }

    public void B(int i16) {
        super.set(this.f425625d + 8, Integer.valueOf(i16));
    }

    public void C(int i16) {
        super.set(this.f425625d + 7, Integer.valueOf(i16));
    }

    public int k() {
        return super.getInteger(this.f425625d + 4);
    }

    public int m() {
        return super.getInteger(this.f425625d + 6);
    }

    public String o() {
        return super.getString(this.f425625d + 1);
    }

    public void p(String str) {
        super.set(this.f425625d + 3, str);
    }

    public void r(int i16) {
        super.set(this.f425625d + 10, Integer.valueOf(i16));
    }

    public void s(int i16) {
        super.set(this.f425625d + 11, Integer.valueOf(i16));
    }

    public void t(int i16) {
        super.set(this.f425625d + 4, Integer.valueOf(i16));
    }

    public void u(int i16) {
        super.set(this.f425625d + 6, Integer.valueOf(i16));
    }

    public void w(int i16) {
        super.set(this.f425625d + 5, Integer.valueOf(i16));
    }

    public void x(int i16) {
        super.set(this.f425625d + 9, Integer.valueOf(i16));
    }

    public void y(String str) {
        super.set(this.f425625d + 2, str);
    }

    public void z(String str) {
        super.set(this.f425625d + 1, str);
    }
}
