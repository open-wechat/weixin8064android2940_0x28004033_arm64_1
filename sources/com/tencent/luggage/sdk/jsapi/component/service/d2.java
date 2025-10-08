package com.tencent.luggage.sdk.jsapi.component.service;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.udr.api.WxUdrResource;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes6.dex */
public final class d2 implements wv4.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f28909a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z1 f28910b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f28911c;

    public d2(AtomicReference atomicReference, z1 z1Var, CountDownLatch countDownLatch) {
        this.f28909a = atomicReference;
        this.f28910b = z1Var;
        this.f28911c = countDownLatch;
    }

    @Override // wv4.i
    public void a(int i16, int i17, String projectId, String str, int i18) {
        kotlin.jvm.internal.o.g(projectId, "projectId");
        AtomicReference atomicReference = this.f28909a;
        Object obj = atomicReference.get();
        Boolean bool = Boolean.FALSE;
        if (kotlin.jvm.internal.o.b(obj, bool)) {
            return;
        }
        CountDownLatch countDownLatch = this.f28911c;
        if (i16 == 1) {
            m2.j("Luggage.WAUDRLogic", "no need to update: " + str + ", " + i18, null);
            countDownLatch.countDown();
            return;
        }
        m2.e("Luggage.WAUDRLogic", "download " + str + ": " + i18 + " fail, errno: " + i16 + ", errcode: " + i17, null);
        atomicReference.set(bool);
        while (countDownLatch.getCount() > 0) {
            countDownLatch.countDown();
        }
    }

    @Override // wv4.i
    public void c(String projectId, String name, int i16) {
        kotlin.jvm.internal.o.g(projectId, "projectId");
        kotlin.jvm.internal.o.g(name, "name");
        if (kotlin.jvm.internal.o.b(this.f28909a.get(), Boolean.FALSE)) {
            return;
        }
        m2.j("Luggage.WAUDRLogic", "download " + name + ": " + i16 + " successfully", null);
        f2 f2Var = g2.f28937a;
        z1 info = this.f28910b;
        kotlin.jvm.internal.o.g(info, "info");
        WxUdrResource wxUdrResourceMa = ((com.tencent.mm.udr.r0) ((com.tencent.mm.udr.e0) bv4.n0.c(com.tencent.mm.udr.e0.class))).ma("ilinkres_14beccb0", info.f29083a);
        String path = wxUdrResourceMa != null ? wxUdrResourceMa.getPath() : null;
        if (path != null) {
            m2.j("Luggage.WAUDRLogic", "save Path: ".concat(path), null);
            ((r4) ((oh5.n) g2.f28938b).getValue()).putString(info.f29083a + info.f29084b, path);
        }
        this.f28911c.countDown();
    }
}
