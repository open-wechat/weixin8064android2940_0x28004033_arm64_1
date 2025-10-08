package un4;

/* loaded from: classes6.dex */
public class j extends gp3.j {

    /* renamed from: d */
    public final int f374431d;

    public j() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "ImgSourceUrl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "BizType", "", 2, false, null)});
        this.f374431d = iAppendAttrs;
        super.set__serialName("ImgSourceInfo");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null, 0});
    }

    public int k() {
        return super.getInteger(this.f374431d + 1);
    }

    public String m() {
        return super.getString(this.f374431d + 0);
    }

    public void o(int i16) {
        super.set(this.f374431d + 1, Integer.valueOf(i16));
    }

    public void p(String str) {
        super.set(this.f374431d + 0, str);
    }
}
