package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class g8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ViewGroup f106720d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g8(ViewGroup viewGroup) {
        super(0);
        this.f106720d = viewGroup;
    }

    @Override // di5.a
    public Object invoke() {
        int i16;
        com.tencent.mm.ui.pg pgVarA = com.tencent.mm.ui.qg.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
        System.nanoTime();
        boolean z16 = com.tencent.mm.ui.oj.y() || com.tencent.mm.ui.oj.Q() || com.tencent.mm.ui.oj.A();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        int i17 = pgVarA.f196354a;
        if (!z16 && i17 > (i16 = pgVarA.f196355b)) {
            i17 = i16;
        }
        return Integer.valueOf((i17 - (this.f106720d.getContext().getResources().getDimensionPixelSize(R.dimen.c9) * 2)) / 4);
    }
}
