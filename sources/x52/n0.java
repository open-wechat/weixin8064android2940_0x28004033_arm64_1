package x52;

import com.tenpay.android.wechat.PayuSecureEncrypt;

/* loaded from: classes6.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final n0 f420380d = new n0();

    public n0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(3, "\u5f15\u5bfc\u6700\u591a\u5c55\u793a\u6b21\u6570", null);
        o32.g.d(aVar, iw1.d0.clicfg_finder_live_square_guide_show_cnt_max, false, 2, null);
        aVar.a("FINDER_LIVE_SQUARE_GUIDE_SHOW_CNT_MAX", ph5.c0.i(3, 5, 10), ph5.c0.i("3", "5", PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT));
        return aVar;
    }
}
