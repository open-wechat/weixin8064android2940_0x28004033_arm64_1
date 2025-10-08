package com.tencent.mm.plugin.scanner.model;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.scanner.api.ScanGoodsRequest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes13.dex */
public final class q1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanGoodsRequest f149684d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f149685e;

    public q1(ScanGoodsRequest scanGoodsRequest, long j16) {
        this.f149684d = scanGoodsRequest;
        this.f149685e = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s1 s1Var = s1.f149694a;
        ScanGoodsRequest scanGoodsRequest = this.f149684d;
        String str = String.format("deco:%s,succ:%s,tips:%s", Arrays.copyOf(new Object[]{scanGoodsRequest.f149332p, scanGoodsRequest.f149333q, scanGoodsRequest.f149334r}, 3));
        kotlin.jvm.internal.o.f(str, "format(...)");
        ConcurrentHashMap concurrentHashMap = s1.f149698e;
        if (concurrentHashMap.containsKey(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanGoodsResourceManager", "loadResource set can not release", null);
            concurrentHashMap.put(str, Boolean.FALSE);
        }
        long j16 = this.f149685e;
        ScanGoodsRequest scanGoodsRequest2 = this.f149684d;
        ArrayList arrayList = new ArrayList();
        String decorationImagePath = scanGoodsRequest2.f149332p;
        kotlin.jvm.internal.o.f(decorationImagePath, "decorationImagePath");
        arrayList.add(new n1(decorationImagePath));
        String successImagePath = scanGoodsRequest2.f149333q;
        kotlin.jvm.internal.o.f(successImagePath, "successImagePath");
        arrayList.add(new n1(successImagePath));
        String scanTipsImagePath = scanGoodsRequest2.f149334r;
        kotlin.jvm.internal.o.f(scanTipsImagePath, "scanTipsImagePath");
        arrayList.add(new n1(scanTipsImagePath));
        l1 l1Var = new l1(j16, arrayList);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanGoodsResourceManager", "batchDecodeImage start", null);
        boolean z16 = false;
        for (n1 n1Var : l1Var.f149647b) {
            Bitmap bitmap = (Bitmap) s1.f149697d.get(n1Var.f149667a);
            if (bitmap == null || bitmap.isRecycled()) {
                ((rd5.t0) rd5.t0.f344539d).a(new m1(n1Var, new p1(l1Var)));
                z16 = true;
            } else {
                n1Var.f149669c = 2;
                n1Var.f149668b = 0;
            }
        }
        if (z16) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanGoodsResourceManager", "batchDecodeImage use cache no need to decode", null);
        s1Var.b(l1Var.f149646a, 0, "ok");
    }
}
