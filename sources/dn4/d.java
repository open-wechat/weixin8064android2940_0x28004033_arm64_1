package dn4;

import gl.d4;

/* loaded from: classes7.dex */
public class d extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f215091d;

    public d() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, d4.COL_USERNAME, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "avatar", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "nickname", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "auth_job", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "auth_icon", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "auth_icon_url", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "ecSource", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "lastGMsgID", "", 1, false, null)});
        this.f215091d = iAppendAttrs;
        super.set__serialName("findernamecard");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null, null, null, null, 0, null, null, null});
    }

    @Override // gp3.k
    public boolean checkValueSkip(String fieldSerializeName, Object obj, boolean z16) {
        kotlin.jvm.internal.o.g(fieldSerializeName, "fieldSerializeName");
        boolean zCheckValueSkip = super.checkValueSkip(fieldSerializeName, obj, z16);
        if (!zCheckValueSkip && kotlin.jvm.internal.o.b(fieldSerializeName, "auth_icon") && kotlin.jvm.internal.o.b(obj, -1) && z16) {
            return true;
        }
        return zCheckValueSkip;
    }

    public String getAuthIconUrl() {
        return super.getString(this.f215091d + 5);
    }

    public String getNickname() {
        return super.getString(this.f215091d + 2);
    }

    public String getUsername() {
        return super.getString(this.f215091d + 0);
    }

    public int k() {
        return super.getInteger(this.f215091d + 4);
    }

    public String m() {
        return super.getString(this.f215091d + 3);
    }

    public String o() {
        return super.getString(this.f215091d + 1);
    }

    public String p() {
        return super.getString(this.f215091d + 6);
    }

    public String r() {
        return super.getString(this.f215091d + 7);
    }

    public void s(int i16) {
        super.set(this.f215091d + 4, Integer.valueOf(i16));
    }

    public void t(String str) {
        super.set(this.f215091d + 3, str);
    }

    public void u(String str) {
        super.set(this.f215091d + 1, str);
    }

    public void w(String str) {
        super.set(this.f215091d + 7, str);
    }

    public void x(String str) {
        super.set(this.f215091d + 2, str);
    }

    public void y(String str) {
        super.set(this.f215091d + 0, str);
    }
}
