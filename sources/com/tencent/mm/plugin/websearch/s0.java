package com.tencent.mm.plugin.websearch;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class s0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final boolean f171606d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t0 f171607e;

    public s0(t0 t0Var, boolean z16) {
        this.f171607e = t0Var;
        this.f171606d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f171607e.getClass();
        if (!a3.q()) {
            m2.j("MicroMsg.WebSearch.PluginWebSearch", "only work in main process", null);
            return;
        }
        m2.j("MicroMsg.WebSearch.PluginWebSearch", "checkWebSearchTemplate %b", Boolean.valueOf(this.f171606d));
        int[] iArr = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11};
        for (int i16 = 0; i16 < 12; i16++) {
            o1.f(iArr[i16]).g();
        }
    }
}
