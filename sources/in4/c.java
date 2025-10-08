package in4;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import gp3.j;

/* loaded from: classes6.dex */
public class c extends j {

    /* renamed from: d, reason: collision with root package name */
    public final int f271248d;

    public c() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "itemshowtype", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, FFmpegMetadataRetriever.METADATA_KEY_TITLE, "", 1, false, null)});
        this.f271248d = iAppendAttrs;
        super.set__serialName("item");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0, ""});
    }

    public String getTitle() {
        return super.getString(this.f271248d + 1);
    }

    public int k() {
        return super.getInteger(this.f271248d + 0);
    }
}
