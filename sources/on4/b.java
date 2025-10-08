package on4;

import com.google.android.gms.dynamite.ProviderConstants;
import gp3.j;

/* loaded from: classes7.dex */
public class b extends j {

    /* renamed from: d */
    public final int f321150d;

    public b() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "appid", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, ProviderConstants.API_COLNAME_FEATURE_VERSION, "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "appname", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "isforceupdate", "", 3, false, null), com.tencent.mm.protobuf.j.e(0, "messageaction", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "messageext", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "mediatagname", "", 1, false, null)});
        this.f321150d = iAppendAttrs;
        super.set__serialName("appinfo");
        super.set__xmlPrefixTag("msg");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null, 0, null, 0L, null, null, null});
    }

    public String getAppId() {
        return super.getString(this.f321150d + 0);
    }

    public String k() {
        return super.getString(this.f321150d + 6);
    }

    public String m() {
        return super.getString(this.f321150d + 4);
    }

    public String o() {
        return super.getString(this.f321150d + 5);
    }

    public void p(String str) {
        super.set(this.f321150d + 0, str);
    }

    public void r(String str) {
        super.set(this.f321150d + 6, str);
    }

    public void s(String str) {
        super.set(this.f321150d + 4, str);
    }

    public void t(String str) {
        super.set(this.f321150d + 5, str);
    }
}
