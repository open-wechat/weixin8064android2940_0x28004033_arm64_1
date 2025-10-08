package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout;
import com.tencent.mm.ui.vas.VASActivity;

/* loaded from: classes2.dex */
public final class ii extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ ki f126673d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ii(ki kiVar) {
        super(1);
        this.f126673d = kiVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        VASActivity vASActivity = (VASActivity) obj;
        ki kiVar = this.f126673d;
        bo2.q qVar = kiVar.f126902d;
        if (qVar != null) {
            FinderDraggableLayout.m(qVar, false, 1, null);
        }
        if (vASActivity != null) {
            vASActivity.setVasFinishInterceptor(new hi(kiVar));
        }
        return oh5.f0.f319900a;
    }
}
