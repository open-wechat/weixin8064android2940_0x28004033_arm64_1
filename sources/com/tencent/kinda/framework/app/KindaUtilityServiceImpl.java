package com.tencent.kinda.framework.app;

import com.tencent.kinda.gen.KUtilityService;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.r1;
import com.tenpay.ndk.Encrypt;
import java.io.UnsupportedEncodingException;

/* loaded from: classes10.dex */
public class KindaUtilityServiceImpl implements KUtilityService {
    @Override // com.tencent.kinda.gen.KUtilityService
    public String get3DesEncryptResult(String str) throws UnsupportedEncodingException {
        if (x8.K0(str)) {
            return "";
        }
        String strDesedeEncode = new Encrypt().desedeEncode(str);
        return x8.K0(strDesedeEncode) ? "" : strDesedeEncode;
    }

    @Override // com.tencent.kinda.gen.KUtilityService
    public String qmfCardStrLimitLen(String str, int i16) {
        return i16 < 0 ? str : r1.F0(str, i16);
    }
}
