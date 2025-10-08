package dn4;

/* loaded from: classes7.dex */
public class a extends ym4.j {

    /* renamed from: e, reason: collision with root package name */
    public final int f215089e;

    public a() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "mediaType", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "url", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "thumbUrl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "coverUrl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "fullCoverUrl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "fullClipInset", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "width", "", 5, false, null), com.tencent.mm.protobuf.j.e(0, "height", "", 5, false, null), com.tencent.mm.protobuf.j.e(0, "videoPlayDuration", "", 2, false, null)});
        this.f215089e = iAppendAttrs;
        super.set__serialName("media");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        Float fValueOf = Float.valueOf(0.0f);
        super.replaceDefault(iAppendAttrs, new Object[]{0, "", "", "", "", "", fValueOf, fValueOf, 0});
    }

    public String getCoverUrl() {
        return super.getString(this.f215089e + 3);
    }

    public float getHeight() {
        return super.getFloat(this.f215089e + 7);
    }

    public int getMediaType() {
        return super.getInteger(this.f215089e + 0);
    }

    public String getThumbUrl() {
        return super.getString(this.f215089e + 2);
    }

    public float getWidth() {
        return super.getFloat(this.f215089e + 6);
    }

    public String k() {
        return super.getString(this.f215089e + 5);
    }

    public String m() {
        return super.getString(this.f215089e + 4);
    }

    public int o() {
        return super.getInteger(this.f215089e + 8);
    }

    public void p(String str) {
        super.set(this.f215089e + 3, str);
    }

    public void r(String str) {
        super.set(this.f215089e + 5, str);
    }

    public void s(String str) {
        super.set(this.f215089e + 4, str);
    }

    public void t(float f16) {
        super.set(this.f215089e + 7, Float.valueOf(f16));
    }

    public void u(int i16) {
        super.set(this.f215089e + 0, Integer.valueOf(i16));
    }

    public void w(String str) {
        super.set(this.f215089e + 2, str);
    }

    public void x(int i16) {
        super.set(this.f215089e + 8, Integer.valueOf(i16));
    }

    public void y(float f16) {
        super.set(this.f215089e + 6, Float.valueOf(f16));
    }
}
