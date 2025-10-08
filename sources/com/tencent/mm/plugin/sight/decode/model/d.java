package com.tencent.mm.plugin.sight.decode.model;

import bv4.n0;
import com.tencent.mm.feature.sight.api.ISightJNIService;

/* loaded from: classes4.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f152669d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f152670e;

    public d(s sVar, int i16) {
        this.f152670e = sVar;
        this.f152669d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        System.currentTimeMillis();
        ((ISightJNIService) n0.c(ISightJNIService.class)).freeObj(this.f152669d);
        this.f152670e.hashCode();
        System.currentTimeMillis();
    }
}
