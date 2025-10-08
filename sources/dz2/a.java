package dz2;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import gp3.j;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class a extends j {

    /* renamed from: d, reason: collision with root package name */
    public final int f217564d;

    public a() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, ConstantsKinda.INTENT_LITEAPP_PATH, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "tipsid", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "showType", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, FFmpegMetadataRetriever.METADATA_KEY_TITLE, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "iconUrl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "messageNum", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "byPassInfo", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "tabType", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "businessType", "", 2, false, null), com.tencent.mm.protobuf.j.d(0, "childNodes", "", 8, true, a.class, null)});
        this.f217564d = iAppendAttrs;
        super.set__serialName("ReddotDetail");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", "", 0, "", "", 0, "", 0, 0, new LinkedList()});
    }

    public LinkedList k() {
        return super.getLinkedList(this.f217564d + 9);
    }

    public void m(int i16) {
        super.set(this.f217564d + 8, Integer.valueOf(i16));
    }

    public void o(String str) {
        super.set(this.f217564d + 6, str);
    }

    public void p(String str) {
        super.set(this.f217564d + 4, str);
    }

    public void r(int i16) {
        super.set(this.f217564d + 5, Integer.valueOf(i16));
    }

    public void s(String str) {
        super.set(this.f217564d + 0, str);
    }

    public void t(int i16) {
        super.set(this.f217564d + 2, Integer.valueOf(i16));
    }

    public void u(int i16) {
        super.set(this.f217564d + 7, Integer.valueOf(i16));
    }

    public void w(String str) {
        super.set(this.f217564d + 1, str);
    }

    public void x(String str) {
        super.set(this.f217564d + 3, str);
    }
}
