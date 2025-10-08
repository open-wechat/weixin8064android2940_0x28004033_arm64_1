package com.tencent.mm.plugin.profile.ui.tab;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.ContactInfoUI;
import com.tencent.mm.plugin.profile.ui.widget.BizProfileServiceInfoDrawer;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import java.util.LinkedList;
import java.util.List;
import wq4.hk;
import wq4.wk;
import wq4.xk;

/* loaded from: classes9.dex */
public final class n3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ContactWidgetTabBizInfo f145296d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3(ContactWidgetTabBizInfo contactWidgetTabBizInfo) {
        super(0);
        this.f145296d = contactWidgetTabBizInfo;
    }

    @Override // di5.a
    public Object invoke() {
        wk wkVar;
        xk xkVar;
        LinkedList linkedList;
        ContactWidgetTabBizInfo contactWidgetTabBizInfo = this.f145296d;
        hk hkVar = contactWidgetTabBizInfo.f145151p;
        if (!((hkVar == null || (wkVar = hkVar.f400835i) == null || (xkVar = wkVar.f413497d) == null || (linkedList = xkVar.f414403g) == null || !linkedList.isEmpty()) ? false : true)) {
            if (contactWidgetTabBizInfo.T != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetTabBizInfo", "half screen menu is showing, return", null);
            } else {
                hk hkVar2 = contactWidgetTabBizInfo.f145151p;
                kotlin.jvm.internal.o.d(hkVar2);
                xk MenuInfo = hkVar2.f400835i.f413497d;
                kotlin.jvm.internal.o.f(MenuInfo, "MenuInfo");
                com.tencent.mm.storage.d3 d3Var = contactWidgetTabBizInfo.f145148m;
                List listB = cg3.z.b(MenuInfo, d3Var != null && d3Var.u2());
                final ContactInfoUI contactInfoUI = contactWidgetTabBizInfo.f145141d;
                if (contactInfoUI instanceof Activity) {
                    com.tencent.mm.storage.d3 d3Var2 = contactWidgetTabBizInfo.f145148m;
                    int i16 = d3Var2 != null ? d3Var2.f248408q1 : 0;
                    int i17 = BizProfileServiceInfoDrawer.f145487z;
                    kotlin.jvm.internal.o.d(contactInfoUI);
                    Window window = contactInfoUI.getWindow();
                    kotlin.jvm.internal.o.f(window, "getWindow(...)");
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizProfileServiceInfoDrawer", "createDrawerToAttachWindow", null);
                    final BizProfileServiceInfoDrawer bizProfileServiceInfoDrawer = new BizProfileServiceInfoDrawer(contactInfoUI);
                    Point pointB = nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
                    int i18 = pointB.x;
                    int i19 = pointB.y;
                    System.nanoTime();
                    boolean z16 = oj.y() || oj.Q() || oj.A();
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                    if (!z16) {
                        if (i19 >= i18) {
                            i18 = i19;
                        }
                        i19 = i18;
                    }
                    bizProfileServiceInfoDrawer.setTopOffset((int) (i19 * 0.25f));
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                    kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
                    pg3.f fVar = new pg3.f(new hg3.u(contactInfoUI));
                    h0Var.f292782d = fVar;
                    Context context = bizProfileServiceInfoDrawer.getContext();
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    fVar.f327109i = context;
                    fVar.f327107g = bizProfileServiceInfoDrawer;
                    bizProfileServiceInfoDrawer.setSquaresBackgroundResource(R.drawable.ctq);
                    bizProfileServiceInfoDrawer.setEnableClickBackgroundToCloseDrawer(true);
                    bizProfileServiceInfoDrawer.h(fVar);
                    bizProfileServiceInfoDrawer.setBuilder((pg3.f) h0Var.f292782d);
                    window.getDecorView().post(new pg3.b(contactInfoUI, layoutParams, window, bizProfileServiceInfoDrawer, h0Var, i16));
                    contactInfoUI.getLifecycle().a(new androidx.lifecycle.x() { // from class: com.tencent.mm.plugin.profile.ui.widget.BizProfileServiceInfoDrawer$Companion$createDrawerToAttachWindow$2
                        @l0(m.ON_DESTROY)
                        public final void onDestroy() {
                            bizProfileServiceInfoDrawer.b();
                            ((MMFragmentActivity) contactInfoUI).getLifecycle().c(this);
                        }
                    });
                    bizProfileServiceInfoDrawer.h(new a4(bizProfileServiceInfoDrawer, contactWidgetTabBizInfo));
                    contactWidgetTabBizInfo.T = bizProfileServiceInfoDrawer;
                    View view = contactWidgetTabBizInfo.P;
                    if (view == null) {
                        kotlin.jvm.internal.o.o("contentView");
                        throw null;
                    }
                    view.post(new b4(contactWidgetTabBizInfo, listB));
                }
            }
        }
        hg3.q.f261494a.a(contactWidgetTabBizInfo.f145148m, 2, contactWidgetTabBizInfo.f145150o, contactWidgetTabBizInfo.f145144g, contactWidgetTabBizInfo.g());
        return oh5.f0.f319900a;
    }
}
