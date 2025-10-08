package com.tencent.mm.feature.brandecs.aff;

import android.util.Log;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.mm.brand_service.a;
import cv.n2;
import iw1.d0;
import iw1.e0;
import j23.t;
import kotlin.Metadata;
import lf0.f;
import lf0.g;
import nu.i;
import ou.c0;
import ou.o0;
import oy1.e;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0004H\u0016J\b\u0010\f\u001a\u00020\u0006H\u0016J\b\u0010\r\u001a\u00020\u0006H\u0016J\u0012\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016\u00a8\u0006\u0014"}, d2 = {"Lcom/tencent/mm/feature/brandecs/aff/AffBrandEcsCppToNativeManagerImpl;", "Lcom/tencent/wechat/mm/brand_service/a;", "Loh5/f0;", "forceInitBrsAffEnv", "", "getLocalCanvasPkgVersion", "", "getAllowEmptyListResortSwitch", "", "getSyncServerTimeMs", "dictId", "registerDIct", "checkBrandListDBHasStartCompression", "checkBrandNotiListDBHasStartCompression", "Lcom/tencent/wechat/mm/brand_service/h;", "msgInfo", "", "getDigest", "<init>", "()V", "plugin-brandecs_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class AffBrandEcsCppToNativeManagerImpl implements a {
    @Override // com.tencent.wechat.mm.brand_service.a
    public boolean checkBrandListDBHasStartCompression() {
        return false;
    }

    @Override // com.tencent.wechat.mm.brand_service.a
    public boolean checkBrandNotiListDBHasStartCompression() {
        return false;
    }

    @Override // com.tencent.wechat.mm.brand_service.a
    public void forceInitBrsAffEnv() {
        n2.f206282a.e();
    }

    @Override // com.tencent.wechat.mm.brand_service.a
    public boolean getAllowEmptyListResortSwitch() {
        return ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_biz_time_empty_list_resort, 0) == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    @Override // com.tencent.wechat.mm.brand_service.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String getDigest(com.tencent.wechat.mm.brand_service.h r9) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 325
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.feature.brandecs.aff.AffBrandEcsCppToNativeManagerImpl.getDigest(com.tencent.wechat.mm.brand_service.h):java.lang.String");
    }

    @Override // com.tencent.wechat.mm.brand_service.a
    public int getLocalCanvasPkgVersion() throws Throwable {
        String strBa;
        t tVarB0;
        o0 o0Var = (o0) ((i) n0.c(i.class));
        c0 c0Var = o0Var.f322418e;
        if (c0Var == null || (tVarB0 = c0Var.b0()) == null || (strBa = tVarB0.e()) == null) {
            strBa = ((w33.e) ((x33.i) n0.c(x33.i.class))).Ba(o0Var.ya());
        }
        int iOptInt = 0;
        try {
            iOptInt = new g(strBa).optInt("updateUnixTimeStamp", 0);
        } catch (f e16) {
            m2.e("MicroMsg.AffBrandServiceCppToNativeManagerImpl", "parse pkg config fail, cause by: " + Log.getStackTraceString(e16), null);
        }
        m2.j("MicroMsg.AffBrandServiceCppToNativeManagerImpl", "get local canvas pkg version: " + iOptInt, null);
        return iOptInt;
    }

    @Override // com.tencent.wechat.mm.brand_service.a
    public long getSyncServerTimeMs() {
        return 0L;
    }

    @Override // com.tencent.wechat.mm.brand_service.a
    public boolean registerDIct(int dictId) {
        return true;
    }
}
