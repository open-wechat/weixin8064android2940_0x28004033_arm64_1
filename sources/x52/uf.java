package x52;

import com.tenpay.android.wechat.PayuSecureEncrypt;

/* loaded from: classes6.dex */
public final class uf extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final uf f420758d = new uf();

    public uf() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(1, "\u7f13\u5b58\u8bc4\u8bba\u7684\u76f4\u64ad\u95f4\u6570\u91cf", null);
        o32.g.d(aVar, iw1.c0.clicfg_finder_live_room_size_to_cache_comment, false, 2, null);
        aVar.a("FINDER_LIVE_ROOM_SIZE_TO_CACHE_COMMENT", ph5.c0.i(1, 5, 10), ph5.c0.i("1", "5", PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT));
        return aVar;
    }
}
