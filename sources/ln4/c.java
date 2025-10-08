package ln4;

import gp3.j;
import wn4.e;

/* loaded from: classes7.dex */
public class c extends j {

    /* renamed from: d */
    public final int f298861d;

    public c() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.a(0, "quoteId", "", 3, false, null), com.tencent.mm.protobuf.j.a(0, "quoteTalker", "", 1, false, null), com.tencent.mm.protobuf.j.d(0, "quotePartial", "", 8, false, e.class, null)});
        this.f298861d = iAppendAttrs;
        super.set__serialName("DraftQuoteInfo");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0L, "", null});
    }

    public long k() {
        return super.getLong(this.f298861d + 0);
    }

    public String m() {
        return super.getString(this.f298861d + 1);
    }

    public e o() {
        return (e) super.getCustom(this.f298861d + 2);
    }

    public void p(long j16) {
        super.set(this.f298861d + 0, Long.valueOf(j16));
    }

    public void r(String str) {
        super.set(this.f298861d + 1, str);
    }

    public void s(e eVar) {
        super.set(this.f298861d + 2, eVar);
    }
}
