package a05;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import gp3.j;

/* loaded from: classes6.dex */
public class a extends j {

    /* renamed from: d, reason: collision with root package name */
    public final int f100d;

    public a() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, FFmpegMetadataRetriever.METADATA_KEY_TITLE, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "cover", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "jumpurl", "", 1, false, null)});
        this.f100d = iAppendAttrs;
        super.set__serialName("dataitem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", "", ""});
    }

    public String getTitle() {
        return super.getString(this.f100d + 0);
    }

    public String k() {
        return super.getString(this.f100d + 2);
    }

    public String m() {
        return super.getString(this.f100d + 1);
    }
}
