package com.tencent.mm.plugin.finder.assist;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.feed.ui.FinderProfileUI;
import com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout;
import com.tencent.mm.ui.vas.VASActivity;

/* loaded from: classes2.dex */
public final class k3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bo2.q f96833d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f96834e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3(bo2.q qVar, di5.a aVar) {
        super(1);
        this.f96833d = qVar;
        this.f96834e = aVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        VASActivity vASActivity = (VASActivity) obj;
        bo2.q qVar = this.f96833d;
        FinderDraggableLayout.m(qVar, false, 1, null);
        FinderProfileUI finderProfileUI = vASActivity instanceof FinderProfileUI ? (FinderProfileUI) vASActivity : null;
        if (finderProfileUI != null) {
            finderProfileUI.f103740r = new j3(qVar, this.f96834e, vASActivity);
        }
        return oh5.f0.f319900a;
    }
}
