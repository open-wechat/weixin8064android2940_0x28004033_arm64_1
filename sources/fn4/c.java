package fn4;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import gl.d4;
import gp3.j;

/* loaded from: classes7.dex */
public class c extends j {

    /* renamed from: d */
    public final int f232240d;

    public c() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, ConstantsKinda.INTENT_LITEAPP_PATH, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "query", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, d4.COL_ID, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, oa.b.SOURCE, "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "istransparent", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "minversion", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "hideicon", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "forbidforward", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "imageConf", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "transformedThumbUrl", "", 1, false, null), com.tencent.mm.protobuf.j.d(0, "oldImageCDNInfo", "", 8, false, e.class, null)});
        this.f232240d = iAppendAttrs;
        super.set__serialName(WxaLiteAppInfo.KEY_LITE_APP);
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", "", "", 0, 0, null, 0, 0, null, null, null});
    }

    public String getPath() {
        return super.getString(this.f232240d + 0);
    }

    public int k() {
        return super.getInteger(this.f232240d + 7);
    }

    public int m() {
        return super.getInteger(this.f232240d + 6);
    }

    public String o() {
        return super.getString(this.f232240d + 2);
    }

    public String p() {
        return super.getString(this.f232240d + 8);
    }

    public e r() {
        return (e) super.getCustom(this.f232240d + 10);
    }

    public String s() {
        return super.getString(this.f232240d + 1);
    }

    public String t() {
        return super.getString(this.f232240d + 9);
    }

    public int u() {
        return super.getInteger(this.f232240d + 4);
    }

    public void w(String str) {
        super.set(this.f232240d + 8, str);
    }

    public void x(e eVar) {
        super.set(this.f232240d + 10, eVar);
    }

    public void y(String str) {
        super.set(this.f232240d + 9, str);
    }
}
