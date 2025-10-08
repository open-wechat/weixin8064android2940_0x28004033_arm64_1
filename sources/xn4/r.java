package xn4;

import gl.d4;

/* loaded from: classes7.dex */
public class r extends gp3.j {

    /* renamed from: d */
    public final int f425640d;

    public r() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, d4.COL_USERNAME, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "nickname", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "avatar", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "authJob", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "authIcon", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "lastGMsgID", "", 1, false, null)});
        this.f425640d = iAppendAttrs;
        super.set__serialName("RecordFinderShareNameCardItem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", "", "", "", -1, ""});
    }

    @Override // gp3.k
    public boolean checkValueSkip(String fieldSerializeName, Object obj, boolean z16) {
        kotlin.jvm.internal.o.g(fieldSerializeName, "fieldSerializeName");
        boolean zCheckValueSkip = super.checkValueSkip(fieldSerializeName, obj, z16);
        if (!zCheckValueSkip && kotlin.jvm.internal.o.b(fieldSerializeName, "authIcon") && kotlin.jvm.internal.o.b(obj, -1) && z16) {
            return true;
        }
        return zCheckValueSkip;
    }

    public String getNickname() {
        return super.getString(this.f425640d + 1);
    }

    public String getUsername() {
        return super.getString(this.f425640d + 0);
    }

    public int k() {
        return super.getInteger(this.f425640d + 4);
    }

    public String m() {
        return super.getString(this.f425640d + 3);
    }

    public String o() {
        return super.getString(this.f425640d + 2);
    }

    public String p() {
        return super.getString(this.f425640d + 5);
    }

    public void r(int i16) {
        super.set(this.f425640d + 4, Integer.valueOf(i16));
    }

    public void s(String str) {
        super.set(this.f425640d + 3, str);
    }

    public void t(String str) {
        super.set(this.f425640d + 2, str);
    }

    public void u(String str) {
        super.set(this.f425640d + 5, str);
    }

    public void w(String str) {
        super.set(this.f425640d + 1, str);
    }

    public void x(String str) {
        super.set(this.f425640d + 0, str);
    }
}
