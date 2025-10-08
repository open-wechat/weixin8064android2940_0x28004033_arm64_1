package nl3;

import gp3.j;

/* loaded from: classes6.dex */
public class b extends j {

    /* renamed from: d, reason: collision with root package name */
    public final int f312681d;

    public b() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "field1", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "field2", "", 2, false, null)});
        this.f312681d = iAppendAttrs;
        super.set__serialName("TestSerializeItemCustom");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", 0});
    }

    public void k(String str) {
        super.set(this.f312681d + 0, str);
    }

    public void m(int i16) {
        super.set(this.f312681d + 1, Integer.valueOf(i16));
    }
}
