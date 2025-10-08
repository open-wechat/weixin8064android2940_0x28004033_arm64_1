package x52;

import com.tenpay.android.wechat.PayuSecureEncrypt;

/* loaded from: classes6.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final p f420632d = new p();

    public p() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(10, "\u76f4\u64adfeed\u8fdb\u5165\u6309\u94ae\u53d8\u8272\u65f6\u95f4\u957f\u5ea6", null);
        aVar.a("FINDER_LIVE_FEED_BTN_DURATION", ph5.c0.i(10, 20, 30), ph5.c0.i(PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT, "20", PayuSecureEncrypt.ENCRYPT_VERSION_HASH));
        o32.g.d(aVar, iw1.d0.clicfg_finder_live_feed_muti_recommend_btn_duration, false, 2, null);
        return aVar;
    }
}
