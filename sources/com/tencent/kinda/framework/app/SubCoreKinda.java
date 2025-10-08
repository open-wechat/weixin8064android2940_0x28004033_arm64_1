package com.tencent.kinda.framework.app;

import bv4.n0;
import bv4.w;
import cv4.b;
import nt0.c;
import rg0.j1;

@b
/* loaded from: classes4.dex */
public class SubCoreKinda extends w {
    public static final String TAG = "MicroMsg.SubCoreKinda";
    private KindaCacheStg cacheStg;
    private KindaConfigCacheStg configCacheStg;

    public static SubCoreKinda getCore() {
        return (SubCoreKinda) n0.c(SubCoreKinda.class);
    }

    public KindaCacheStg getCacheStg() {
        if (!j1.a()) {
            throw new c();
        }
        if (getCore().cacheStg == null) {
            getCore().cacheStg = new KindaCacheStg(j1.u().f345459f);
        }
        return getCore().cacheStg;
    }

    public KindaConfigCacheStg getConfigCacheStg() {
        if (!j1.a()) {
            throw new c();
        }
        if (getCore().configCacheStg == null) {
            getCore().configCacheStg = new KindaConfigCacheStg(j1.u().f345459f);
        }
        return getCore().configCacheStg;
    }
}
