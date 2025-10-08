package xn4;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes7.dex */
public class t extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f425642d;

    public t() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "topicId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "creatorNickName", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "hiddenMark", "", 3, false, null), com.tencent.mm.protobuf.j.e(0, FFmpegMetadataRetriever.METADATA_KEY_TITLE, "", 1, false, null)});
        this.f425642d = iAppendAttrs;
        super.set__serialName("RecordFinderTopicEventItem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", "", "", 0L, ""});
    }

    public String k() {
        return super.getString(this.f425642d + 2);
    }

    public long m() {
        return super.getLong(this.f425642d + 3);
    }

    public String o() {
        return super.getString(this.f425642d + 1);
    }

    public void p(String str) {
        super.set(this.f425642d + 2, str);
    }

    public void r(long j16) {
        super.set(this.f425642d + 3, Long.valueOf(j16));
    }

    public void s(String str) {
        super.set(this.f425642d + 1, str);
    }

    public void t(String str) {
        super.set(this.f425642d + 4, str);
    }

    public void u(String str) {
        super.set(this.f425642d + 0, str);
    }
}
