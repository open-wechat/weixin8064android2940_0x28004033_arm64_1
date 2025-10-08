package x52;

import com.tenpay.android.wechat.PayuSecureEncrypt;

/* loaded from: classes6.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final f0 f420196d = new f0();

    public f0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(0, "\u76f4\u64adfeed\u63a8\u8350\u5237\u65b0\u95f4\u9694\u8bbe\u7f6e,\u5355\u4f4ds", null);
        aVar.a("FINDER_LIVE_RECOMM_REFRESH_INTERVAL", ph5.c0.i(0, 10, 20, 30, 60), ph5.c0.i("\u9ed8\u8ba4", PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT, "20", PayuSecureEncrypt.ENCRYPT_VERSION_HASH, "60"));
        return aVar;
    }
}
