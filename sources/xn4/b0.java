package xn4;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;

/* loaded from: classes7.dex */
public class b0 extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f425618d;

    public b0() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.a(0, "type", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, FFmpegMetadataRetriever.METADATA_KEY_TITLE, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "desc", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "thumburl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "productinfo", "", 1, false, null)});
        this.f425618d = iAppendAttrs;
        super.set__serialName("RecordProductItem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0, "", "", "", ""});
    }

    public void k(String str) {
        super.set(this.f425618d + 2, str);
    }

    public void m(String str) {
        super.set(this.f425618d + 4, str);
    }

    public void o(String str) {
        super.set(this.f425618d + 3, str);
    }

    public void p(String str) {
        super.set(this.f425618d + 1, str);
    }

    public void r(int i16) {
        super.set(this.f425618d + 0, Integer.valueOf(i16));
    }
}
