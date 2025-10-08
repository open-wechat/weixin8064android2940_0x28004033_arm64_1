package com.tencent.mm.plugin.textstatus.ui;

import android.widget.FrameLayout;

/* loaded from: classes10.dex */
public final class nc extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ oc f164202d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f164203e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nc(oc ocVar, FrameLayout frameLayout) {
        super(1);
        this.f164202d = ocVar;
        this.f164203e = frameLayout;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        y64.b it = (y64.b) obj;
        kotlin.jvm.internal.o.g(it, "it");
        oc ocVar = this.f164202d;
        boolean z16 = ocVar.f164223b;
        FrameLayout frameLayout = this.f164203e;
        if (frameLayout != null) {
            ocVar.a(frameLayout);
        }
        return oh5.f0.f319900a;
    }
}
