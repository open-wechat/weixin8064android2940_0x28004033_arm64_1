package cn4;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;

/* loaded from: classes7.dex */
public class g extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f25512d;

    public g() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "appid", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, ConstantsKinda.INTENT_LITEAPP_PATH, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "query", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "default_url", "", 1, false, null)});
        this.f25512d = iAppendAttrs;
        super.set__serialName("lite_app_info");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", "", "", ""});
    }

    public String getAppId() {
        return super.getString(this.f25512d + 0);
    }

    public String getPath() {
        return super.getString(this.f25512d + 1);
    }

    public String k() {
        return super.getString(this.f25512d + 3);
    }

    public String m() {
        return super.getString(this.f25512d + 2);
    }
}
