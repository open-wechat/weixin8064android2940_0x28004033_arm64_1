package x52;

import com.tenpay.android.wechat.PayuSecureEncrypt;

/* loaded from: classes6.dex */
public final class ve extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final ve f420779d = new ve();

    public ve() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(30, "\u76f4\u64ad\u5546\u54c1\u8bb2\u89e3\u5f55\u5236\u65f6\u957f\u4e0a\u9650\uff08\u5206\u949f\uff09", null);
        aVar.a("FINDER_LIVE_RECORD_DURATION_LIMIT", ph5.c0.i(30, 3, 1), ph5.c0.i(PayuSecureEncrypt.ENCRYPT_VERSION_HASH, "3", "1"));
        return aVar;
    }
}
