package un4;

/* loaded from: classes7.dex */
public class f extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f374430d;

    public f() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "searchquery", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "md5", "", 1, false, null)});
        this.f374430d = iAppendAttrs;
        super.set__serialName("emojiitem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", ""});
    }

    public String getMd5() {
        return super.getString(this.f374430d + 1);
    }

    public String k() {
        return super.getString(this.f374430d + 0);
    }

    public void m(String str) {
        super.set(this.f374430d + 1, str);
    }

    public void o(String str) {
        super.set(this.f374430d + 0, str);
    }
}
