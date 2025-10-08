package com.tencent.mm.plugin.sns.ad.landingpage.helper.anim;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.ByteArrayOutputStream;

/* loaded from: classes4.dex */
public class k0 implements dm.j {
    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
        SnsMethodCalculate.markStartTimeMs("getCdnAuthInfo", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPagePagFileHelper$1");
        SnsMethodCalculate.markEndTimeMs("getCdnAuthInfo", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPagePagFileHelper$1");
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPagePagFileHelper$1");
        StringBuilder sb6 = new StringBuilder("callback, mediaId=");
        sb6.append(str);
        sb6.append(", startRet=");
        sb6.append(i16);
        sb6.append(", retCode=");
        sb6.append(gVar == null ? -1 : gVar.field_retCode);
        sb6.append(", onlyCheckExist=");
        sb6.append(z16);
        m2.j("AdLandingPagePagFileHelper", sb6.toString(), null);
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPagePagFileHelper$1");
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        SnsMethodCalculate.markStartTimeMs("decodePrepareResponse", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPagePagFileHelper$1");
        byte[] bArr2 = new byte[0];
        SnsMethodCalculate.markEndTimeMs("decodePrepareResponse", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPagePagFileHelper$1");
        return bArr2;
    }
}
