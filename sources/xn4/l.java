package xn4;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;

/* loaded from: classes7.dex */
public class l extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f425634d;

    public l() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "cardId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, FFmpegMetadataRetriever.METADATA_KEY_TITLE, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "secondTitle", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "iconUrl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "iconUrl_1", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "iconUrl_2", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "iconUrl_3", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "cardbuffer", "", 1, false, null)});
        this.f425634d = iAppendAttrs;
        super.set__serialName("RecordFinderContentColumnSharedItem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", "", "", "", "", "", "", ""});
    }

    public String getTitle() {
        return super.getString(this.f425634d + 1);
    }

    public String k() {
        return super.getString(this.f425634d + 2);
    }

    public void m(String str) {
        super.set(this.f425634d + 0, str);
    }

    public void o(String str) {
        super.set(this.f425634d + 7, str);
    }

    public void p(String str) {
        super.set(this.f425634d + 3, str);
    }

    public void r(String str) {
        super.set(this.f425634d + 4, str);
    }

    public void s(String str) {
        super.set(this.f425634d + 5, str);
    }

    public void t(String str) {
        super.set(this.f425634d + 6, str);
    }

    public void u(String str) {
        super.set(this.f425634d + 2, str);
    }

    public void w(String str) {
        super.set(this.f425634d + 1, str);
    }
}
