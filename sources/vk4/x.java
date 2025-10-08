package vk4;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final x f384097d = new x();

    public x() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_webview_url_param_new_pattern_disable, 0) == 1;
        m2.j("MicroMsg.WebViewAbtestUtil", "isDisableNewUrlParamRegexPattern:" + z16, null);
        return Boolean.valueOf(z16);
    }
}
