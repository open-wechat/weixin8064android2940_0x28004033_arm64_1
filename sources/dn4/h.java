package dn4;

/* loaded from: classes7.dex */
public class h extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f215093d;

    public h() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "createTime", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "commentEggCount", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "activityType", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "isInnerQuickShare", "", 2, false, null), com.tencent.mm.protobuf.j.d(0, "desc", "", 8, false, i.class, null), com.tencent.mm.protobuf.j.e(0, "info", "", 1, false, null)});
        this.f215093d = iAppendAttrs;
        super.set__serialName("content");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0, 0, 0, 0, null, null});
    }

    public int getCreateTime() {
        return super.getInteger(this.f215093d + 0);
    }

    public int k() {
        return super.getInteger(this.f215093d + 2);
    }

    public int m() {
        return super.getInteger(this.f215093d + 1);
    }

    public i o() {
        return (i) super.getCustom(this.f215093d + 4);
    }

    public int p() {
        return super.getInteger(this.f215093d + 3);
    }

    public void r(int i16) {
        super.set(this.f215093d + 2, Integer.valueOf(i16));
    }

    public void s(int i16) {
        super.set(this.f215093d + 1, Integer.valueOf(i16));
    }

    public void t(int i16) {
        super.set(this.f215093d + 0, Integer.valueOf(i16));
    }

    public void u(i iVar) {
        super.set(this.f215093d + 4, iVar);
    }

    public void w(int i16) {
        super.set(this.f215093d + 3, Integer.valueOf(i16));
    }
}
