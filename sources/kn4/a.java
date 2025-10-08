package kn4;

import com.tencent.tinker.loader.hotplug.EnvConsts;
import gp3.j;

/* loaded from: classes7.dex */
public class a extends j {

    /* renamed from: d, reason: collision with root package name */
    public final int f291748d;

    public a() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, EnvConsts.ACTIVITY_MANAGER_SRVNAME, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "extra_key", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "extra", "", 1, false, null)});
        this.f291748d = iAppendAttrs;
        super.set__serialName("start_ui_params");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null, null, null});
    }

    public String k() {
        return super.getString(this.f291748d + 0);
    }

    public String m() {
        return super.getString(this.f291748d + 2);
    }

    public String o() {
        return super.getString(this.f291748d + 1);
    }

    public void p(String str) {
        super.set(this.f291748d + 0, str);
    }

    public void r(String str) {
        super.set(this.f291748d + 2, str);
    }

    public void s(String str) {
        super.set(this.f291748d + 1, str);
    }
}
