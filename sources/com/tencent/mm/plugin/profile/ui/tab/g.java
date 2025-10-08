package com.tencent.mm.plugin.profile.ui.tab;

import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f145221d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f145222e;

    public g(di5.l lVar, ArrayList arrayList) {
        this.f145221d = lVar;
        this.f145222e = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList it = this.f145222e;
        kotlin.jvm.internal.o.f(it, "$it");
        this.f145221d.invoke(it);
    }
}
