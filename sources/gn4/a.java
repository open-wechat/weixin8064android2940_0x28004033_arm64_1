package gn4;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gp3.j;

/* loaded from: classes6.dex */
public class a extends j {
    public a() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, TPReportKeys.Common.COMMON_VID, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "videourl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "mpurl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "thumburl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, FFmpegMetadataRetriever.METADATA_KEY_TITLE, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "url", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "sourceusername", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "sourcedisplayname", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "duration", "", 5, false, null), com.tencent.mm.protobuf.j.e(0, "thumbwidth", "", 5, false, null), com.tencent.mm.protobuf.j.e(0, "thumbheight", "", 5, false, null)});
        super.set__serialName("MMBrandMpVideo");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        Float fValueOf = Float.valueOf(0.0f);
        super.replaceDefault(iAppendAttrs, new Object[]{null, null, null, null, null, null, null, null, fValueOf, fValueOf, fValueOf});
    }
}
