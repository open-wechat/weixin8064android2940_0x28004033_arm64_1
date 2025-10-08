package com.tencent.mm.plugin.appbrand.appcache.predownload;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public final class k1 {

    /* renamed from: a */
    public static final k1 f71462a = new k1();

    /* renamed from: b */
    public static final h21.w0[] f71463b = {h21.w0.WALLET_MALL_INDEX, h21.w0.CHATTING, h21.w0.QRCODE, h21.w0.QRCODE_PRE, h21.w0.MP_PRELOAD, h21.w0.WX_OPEN_SDK_PRE_FETCH};

    /* renamed from: c */
    public static final zc1.a0 f71464c = new zc1.a0();

    /* renamed from: d */
    public static final ConcurrentHashMap f71465d = new ConcurrentHashMap();

    /* renamed from: e */
    public static final long f71466e = TimeUnit.MINUTES.toMillis(5);

    public final void a(List usernameList, h21.w0 scene, di5.a onSuccess) {
        kotlin.jvm.internal.o.g(usernameList, "usernameList");
        kotlin.jvm.internal.o.g(scene, "scene");
        kotlin.jvm.internal.o.g(onSuccess, "onSuccess");
        com.tencent.mm.plugin.appbrand.config.p.c(usernameList, scene, new g1(usernameList, onSuccess)).b(i1.f71455a);
    }
}
