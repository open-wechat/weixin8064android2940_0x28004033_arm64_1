package el2;

import gp3.j;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public class a extends j {

    /* renamed from: d, reason: collision with root package name */
    public final int f221988d;

    public a() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "is_from_draft", "", 3, false, null)});
        this.f221988d = iAppendAttrs;
        super.set__serialName("ActionResult");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0L});
    }

    @Override // gp3.k
    public boolean checkValueSkip(String fieldSerializeName, Object obj, boolean z16) {
        o.g(fieldSerializeName, "fieldSerializeName");
        return false;
    }

    public void k(long j16) {
        super.set(this.f221988d + 0, Long.valueOf(j16));
    }
}
