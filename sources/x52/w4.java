package x52;

import com.tenpay.android.wechat.PayuSecureEncrypt;

/* loaded from: classes6.dex */
public final class w4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final w4 f420791d = new w4();

    public w4() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(100, "\u76f4\u64ad\u8fdb\u573a\u6d88\u606f\u961f\u5217\u5bb9\u91cf", null);
        o32.g.d(aVar, iw1.d0.clicfg_finder_live_bullet_comment_limit_num, false, 2, null);
        aVar.a("FINDER_LIVE_BULLET_COMMENT_LIMIT_NUM", ph5.c0.i(10, 20, 50, 100, 200, 500, 1000), ph5.c0.i(PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT, "20", "50", "100", "200", "500", "1000"));
        return aVar;
    }
}
