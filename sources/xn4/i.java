package xn4;

/* loaded from: classes7.dex */
public class i extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f425631d;

    public i() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "fromusr", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "realchatname", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "hashusername", "", 1, false, null)});
        this.f425631d = iAppendAttrs;
        super.set__serialName("RecordDataSourceItem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", "", ""});
    }

    public String k() {
        return super.getString(this.f425631d + 0);
    }

    public String m() {
        return super.getString(this.f425631d + 2);
    }

    public String o() {
        return super.getString(this.f425631d + 1);
    }

    public void p(String str) {
        super.set(this.f425631d + 0, str);
    }

    public void r(String str) {
        super.set(this.f425631d + 2, str);
    }

    public void s(String str) {
        super.set(this.f425631d + 1, str);
    }
}
