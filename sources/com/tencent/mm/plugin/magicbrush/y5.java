package com.tencent.mm.plugin.magicbrush;

@cv4.b
/* loaded from: classes8.dex */
public final class y5 extends bv4.w implements a4 {
    public synchronized void aa(String scene) {
        kotlin.jvm.internal.o.g(scene, "scene");
        com.tencent.mm.sdk.platformtools.m2.j("MagicBrushPreloadFeatureService", "try to preload MB 2.0 env for ".concat(scene), null);
        ((rd5.t0) rd5.t0.f344539d).p(new x5(scene));
    }
}
