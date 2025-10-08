package com.tencent.mm.plugin.appbrand.service;

import android.webkit.JavascriptInterface;

/* loaded from: classes8.dex */
public class y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f83644a;

    public y(j jVar, k kVar) {
        this.f83644a = jVar;
    }

    @JavascriptInterface
    public int exec(int i16) {
        j jVar = this.f83644a;
        try {
            Object obj = r41.d.f341919c.a(((c0) jVar.F()).getAppId()).f341922b.get(Integer.valueOf(i16));
            kotlin.jvm.internal.o.d(obj);
            return ((r41.c) obj).f341917a.getVirtualElementId();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandMiniProgramServiceLogicImpWC", e16, "MagicBrushViewIdTransfer failed. [%d] [%s]", Integer.valueOf(i16), ((c0) jVar.F()).getAppId());
            return -1;
        }
    }
}
