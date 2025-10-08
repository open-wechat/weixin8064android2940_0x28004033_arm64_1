package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;

/* loaded from: classes3.dex */
public final class ky extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ cz f107242d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ky(cz czVar) {
        super(1);
        this.f107242d = czVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        cz czVar = this.f107242d;
        if (czVar.F == null) {
            com.tencent.mm.plugin.finder.live.widget.im imVar = new com.tencent.mm.plugin.finder.live.widget.im(it, czVar);
            czVar.F = imVar;
            imVar.f112107k = new jy(czVar);
        }
        return oh5.f0.f319900a;
    }
}
