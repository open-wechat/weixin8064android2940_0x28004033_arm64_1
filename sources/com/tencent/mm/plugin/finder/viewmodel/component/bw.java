package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout;

/* loaded from: classes2.dex */
public final class bw extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileDrawerUIC f125910d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bw(FinderProfileDrawerUIC finderProfileDrawerUIC) {
        super(0);
        this.f125910d = finderProfileDrawerUIC;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        bo2.q qVar = this.f125910d.f125610f;
        if (qVar != null) {
            FinderDraggableLayout.b(qVar, false, null, false, null, 15, null);
        }
        return oh5.f0.f319900a;
    }
}
