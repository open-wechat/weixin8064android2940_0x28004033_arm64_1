package gu;

import com.tencent.mm.feature.brandecs.FlutterBrandEcsPlugin;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class t3 implements xj.j {

    /* renamed from: a */
    public final /* synthetic */ FlutterBrandEcsPlugin f256055a;

    public t3(FlutterBrandEcsPlugin flutterBrandEcsPlugin) {
        this.f256055a = flutterBrandEcsPlugin;
    }

    @Override // xj.j
    public void a(boolean z16, String err_msg, JSONObject jSONObject) {
        kotlin.jvm.internal.o.g(err_msg, "err_msg");
        com.tencent.mm.sdk.platformtools.m2.j(this.f256055a.f62086d, "openPublishPage success: " + z16 + ", err_msg: " + err_msg + ", extraInfo: " + jSONObject, null);
    }
}
