package com.tencent.mm.plugin.zero;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;

@cv4.b
/* loaded from: classes7.dex */
public class l0 extends bv4.w {
    @Override // bv4.w
    public void onCreate(Context context) {
        m2.j("MicroMsg.FixupLoadVoipSoService", "[tomys] Load voip so and its dependencies.", null);
        eo.d0.o("voipComm");
        eo.d0.o("voipCodec");
    }
}
