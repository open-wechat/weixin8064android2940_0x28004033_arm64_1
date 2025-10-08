package on4;

import gp3.j;

/* loaded from: classes7.dex */
public class c extends j {

    /* renamed from: d */
    public final int f321151d;

    public c() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "duration", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "size", "", 3, false, null), com.tencent.mm.protobuf.j.e(0, "md5", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "fileid", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "hdsize", "", 3, false, null), com.tencent.mm.protobuf.j.e(0, "hdmd5", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "hdfileid", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "stillimagetimems", "", 3, false, null)});
        this.f321151d = iAppendAttrs;
        super.set__serialName("live");
        super.set__xmlPrefixTag("img");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0, 0L, null, null, 0L, null, null, 0L});
    }

    public void A(String str) {
        super.set(this.f321151d + 2, str);
    }

    public void B(long j16) {
        super.set(this.f321151d + 1, Long.valueOf(j16));
    }

    public void C(long j16) {
        super.set(this.f321151d + 7, Long.valueOf(j16));
    }

    public String getMd5() {
        return super.getString(this.f321151d + 2);
    }

    public int k() {
        return super.getInteger(this.f321151d + 0);
    }

    public String m() {
        return super.getString(this.f321151d + 3);
    }

    public String o() {
        return super.getString(this.f321151d + 6);
    }

    public String p() {
        return super.getString(this.f321151d + 5);
    }

    public long r() {
        return super.getLong(this.f321151d + 4);
    }

    public long s() {
        return super.getLong(this.f321151d + 1);
    }

    public long t() {
        return super.getLong(this.f321151d + 7);
    }

    public void u(int i16) {
        super.set(this.f321151d + 0, Integer.valueOf(i16));
    }

    public void w(String str) {
        super.set(this.f321151d + 3, str);
    }

    public void x(String str) {
        super.set(this.f321151d + 6, str);
    }

    public void y(String str) {
        super.set(this.f321151d + 5, str);
    }

    public void z(long j16) {
        super.set(this.f321151d + 4, Long.valueOf(j16));
    }
}
