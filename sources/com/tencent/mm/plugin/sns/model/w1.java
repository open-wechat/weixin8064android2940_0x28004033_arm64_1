package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashSet;
import java.util.Set;
import wq4.q84;

/* loaded from: classes4.dex */
public class w1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q84 f154975d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f154976e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f154977f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f154978g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ i1 f154979h;

    public w1(i1 i1Var, q84 q84Var, int i16, String str, String str2) {
        this.f154979h = i1Var;
        this.f154975d = q84Var;
        this.f154976e = i16;
        this.f154977f = str;
        this.f154978g = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        Set set;
        q84 q84Var;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$7");
        i1 i1Var = this.f154979h;
        if (i1.d(i1Var).size() >= 60) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LazyerImageLoader2", "pushToImageLoaderImpl loaderlist.size:%d exceed, trim to MAX_DECODE_SIZE:%d", Integer.valueOf(i1.d(i1Var).size()), 60);
        }
        while (true) {
            int size = i1.d(i1Var).size();
            set = i1Var.f154506x;
            q84Var = this.f154975d;
            if (size < 60) {
                break;
            }
            a2 a2Var = (a2) i1.d(i1Var).removeFirst();
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LazyerImageLoader2", "[%s][media:%s] start pushToImageLoaderImpl too many,remove key:%s media:%s", "[image-flow]", q84Var.f408099d, a2.e(a2Var), a2Var.g());
            SnsMethodCalculate.markStartTimeMs("getKey", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$ImageLoader");
            SnsMethodCalculate.markEndTimeMs("getKey", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$ImageLoader");
            ((HashSet) set).remove(a2Var.f154253c);
        }
        a2 a2Var2 = new a2(this.f154979h, pw3.x0.y(this.f154976e, q84Var.f408099d), this.f154977f + this.f154978g, this.f154977f, this.f154975d, this.f154976e);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LazyerImageLoader2", "[%s][media:%s] start pushToImageLoaderImpl ImageLoader key:%s", "[image-flow]", q84Var.f408099d, a2.e(a2Var2));
        SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        SnsMethodCalculate.markStartTimeMs("getKey", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$ImageLoader");
        SnsMethodCalculate.markEndTimeMs("getKey", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$ImageLoader");
        mn0.h hVar = i1Var.f154485c;
        String str = a2Var2.f154253c;
        if (hVar.k(str)) {
            SnsMethodCalculate.markStartTimeMs("getKey", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$ImageLoader");
            SnsMethodCalculate.markEndTimeMs("getKey", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$ImageLoader");
            ((HashSet) set).remove(str);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LazyerImageLoader2", "[%s][media:%s] end pushToImageLoaderImpl ImageLoader key:%s for mMemoryCache already contains", "[image-flow]", q84Var.f408099d, a2.e(a2Var2));
        } else {
            if (!((HashSet) set).contains(a2.e(a2Var2))) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LazyerImageLoader2", "[%s][media:%s] end pushToImageLoaderImpl add ImageLoader key:%s ", "[image-flow]", q84Var.f408099d, a2.e(a2Var2));
                i1.d(i1Var).add(a2Var2);
                ((HashSet) set).add(a2.e(a2Var2));
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LazyerImageLoader2", "add loaderlist size:%d", Integer.valueOf(i1.d(i1Var).size()));
        String mediaId = q84Var.f408099d;
        int size2 = i1.d(i1Var).size();
        gx3.r0 r0Var = gx3.r0.f256900a;
        SnsMethodCalculate.markStartTimeMs("startImageLoader", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        ah0.v.N("SnsImageLoadReporter", new gx3.o0(mediaId, size2));
        SnsMethodCalculate.markEndTimeMs("startImageLoader", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
        SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        i1Var.q0();
        SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$7");
    }
}
