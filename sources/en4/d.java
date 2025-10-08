package en4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gp3.j;

/* loaded from: classes7.dex */
public class d extends j {

    /* renamed from: d, reason: collision with root package name */
    public final int f222257d;

    public d() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "iconUrl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "desc", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "tail", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "jumpUrl", "", 1, false, null)});
        this.f222257d = iAppendAttrs;
        super.set__serialName("namecard");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null, null, null, null, null});
    }

    public String getIconUrl() {
        return super.getString(this.f222257d + 0);
    }

    public String k() {
        return super.getString(this.f222257d + 2);
    }

    public String m() {
        return super.getString(this.f222257d + 4);
    }

    public String o() {
        return super.getString(this.f222257d + 1);
    }

    public String p() {
        return super.getString(this.f222257d + 3);
    }

    public void r(String str) {
        super.set(this.f222257d + 2, str);
    }

    public void s(String str) {
        super.set(this.f222257d + 0, str);
    }

    public void t(String str) {
        super.set(this.f222257d + 4, str);
    }

    public void u(String str) {
        super.set(this.f222257d + 1, str);
    }

    public void w(String str) {
        super.set(this.f222257d + 3, str);
    }
}
