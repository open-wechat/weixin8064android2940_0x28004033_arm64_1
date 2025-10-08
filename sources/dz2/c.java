package dz2;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import gp3.j;

/* loaded from: classes9.dex */
public class c extends j {

    /* renamed from: d, reason: collision with root package name */
    public final int f217566d;

    public c() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, ConstantsKinda.INTENT_LITEAPP_PATH, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "show", "", 7, false, null), com.tencent.mm.protobuf.j.d(0, "reddot", "", 8, false, a.class, null)});
        this.f217566d = iAppendAttrs;
        super.set__serialName("WebSearchFetchUniformReddotResult");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", Boolean.FALSE, new a()});
    }

    public void k(String str) {
        super.set(this.f217566d + 0, str);
    }

    public void m(a aVar) {
        super.set(this.f217566d + 2, aVar);
    }

    public void o(boolean z16) {
        super.set(this.f217566d + 1, Boolean.valueOf(z16));
    }
}
