package com.tencent.mm.plugin.finder.live.widget;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class k6 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ v6 f112300d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k6(v6 v6Var) {
        super(3);
        this.f112300d = v6Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) throws Resources.NotFoundException {
        View view = (View) obj;
        int iIntValue = ((Number) obj2).intValue();
        qb2.ee musicItem = (qb2.ee) obj3;
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(musicItem, "musicItem");
        v6 v6Var = this.f112300d;
        int[] iArr = v6Var.f113402u1;
        if (iArr[0] == 0 || iArr[1] == 0) {
            view.getLocationOnScreen(iArr);
        }
        int i16 = iArr[0];
        int i17 = iArr[1];
        o55.r rVar = v6Var.f113401t1;
        rVar.a();
        rVar.h(view, new t6(v6Var), new u6(v6Var, musicItem, iIntValue), i16, i17);
        rVar.k(R.drawable.c5k);
        rVar.T = true;
        rVar.S = R.color.BW_100_Alpha_0_8;
        return oh5.f0.f319900a;
    }
}
