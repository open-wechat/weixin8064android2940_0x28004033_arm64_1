package qn4;

import com.google.android.gms.dynamite.ProviderConstants;
import gp3.j;

/* loaded from: classes7.dex */
public class b extends j {

    /* renamed from: d */
    public final int f338298d;

    public b() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, ProviderConstants.API_COLNAME_FEATURE_VERSION, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "appname", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "appid", "", 1, false, null)});
        this.f338298d = iAppendAttrs;
        super.set__serialName("appinfo");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null, null, null});
    }

    public String getAppId() {
        return super.getString(this.f338298d + 2);
    }

    public String getAppName() {
        return super.getString(this.f338298d + 1);
    }

    public String getVersion() {
        return super.getString(this.f338298d + 0);
    }
}
