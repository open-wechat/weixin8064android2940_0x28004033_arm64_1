package wn4;

import gp3.j;

/* loaded from: classes7.dex */
public class g extends j {

    /* renamed from: d, reason: collision with root package name */
    public final int f394027d;

    public g() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "svrid", "", 3, false, null), com.tencent.mm.protobuf.j.e(0, "signature", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "strid", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "createtime", "", 3, false, null), com.tencent.mm.protobuf.j.d(0, "partialtext", "", 8, false, e.class, null)});
        this.f394027d = iAppendAttrs;
        super.set__serialName("refermsg");
        super.set__xmlPrefixTag("extcommoninfo");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0L, "", "", 0L, null});
    }

    public long getCreateTime() {
        return super.getLong(this.f394027d + 3);
    }

    public String getSignature() {
        return super.getString(this.f394027d + 1);
    }

    public e k() {
        return (e) super.getCustom(this.f394027d + 4);
    }

    public String m() {
        return super.getString(this.f394027d + 2);
    }

    public long o() {
        return super.getLong(this.f394027d + 0);
    }

    public void p(long j16) {
        super.set(this.f394027d + 3, Long.valueOf(j16));
    }

    public void r(e eVar) {
        super.set(this.f394027d + 4, eVar);
    }

    public void s(String str) {
        super.set(this.f394027d + 1, str);
    }

    public void t(String str) {
        super.set(this.f394027d + 2, str);
    }

    public void u(long j16) {
        super.set(this.f394027d + 0, Long.valueOf(j16));
    }
}
