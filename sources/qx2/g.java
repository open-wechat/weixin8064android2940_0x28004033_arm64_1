package qx2;

import com.tencent.mm.plugin.appbrand.config.GetOnLineInfoInfoResult;
import com.tencent.mm.sdk.platformtools.r4;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final g f340871a = new g();

    /* renamed from: b, reason: collision with root package name */
    public static final r4 f340872b = r4.H("online_status_kv");

    public final void a(GetOnLineInfoInfoResult getOnLineInfoInfoResult) {
        o.g(getOnLineInfoInfoResult, "<this>");
        r4 r4Var = f340872b;
        getOnLineInfoInfoResult.f72930d = r4Var.m("icon_type");
        getOnLineInfoInfoResult.f72931e = r4Var.m("client_version");
        getOnLineInfoInfoResult.f72932f = r4Var.h("is_wx_online");
        getOnLineInfoInfoResult.f72933g = r4Var.h("CAN_XWECHAT_SEND_OPEN_REQUEST");
        getOnLineInfoInfoResult.f72934h = r4Var.h("CAN_SEND_OPEN_REQUEST");
    }
}
