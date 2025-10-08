package s51;

import com.tencent.mm.plugin.appbrand.jsapi.c0;
import com.tencent.mm.plugin.appbrand.jsapi.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashSet;

/* loaded from: classes6.dex */
public class t implements g0 {

    /* renamed from: d, reason: collision with root package name */
    public HashSet f351933d = new HashSet();

    /* renamed from: e, reason: collision with root package name */
    public final boolean f351934e;

    public t(c0 c0Var) {
        this.f351934e = false;
        boolean zY = c0Var.z() != null ? x8.y(c0Var.z().Uc("supportListenTaskStateChange"), false) : false;
        this.f351934e = zY;
        if (zY) {
            m2.j("MicroMsg.LoadSubPackageTaskCallbackFilter", "JsApiOnLoadSubPackageTaskStateChange support listen task state change", null);
        }
    }
}
