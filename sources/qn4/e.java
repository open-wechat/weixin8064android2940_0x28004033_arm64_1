package qn4;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import gp3.j;

/* loaded from: classes6.dex */
public class e extends j {

    /* renamed from: d, reason: collision with root package name */
    public final int f338301d;

    public e() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "usedefaultthumb", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "isupdatetitle", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, FFmpegMetadataRetriever.METADATA_KEY_TITLE, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "isupdatedesc", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "desc", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "ishiddentail", "", 2, false, null)});
        this.f338301d = iAppendAttrs;
        super.set__serialName("appMsg");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0, 0, null, 0, null, 0});
    }

    public int k() {
        return super.getInteger(this.f338301d + 5);
    }

    public int m() {
        return super.getInteger(this.f338301d + 0);
    }
}
