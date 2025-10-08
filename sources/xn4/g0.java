package xn4;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;

/* loaded from: classes7.dex */
public class g0 extends gp3.j {

    /* renamed from: d */
    public final int f425628d;

    public g0() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "link", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "desc", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "thumburl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, FFmpegMetadataRetriever.METADATA_KEY_TITLE, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "opencache", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "contentattr", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "forwardflag", "", 2, false, null), com.tencent.mm.protobuf.j.d(0, "appmsgshareitem", "", 8, false, f.class, null), com.tencent.mm.protobuf.j.e(0, "extraparam", "", 1, false, null)});
        this.f425628d = iAppendAttrs;
        super.set__serialName("RecordUrlItem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", "", "", "", 0, 0, 0, null, ""});
    }

    public void A(String str) {
        super.set(this.f425628d + 2, str);
    }

    public void B(String str) {
        super.set(this.f425628d + 3, str);
    }

    public String getLink() {
        return super.getString(this.f425628d + 0);
    }

    public String getTitle() {
        return super.getString(this.f425628d + 3);
    }

    public String k() {
        return super.getString(this.f425628d + 1);
    }

    public String m() {
        return super.getString(this.f425628d + 8);
    }

    public int o() {
        return super.getInteger(this.f425628d + 6);
    }

    public f p() {
        return (f) super.getCustom(this.f425628d + 7);
    }

    public String r() {
        return super.getString(this.f425628d + 2);
    }

    public void s(int i16) {
        super.set(this.f425628d + 5, Integer.valueOf(i16));
    }

    public void t(String str) {
        super.set(this.f425628d + 1, str);
    }

    public void u(String str) {
        super.set(this.f425628d + 8, str);
    }

    public void w(int i16) {
        super.set(this.f425628d + 6, Integer.valueOf(i16));
    }

    public void x(String str) {
        super.set(this.f425628d + 0, str);
    }

    public void y(int i16) {
        super.set(this.f425628d + 4, Integer.valueOf(i16));
    }

    public void z(f fVar) {
        super.set(this.f425628d + 7, fVar);
    }
}
