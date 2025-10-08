package com.tencent.mm.plugin.nearby.ui;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.x7;
import r53.i3;
import tw4.e6;

/* loaded from: classes7.dex */
public class h1 implements e6 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NearbySayHiListUI f143316a;

    public h1(NearbySayHiListUI nearbySayHiListUI) {
        this.f143316a = nearbySayHiListUI;
    }

    @Override // tw4.e6
    public void a(Object obj) {
        if (obj == null) {
            m2.e("MicroMsg.SayHiListUI", "onItemDel object null", null);
            return;
        }
        rg0.j1.b().c();
        ((x7) ((u1) ((i3) rg0.j1.s(i3.class))).Ca()).x0(obj.toString());
        this.f143316a.f143284f.f();
    }
}
