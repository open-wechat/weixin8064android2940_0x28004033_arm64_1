package cn4;

/* loaded from: classes7.dex */
public class b extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f25507d;

    public b() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "orderid", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "skuimgurl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "skutitle", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "skusaleparams", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "skuprice", "", 3, false, null), com.tencent.mm.protobuf.j.e(0, "giftstatus", "", 3, false, null), com.tencent.mm.protobuf.j.e(0, "canChangeSku", "", 3, false, null), com.tencent.mm.protobuf.j.e(0, "skuId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "statuswording", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "statusstyle", "", 3, false, null), com.tencent.mm.protobuf.j.e(0, "statusversion", "", 3, false, null), com.tencent.mm.protobuf.j.e(0, "detailstatuswording", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "presentcntwording", "", 1, false, null)});
        this.f25507d = iAppendAttrs;
        super.set__serialName("gift");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", "", "", "", -1L, -1L, -1L, "", "", -1L, -1L, "", ""});
    }

    public void A(long j16) {
        super.set(this.f25507d + 9, Long.valueOf(j16));
    }

    public void B(long j16) {
        super.set(this.f25507d + 10, Long.valueOf(j16));
    }

    public void C(String str) {
        super.set(this.f25507d + 8, str);
    }

    public String k() {
        return super.getString(this.f25507d + 11);
    }

    public long m() {
        return super.getLong(this.f25507d + 5);
    }

    public String o() {
        return super.getString(this.f25507d + 0);
    }

    public String p() {
        return super.getString(this.f25507d + 12);
    }

    public String r() {
        return super.getString(this.f25507d + 1);
    }

    public String s() {
        return super.getString(this.f25507d + 3);
    }

    public String t() {
        return super.getString(this.f25507d + 2);
    }

    public long u() {
        return super.getLong(this.f25507d + 9);
    }

    public long w() {
        return super.getLong(this.f25507d + 10);
    }

    public String x() {
        return super.getString(this.f25507d + 8);
    }

    public void y(String str) {
        super.set(this.f25507d + 11, str);
    }

    public void z(long j16) {
        super.set(this.f25507d + 5, Long.valueOf(j16));
    }
}
