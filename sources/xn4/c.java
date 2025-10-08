package xn4;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;

/* loaded from: classes7.dex */
public class c extends gp3.j {

    /* renamed from: d */
    public final int f425619d;

    public c() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, DownloadInfo.CONTENTTYPE, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, FFmpegMetadataRetriever.METADATA_KEY_TITLE, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "thumbUrl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "ratioType", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "count", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "duration", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "subSource", "", 1, false, null)});
        this.f425619d = iAppendAttrs;
        super.set__serialName("ImageConf");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null, "", null, "1:1", 0, 0, null});
    }

    public int getCount() {
        return super.getInteger(this.f425619d + 4);
    }

    public String getThumbUrl() {
        return super.getString(this.f425619d + 2);
    }

    public String getTitle() {
        return super.getString(this.f425619d + 1);
    }

    public String k() {
        return super.getString(this.f425619d + 0);
    }

    public int m() {
        return super.getInteger(this.f425619d + 5);
    }

    public String o() {
        return super.getString(this.f425619d + 3);
    }

    public String p() {
        return super.getString(this.f425619d + 6);
    }

    public void r(String str) {
        super.set(this.f425619d + 0, str);
    }

    public void s(int i16) {
        super.set(this.f425619d + 4, Integer.valueOf(i16));
    }

    public void t(int i16) {
        super.set(this.f425619d + 5, Integer.valueOf(i16));
    }

    public void u(String str) {
        super.set(this.f425619d + 3, str);
    }

    public void w(String str) {
        super.set(this.f425619d + 6, str);
    }

    public void x(String str) {
        super.set(this.f425619d + 2, str);
    }

    public void y(String str) {
        super.set(this.f425619d + 1, str);
    }
}
