package com.tencent.mm.plugin.scanner.model;

import com.tencent.mm.plugin.scanner.api.ScanGoodsRequest;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes13.dex */
public final class r1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f149690d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ScanGoodsRequest f149691e;

    public r1(String str, ScanGoodsRequest scanGoodsRequest) {
        this.f149690d = str;
        this.f149691e = scanGoodsRequest;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ConcurrentHashMap concurrentHashMap = s1.f149698e;
        String str = this.f149690d;
        if (kotlin.jvm.internal.o.b(concurrentHashMap.get(str), Boolean.TRUE)) {
            s1 s1Var = s1.f149694a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanGoodsResourceManager", "releaseResource requestKey: %s", str);
            concurrentHashMap.remove(str);
            ScanGoodsRequest scanGoodsRequest = this.f149691e;
            String decorationImagePath = scanGoodsRequest.f149332p;
            kotlin.jvm.internal.o.f(decorationImagePath, "decorationImagePath");
            s1Var.c(decorationImagePath);
            String successImagePath = scanGoodsRequest.f149333q;
            kotlin.jvm.internal.o.f(successImagePath, "successImagePath");
            s1Var.c(successImagePath);
            String scanTipsImagePath = scanGoodsRequest.f149334r;
            kotlin.jvm.internal.o.f(scanTipsImagePath, "scanTipsImagePath");
            s1Var.c(scanTipsImagePath);
        }
    }
}
