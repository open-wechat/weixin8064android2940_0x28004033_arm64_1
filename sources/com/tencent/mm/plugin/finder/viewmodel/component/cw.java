package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.feed.ui.FinderProfileUI;
import com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout;
import com.tencent.mm.ui.vas.VASActivity;

/* loaded from: classes2.dex */
public final class cw extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderProfileDrawerUIC f126038d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cw(FinderProfileDrawerUIC finderProfileDrawerUIC) {
        super(1);
        this.f126038d = finderProfileDrawerUIC;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        VASActivity vASActivity = (VASActivity) obj;
        FinderProfileDrawerUIC finderProfileDrawerUIC = this.f126038d;
        finderProfileDrawerUIC.f125616o = true;
        bo2.q qVar = finderProfileDrawerUIC.f125610f;
        if (qVar != null) {
            FinderDraggableLayout.m(qVar, false, 1, null);
        }
        FinderProfileUI finderProfileUI = vASActivity instanceof FinderProfileUI ? (FinderProfileUI) vASActivity : null;
        if (finderProfileUI != null) {
            finderProfileUI.f103740r = new bw(finderProfileDrawerUIC);
        }
        return oh5.f0.f319900a;
    }
}
