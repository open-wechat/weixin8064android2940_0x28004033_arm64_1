package xn4;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;

/* loaded from: classes7.dex */
public class d0 extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f425622d;

    public d0() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, FFmpegMetadataRetriever.METADATA_KEY_TITLE, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "desc", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "thumburl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "tvinfo", "", 1, false, null)});
        this.f425622d = iAppendAttrs;
        super.set__serialName("RecordTVItem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", "", "", ""});
    }

    public void k(String str) {
        super.set(this.f425622d + 1, str);
    }

    public void m(String str) {
        super.set(this.f425622d + 2, str);
    }

    public void o(String str) {
        super.set(this.f425622d + 0, str);
    }

    public void p(String str) {
        super.set(this.f425622d + 3, str);
    }
}
