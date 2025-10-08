package cc3;

import gp3.j;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public class b extends j {

    /* renamed from: d, reason: collision with root package name */
    public final int f22826d;

    public b() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "redPointMsgId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "byPassInfo", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "category", "", 2, false, null)});
        this.f22826d = iAppendAttrs;
        super.set__serialName("reddotParams");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", "", 0});
    }

    @Override // gp3.k
    public boolean checkValueSkip(String fieldSerializeName, Object obj, boolean z16) {
        o.g(fieldSerializeName, "fieldSerializeName");
        return false;
    }

    public void k(String str) {
        super.set(this.f22826d + 1, str);
    }

    public void m(int i16) {
        super.set(this.f22826d + 2, Integer.valueOf(i16));
    }

    public void o(String str) {
        super.set(this.f22826d + 0, str);
    }
}
