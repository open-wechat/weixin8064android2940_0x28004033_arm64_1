package com.tencent.mm.plugin.card.ui.v3;

import android.content.res.Resources;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.security.NoSuchAlgorithmException;
import wq4.n93;

/* loaded from: classes4.dex */
public final class m extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardHomePageV3UI f89962d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f89963e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(CardHomePageV3UI cardHomePageV3UI, boolean z16) {
        super(1);
        this.f89962d = cardHomePageV3UI;
        this.f89963e = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException, NoSuchAlgorithmException {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        boolean z16 = this.f89963e;
        CardHomePageV3UI cardHomePageV3UI = this.f89962d;
        if (fVar != null) {
            m2.j(cardHomePageV3UI.f89855e, "errType: " + fVar.f66520a + ", errCode: " + fVar.f66521b + ", errMsg: " + fVar.f66522c, null);
            if (fVar.f66520a == 0 && fVar.f66521b == 0) {
                n93 n93Var = (n93) fVar.f66523d;
                if (n93Var != null) {
                    m2.j(cardHomePageV3UI.f89855e, "retcode: " + n93Var.f405515d + ", retmsg: " + n93Var.f405516e, null);
                    if (n93Var.f405515d == 0) {
                        cardHomePageV3UI.f89864q = n93Var.f405518g;
                        cardHomePageV3UI.f89865r = n93Var.f405519h >= 1;
                        cardHomePageV3UI.f89867t = true;
                        cardHomePageV3UI.Q6(n93Var.f405522n);
                        cardHomePageV3UI.O6(n93Var.f405517f);
                        if (z16) {
                            cardHomePageV3UI.f89863p.clear();
                        }
                        cardHomePageV3UI.M6(n93Var.f405520i);
                        cardHomePageV3UI.N6(n93Var.f405521m);
                    } else {
                        um1.a0.r(cardHomePageV3UI.getContext(), n93Var.f405516e);
                    }
                }
            } else {
                um1.a0.q(cardHomePageV3UI.getContext(), "");
            }
        }
        cardHomePageV3UI.f89866s = false;
        if (!z16) {
            RefreshLoadMoreLayout refreshLoadMoreLayout = cardHomePageV3UI.f89857g;
            if (refreshLoadMoreLayout == null) {
                kotlin.jvm.internal.o.o("mRefreshLayout");
                throw null;
            }
            refreshLoadMoreLayout.N(0);
        }
        return oh5.f0.f319900a;
    }
}
