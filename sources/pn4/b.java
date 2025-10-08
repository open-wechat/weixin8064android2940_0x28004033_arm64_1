package pn4;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import gp3.j;

/* loaded from: classes7.dex */
public class b extends j {

    /* renamed from: d */
    public final int f329098d;

    public b() {
        int iAppendAttrs = appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, FFmpegMetadataRetriever.METADATA_KEY_TITLE, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "desc", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "cdnthumburl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "cdnthumbkey", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "thumbfullmd5", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "thumbsize", "", 3, false, null)});
        this.f329098d = iAppendAttrs;
        set__serialName("BaseMediaContentInfoItem");
        set__xmlPrefixTag("");
        set__trim(true);
        replaceDefault(iAppendAttrs, new Object[]{"", "", "", "", "", 0L});
    }
}
