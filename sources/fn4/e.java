package fn4;

import gp3.j;

/* loaded from: classes7.dex */
public class e extends j {

    /* renamed from: d, reason: collision with root package name */
    public final int f232242d;

    public e() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "cdnthumburl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "cdnthumbmd5", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "cdnthumblength", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "cdnthumbwidth", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "cdnthumbheight", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "cdnthumbaeskey", "", 1, false, null)});
        this.f232242d = iAppendAttrs;
        super.set__serialName("OldImageCDNInfo");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", "", 0, 0, 0, ""});
    }

    public String k() {
        return super.getString(this.f232242d + 5);
    }

    public int m() {
        return super.getInteger(this.f232242d + 4);
    }

    public int o() {
        return super.getInteger(this.f232242d + 2);
    }

    public String p() {
        return super.getString(this.f232242d + 1);
    }

    public String r() {
        return super.getString(this.f232242d + 0);
    }

    public int s() {
        return super.getInteger(this.f232242d + 3);
    }

    public void t(String str) {
        super.set(this.f232242d + 5, str);
    }

    public void u(int i16) {
        super.set(this.f232242d + 4, Integer.valueOf(i16));
    }

    public void w(int i16) {
        super.set(this.f232242d + 2, Integer.valueOf(i16));
    }

    public void x(String str) {
        super.set(this.f232242d + 1, str);
    }

    public void y(String str) {
        super.set(this.f232242d + 0, str);
    }

    public void z(int i16) {
        super.set(this.f232242d + 3, Integer.valueOf(i16));
    }
}
