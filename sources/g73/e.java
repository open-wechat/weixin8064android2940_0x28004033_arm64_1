package g73;

import com.tencent.mm.protobuf.j;

/* loaded from: classes7.dex */
public class e extends f {

    /* renamed from: e */
    public final int f236586e;

    public e() {
        int iAppendAttrs = super.appendAttrs(new j[]{j.e(0, "imgPath", "", 1, false, null), j.e(0, "thumbImgW", "", 2, false, null), j.e(0, "thumbImgH", "", 2, false, null), j.e(0, "cleanflag", "", 2, false, null), j.e(0, "synchflag", "", 2, false, null)});
        this.f236586e = iAppendAttrs;
        super.set__serialName("simpleimgmsginfo");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", 0, 0, 0, 0});
    }

    public int k() {
        return super.getInteger(this.f236586e + 3);
    }

    public String m() {
        return super.getString(this.f236586e + 0);
    }

    public int o() {
        return super.getInteger(this.f236586e + 2);
    }

    public int p() {
        return super.getInteger(this.f236586e + 1);
    }

    public void r(int i16) {
        super.set(this.f236586e + 3, Integer.valueOf(i16));
    }

    public void s(String str) {
        super.set(this.f236586e + 0, str);
    }

    public void t(int i16) {
        super.set(this.f236586e + 4, Integer.valueOf(i16));
    }

    public void u(int i16) {
        super.set(this.f236586e + 2, Integer.valueOf(i16));
    }

    public void w(int i16) {
        super.set(this.f236586e + 1, Integer.valueOf(i16));
    }
}
