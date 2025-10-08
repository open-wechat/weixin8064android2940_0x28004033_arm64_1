package com.tencent.mm.pluginsdk.ui.otherway.halfscreen;

import hl.k1;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class b extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ c f180518d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar) {
        super(0);
        this.f180518d = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new k1(this.f180518d.getRootView());
    }
}
