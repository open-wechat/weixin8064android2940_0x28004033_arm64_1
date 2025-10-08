package com.tencent.mm.plugin.finder.live.viewmodel;

import android.content.res.Resources;
import android.view.View;
import wq4.k91;

/* loaded from: classes.dex */
public final class d9 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ o9 f110591d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d9(o9 o9Var) {
        super(2);
        this.f110591d = o9Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        k91 aliasInfo = (k91) obj;
        View itemView = (View) obj2;
        kotlin.jvm.internal.o.g(aliasInfo, "aliasInfo");
        kotlin.jvm.internal.o.g(itemView, "itemView");
        if (aliasInfo.getInteger(2) == 2) {
            o9 o9Var = this.f110591d;
            if (o9Var.f110860u) {
                int[] iArr = o9Var.f110854o;
                if (iArr[0] == 0 || iArr[1] == 0) {
                    String str = "onItemLongClickCallback before change x:" + iArr[0] + ", original y:" + iArr[1];
                    String str2 = o9Var.f110846d;
                    com.tencent.mm.sdk.platformtools.m2.j(str2, str, null);
                    itemView.getLocationOnScreen(iArr);
                    com.tencent.mm.sdk.platformtools.m2.j(str2, "onItemLongClickCallback after change x:" + iArr[0] + ", original y:" + iArr[1], null);
                }
                int i16 = iArr[0];
                int i17 = iArr[1];
                if (o9Var.f110851i == null) {
                    o9Var.f110851i = new o55.r(o9Var.getContext());
                }
                o55.r rVar = o9Var.f110851i;
                if (rVar != null) {
                    rVar.a();
                }
                o55.r rVar2 = o9Var.f110851i;
                if (rVar2 != null) {
                    rVar2.h(itemView, new l9(o9Var), new m9(o9Var, aliasInfo), i16, i17);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
