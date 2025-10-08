package com.tencent.mm.plugin.card.ui.v3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import wq4.pc5;

/* loaded from: classes4.dex */
public final class n extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardHomePageV3UI f89966d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f89967e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(CardHomePageV3UI cardHomePageV3UI, String str) {
        super(1);
        this.f89966d = cardHomePageV3UI;
        this.f89967e = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = CardHomePageV3UI.f89854z;
        CardHomePageV3UI cardHomePageV3UI = this.f89966d;
        cardHomePageV3UI.getClass();
        if (fVar == null) {
            return null;
        }
        String str = "errType: " + fVar.f66520a + ", errCode: " + fVar.f66521b + ", errMsg: " + fVar.f66522c;
        String str2 = cardHomePageV3UI.f89855e;
        m2.j(str2, str, null);
        int i17 = fVar.f66520a;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i17 == 0 && fVar.f66521b == 0) {
            pc5 pc5Var = (pc5) fVar.f66523d;
            if (pc5Var == null) {
                return null;
            }
            m2.j(str2, "retcode: " + pc5Var.f407285d + ", retmsg: " + pc5Var.f407286e, null);
            if (pc5Var.f407285d == 0) {
                ArrayList arrayList = cardHomePageV3UI.f89863p;
                boolean z16 = true;
                int size = arrayList.size() - 1;
                while (true) {
                    if (-1 >= size) {
                        z16 = false;
                        break;
                    }
                    if (kotlin.jvm.internal.o.b(((a) arrayList.get(size)).a().f400194e, this.f89967e)) {
                        arrayList.remove(size);
                        break;
                    }
                    size--;
                }
                if (z16) {
                    WxRecyclerAdapter wxRecyclerAdapter = cardHomePageV3UI.f89862o;
                    if (wxRecyclerAdapter == null) {
                        kotlin.jvm.internal.o.o("mPageAdapter");
                        throw null;
                    }
                    wxRecyclerAdapter.notifyDataSetChanged();
                }
                cardHomePageV3UI.P6();
            } else {
                um1.a0.r(cardHomePageV3UI.getContext(), pc5Var.f407286e);
            }
        } else {
            um1.a0.q(cardHomePageV3UI.getContext(), "");
        }
        return f0Var;
    }
}
