package com.tencent.mm.plugin.sight.decode.model;

import bv4.n0;
import com.tencent.mm.feature.sight.api.ISightJNIService;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class c implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            ((ISightJNIService) n0.c(ISightJNIService.class)).freeAll();
        } catch (Exception e16) {
            m2.e("MicroMsg.SightPlayController", "free all sight error", null);
            m2.n("MicroMsg.SightPlayController", e16, "", new Object[0]);
        }
        m2.j("MicroMsg.SightPlayController", "free all, use %d ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }
}
