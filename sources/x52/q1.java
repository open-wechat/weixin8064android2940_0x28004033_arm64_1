package x52;

import com.tenpay.android.wechat.PayuSecureEncrypt;

/* loaded from: classes6.dex */
public final class q1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final q1 f420656d = new q1();

    public q1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(1000, "\u5305\u53a2\u6d88\u606f\u4e0a\u9650", null);
        aVar.a("LIVE_BOX_MAX_MSG", ph5.c0.i(10, 50, 1000), ph5.c0.i(PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT, "50", "1000"));
        aVar.f316321p = "\u5305\u53a2\u672c\u5730\u914d\u7f6e";
        return aVar;
    }
}
