package com.tencent.mm.plugin.finder.storage;

import com.tenpay.android.wechat.PayuSecureEncrypt;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class yv extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final yv f120723d = new yv();

    public yv() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(60, "\u89c6\u9891\u53f7H266\u89e3\u7801GPU\u9608\u503c", null);
        aVar.a("GPUSCORE_DECODE_H266", new ArrayList(ph5.c0.i(0, 30, 50, 70, 100)), ph5.c0.i("0", PayuSecureEncrypt.ENCRYPT_VERSION_HASH, "50", "70", "100"));
        return aVar;
    }
}
