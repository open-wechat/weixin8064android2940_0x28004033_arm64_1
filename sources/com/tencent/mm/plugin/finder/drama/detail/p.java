package com.tencent.mm.plugin.finder.drama.detail;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout;
import oh5.f0;

/* loaded from: classes2.dex */
public final class p extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f99490d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(s sVar) {
        super(1);
        this.f99490d = sVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        bo2.q qVar = this.f99490d.f99497g;
        if (qVar != null) {
            FinderDraggableLayout.m(qVar, false, 1, null);
        }
        return f0.f319900a;
    }
}
