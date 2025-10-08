package com.tencent.mm.plugin.appbrand.video.player.thumb;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final p f85645d = new p();

    public p() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        p63.h hVar = new p63.h();
        oh5.g gVar = a0.f85611f;
        a0 engine = (a0) a0.f85611f.getValue();
        kotlin.jvm.internal.o.g(engine, "engine");
        m2.j("MMMarsTaskDistributor", "bindMarsEngineService engine:" + engine, null);
        hVar.f325291a = engine;
        engine.f85612d = new p63.g(hVar);
        engine.f85613e = new p63.e(hVar);
        return hVar;
    }
}
