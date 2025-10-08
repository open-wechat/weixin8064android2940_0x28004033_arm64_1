package x52;

import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tenpay.android.wechat.PayuSecureEncrypt;

/* loaded from: classes6.dex */
public final class p3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final p3 f420636d = new p3();

    public p3() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(50, "\u6162\u51fd\u6570\u9608\u503c(ms)", null);
        aVar.a("FINDER_FPS_EVIL_METHOD_THRESHOLD", ph5.c0.i(10, 20, 50, 100), ph5.c0.i(PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT, "20", "50", "100"));
        aVar.f316321p = V2TXJSAdapterConstants.PUSHER_KEY_FPS;
        return aVar;
    }
}
