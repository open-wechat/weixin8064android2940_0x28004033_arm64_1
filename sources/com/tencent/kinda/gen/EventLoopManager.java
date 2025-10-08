package com.tencent.kinda.gen;

/* loaded from: classes10.dex */
public interface EventLoopManager {
    KEventLoop getBackGroundEventLoop();

    KEventLoop getMakeSureUIEventLoop();

    KEventLoop getUIEventLoop();
}
