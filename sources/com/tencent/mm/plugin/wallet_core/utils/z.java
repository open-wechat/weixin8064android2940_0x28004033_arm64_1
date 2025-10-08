package com.tencent.mm.plugin.wallet_core.utils;

import android.util.Base64;
import com.tencent.kinda.gen.ITransmitKvData;

/* loaded from: classes10.dex */
public final class z {

    /* renamed from: a */
    public static final z f170971a = new z();

    public final Long a(String base64Data, di5.p pVar) {
        kotlin.jvm.internal.o.g(base64Data, "base64Data");
        byte[] bArrDecode = Base64.decode(base64Data, 0);
        kotlin.jvm.internal.o.f(bArrDecode, "decode(...)");
        if (bArrDecode.length == 0) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putBinary("half_page_view_data", bArrDecode);
        iTransmitKvDataCreate.putLong("usecase_platform_session", jCurrentTimeMillis);
        mq4.p pVar2 = (mq4.p) bv4.n0.c(mq4.p.class);
        if (pVar2 != null) {
            pVar2.startUseCase("complianceHalfPage", iTransmitKvDataCreate, new y(pVar));
        }
        return Long.valueOf(jCurrentTimeMillis);
    }
}
