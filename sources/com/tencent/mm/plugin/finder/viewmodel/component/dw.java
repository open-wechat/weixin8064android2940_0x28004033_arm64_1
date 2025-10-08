package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.activity.ComponentActivity;
import com.tencent.mm.plugin.finder.feed.ui.FinderProfileUI;
import com.tencent.mm.ui.vas.VASCommonFragment;

/* loaded from: classes2.dex */
public final class dw extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderProfileDrawerUIC f126156d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dw(FinderProfileDrawerUIC finderProfileDrawerUIC) {
        super(0);
        this.f126156d = finderProfileDrawerUIC;
    }

    @Override // di5.a
    public Object invoke() {
        VASCommonFragment vASCommonFragment = this.f126156d.f125608d;
        ComponentActivity componentActivity = vASCommonFragment != null ? vASCommonFragment.f197740p : null;
        FinderProfileUI finderProfileUI = componentActivity instanceof FinderProfileUI ? (FinderProfileUI) componentActivity : null;
        return Boolean.valueOf(finderProfileUI != null ? finderProfileUI.U6() : true);
    }
}
