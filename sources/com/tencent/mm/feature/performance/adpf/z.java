package com.tencent.mm.feature.performance.adpf;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes10.dex */
public final class z extends wg.f {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.l f63572b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ di5.l f63573c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f63574d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f63575e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(di5.l lVar, di5.l lVar2, di5.l lVar3, di5.l lVar4) {
        super(true);
        this.f63572b = lVar;
        this.f63573c = lVar2;
        this.f63574d = lVar3;
        this.f63575e = lVar4;
    }

    @Override // wg.f, wg.g
    public boolean b(wg.c batteryState, int i16) {
        kotlin.jvm.internal.o.g(batteryState, "batteryState");
        this.f63572b.invoke(Integer.valueOf(i16));
        this.f63573c.invoke(Boolean.valueOf(batteryState.d()));
        return !this.f391855a;
    }

    @Override // wg.f, wg.g
    public boolean c(wg.c batteryState, String event) {
        kotlin.jvm.internal.o.g(batteryState, "batteryState");
        kotlin.jvm.internal.o.g(event, "event");
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (kotlin.jvm.internal.o.b(event, dh.e1.a(context))) {
            this.f63575e.invoke(Boolean.valueOf(batteryState.c()));
        }
        this.f63573c.invoke(Boolean.valueOf(batteryState.d()));
        return super.c(batteryState, event);
    }

    @Override // wg.f, wg.g
    public boolean g(wg.c batteryState, int i16) {
        kotlin.jvm.internal.o.g(batteryState, "batteryState");
        this.f63574d.invoke(Integer.valueOf(i16));
        this.f63573c.invoke(Boolean.valueOf(batteryState.d()));
        return !this.f391855a;
    }
}
