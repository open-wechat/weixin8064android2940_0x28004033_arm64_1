package com.tencent.mm.pluginsdk.model.app;

import java.util.HashMap;

/* loaded from: classes9.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f178690d;

    public i(f fVar) {
        this.f178690d = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((HashMap) this.f178690d.f178655d).clear();
    }
}
