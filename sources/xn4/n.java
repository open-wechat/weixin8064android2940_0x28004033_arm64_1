package xn4;

/* loaded from: classes7.dex */
public class n extends gp3.j {

    /* renamed from: d */
    public final int f425636d;

    public n() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "mediaType", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "url", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "thumbUrl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "fullCoverUrl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "fullClipInset", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "width", "", 5, false, null), com.tencent.mm.protobuf.j.e(0, "height", "", 5, false, null), com.tencent.mm.protobuf.j.e(0, "videoPlayDuration", "", 2, false, null)});
        this.f425636d = iAppendAttrs;
        super.set__serialName("RecordFinderFeedMediaItem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        Float fValueOf = Float.valueOf(0.0f);
        super.replaceDefault(iAppendAttrs, new Object[]{0, "", "", "", "", fValueOf, fValueOf, 0});
    }

    public float getHeight() {
        return super.getFloat(this.f425636d + 6);
    }

    public String getThumbUrl() {
        return super.getString(this.f425636d + 2);
    }

    public float getWidth() {
        return super.getFloat(this.f425636d + 5);
    }

    public String k() {
        return super.getString(this.f425636d + 3);
    }

    public void m(String str) {
        super.set(this.f425636d + 4, str);
    }

    public void o(String str) {
        super.set(this.f425636d + 3, str);
    }

    public void p(float f16) {
        super.set(this.f425636d + 6, Float.valueOf(f16));
    }

    public void r(int i16) {
        super.set(this.f425636d + 0, Integer.valueOf(i16));
    }

    public void s(String str) {
        super.set(this.f425636d + 2, str);
    }

    public void t(String str) {
        super.set(this.f425636d + 1, str);
    }

    public void u(int i16) {
        super.set(this.f425636d + 7, Integer.valueOf(i16));
    }

    public void w(float f16) {
        super.set(this.f425636d + 5, Float.valueOf(f16));
    }
}
