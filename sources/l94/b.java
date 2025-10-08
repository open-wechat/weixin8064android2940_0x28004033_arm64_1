package l94;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import gp3.j;

/* loaded from: classes9.dex */
public class b extends j {

    /* renamed from: d, reason: collision with root package name */
    public final int f296891d;

    public b() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, ConstantsKinda.INTENT_LITEAPP_PATH, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "show", "", 7, false, null), com.tencent.mm.protobuf.j.d(0, "reddotInfo", "", 8, false, c.class, null)});
        this.f296891d = iAppendAttrs;
        super.set__serialName("ReddotBean");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", Boolean.FALSE, new c()});
    }

    public void k(String str) {
        super.set(this.f296891d + 0, str);
    }

    public void m(c cVar) {
        super.set(this.f296891d + 2, cVar);
    }

    public void o(boolean z16) {
        super.set(this.f296891d + 1, Boolean.valueOf(z16));
    }
}
