package x52;

import com.tenpay.android.wechat.PayuSecureEncrypt;

/* loaded from: classes6.dex */
public final class z6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final z6 f420859d = new z6();

    public z6() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(0, "\u76f4\u64adfeed\u5f39\u5e55\u6eda\u52a8\u65f6\u957f", null);
        aVar.a("FINDER_LIVE_FEED_DANMAKU_DURATION", ph5.c0.i(0, 3, 4, 5, 10, 15), ph5.c0.i("NONE", "3", "4", "5", PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT, "15"));
        return aVar;
    }
}
