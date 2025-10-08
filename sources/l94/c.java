package l94;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import gp3.j;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class c extends j {

    /* renamed from: d, reason: collision with root package name */
    public final int f296892d;

    public c() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, ConstantsKinda.INTENT_LITEAPP_PATH, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "tipsid", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "showType", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, FFmpegMetadataRetriever.METADATA_KEY_TITLE, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "iconUrl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "messageNum", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "byPassInfo", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "tabType", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "businessType", "", 2, false, null), com.tencent.mm.protobuf.j.d(0, "childNodes", "", 8, true, c.class, null)});
        this.f296892d = iAppendAttrs;
        super.set__serialName("ReddotDetail");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", "", 0, "", "", 0, "", 0, 0, new LinkedList()});
    }

    public void k(int i16) {
        super.set(this.f296892d + 8, Integer.valueOf(i16));
    }

    public void m(String str) {
        super.set(this.f296892d + 6, str);
    }

    public void o(String str) {
        super.set(this.f296892d + 4, str);
    }

    public void p(int i16) {
        super.set(this.f296892d + 5, Integer.valueOf(i16));
    }

    public void r(String str) {
        super.set(this.f296892d + 0, str);
    }

    public void s(int i16) {
        super.set(this.f296892d + 2, Integer.valueOf(i16));
    }

    public void t(int i16) {
        super.set(this.f296892d + 7, Integer.valueOf(i16));
    }

    public void u(String str) {
        super.set(this.f296892d + 1, str);
    }

    public void w(String str) {
        super.set(this.f296892d + 3, str);
    }
}
