package com.tencent.mm.plugin.finder.storage;

import com.tencent.mars.cdn.CdnLogic;
import com.tenpay.android.wechat.PayuSecureEncrypt;

/* loaded from: classes6.dex */
public final class gr extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final gr f119732d = new gr();

    public gr() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(5000, "\u1f44d\u2764\ufe0f\u6559\u80b2\u8f6e\u64adN\u79d2\u540e\u518d\u53d8\u56de\u6570\u5b57", null);
        aVar.a("FINDER_THUMB_HEART_LIKE_EDU_ANIMATION_START_DELAY_MS", ph5.c0.i(0, 1000, 2000, 3000, 4000, 5000, 6000, 7000, 8000, 9000, 10000, Integer.valueOf(CdnLogic.kMediaTypeExposeImage), 12000, 13000, 14000, 15000, 16000, 17000, 18000, 19000, 20000), ph5.c0.i("0", "1", "2", "3", "4", "5", "6", "7", "8", "9", PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT, "11", "12", "13", "14", "15", "16", "17", "18", "19", "20"));
        return aVar;
    }
}
