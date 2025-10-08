package h73;

import gp3.j;

/* loaded from: classes7.dex */
public class a extends j {

    /* renamed from: d, reason: collision with root package name */
    public final int f259675d;

    public a() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "errType", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "errCode", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "errMsg", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "cdnCode", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "processKill", "", 2, false, null)});
        this.f259675d = iAppendAttrs;
        super.set__serialName("msgFailInfo");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0, 0, "", 0, 0});
    }

    public int getErrCode() {
        return super.getInteger(this.f259675d + 1);
    }

    public String getErrMsg() {
        return super.getString(this.f259675d + 2);
    }

    public int k() {
        return super.getInteger(this.f259675d + 3);
    }

    public int m() {
        return super.getInteger(this.f259675d + 4);
    }

    public void o(int i16) {
        super.set(this.f259675d + 1, Integer.valueOf(i16));
    }

    public void p(String str) {
        super.set(this.f259675d + 2, str);
    }

    public void r(int i16) {
        super.set(this.f259675d + 0, Integer.valueOf(i16));
    }

    public void s(int i16) {
        super.set(this.f259675d + 4, Integer.valueOf(i16));
    }
}
