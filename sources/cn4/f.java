package cn4;

/* loaded from: classes6.dex */
public class f extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f25511d;

    public f() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "url", "", 1, false, null)});
        this.f25511d = iAppendAttrs;
        super.set__serialName("html5_info");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{""});
    }

    public String getUrl() {
        return super.getString(this.f25511d + 0);
    }
}
