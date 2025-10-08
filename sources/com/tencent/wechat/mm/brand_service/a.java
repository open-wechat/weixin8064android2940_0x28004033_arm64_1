package com.tencent.wechat.mm.brand_service;

/* loaded from: classes12.dex */
public interface a {
    boolean checkBrandListDBHasStartCompression();

    boolean checkBrandNotiListDBHasStartCompression();

    void forceInitBrsAffEnv();

    boolean getAllowEmptyListResortSwitch();

    String getDigest(h hVar);

    int getLocalCanvasPkgVersion();

    long getSyncServerTimeMs();

    boolean registerDIct(int i16);
}
