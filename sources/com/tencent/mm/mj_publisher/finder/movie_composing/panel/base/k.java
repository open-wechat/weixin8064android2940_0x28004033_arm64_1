package com.tencent.mm.mj_publisher.finder.movie_composing.panel.base;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Map;

/* loaded from: classes6.dex */
public abstract class k extends ao0.p implements n {

    /* renamed from: w */
    public BaseComposingPanel f65158w;

    /* renamed from: x */
    public final oh5.g f65159x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f65159x = oh5.h.a(new j(this));
    }

    public static void O3(k kVar, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: closeSelf");
        }
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        BaseComposingPanel baseComposingPanel = kVar.f65158w;
        if (baseComposingPanel != null) {
            baseComposingPanel.e(z16, true);
        }
    }

    public static Object P3(k kVar, String key, Object obj, int i16, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPanelArguments");
        }
        if ((i16 & 2) != 0) {
            obj = null;
        }
        kVar.getClass();
        kotlin.jvm.internal.o.g(key, "key");
        BaseComposingPanel baseComposingPanel = kVar.f65158w;
        if (baseComposingPanel != null) {
            return baseComposingPanel.j(key, obj);
        }
        return null;
    }

    public static void d4(k kVar, k childPanelUIC, Map map, kq0.b entrance, m mVar, o oVar, int i16, Object obj) {
        kq0.d panelLevel;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openChildPanel");
        }
        Map map2 = (i16 & 2) != 0 ? null : map;
        if ((i16 & 4) != 0) {
            entrance = kq0.b.f293544e;
        }
        m mVar2 = (i16 & 8) != 0 ? null : mVar;
        o oVar2 = (i16 & 16) != 0 ? null : oVar;
        kVar.getClass();
        kotlin.jvm.internal.o.g(childPanelUIC, "childPanelUIC");
        kotlin.jvm.internal.o.g(entrance, "entrance");
        BaseComposingPanel baseComposingPanel = kVar.f65158w;
        if (baseComposingPanel == null || (panelLevel = baseComposingPanel.getPanelLevel()) == null) {
            panelLevel = kq0.d.f293554f;
        }
        kVar.c4(childPanelUIC, map2, new kq0.e(entrance, panelLevel), mVar2, oVar2);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.n
    public final void A1(q composingPanel) {
        kotlin.jvm.internal.o.g(composingPanel, "composingPanel");
        X3();
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.n
    public final void G(q composingPanel) {
        kotlin.jvm.internal.o.g(composingPanel, "composingPanel");
        q4((BaseComposingPanel) composingPanel);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.n
    public final void M2(q composingPanel) {
        kotlin.jvm.internal.o.g(composingPanel, "composingPanel");
        V3();
    }

    public final androidx.lifecycle.y Q3() {
        BaseComposingPanel baseComposingPanel = this.f65158w;
        return baseComposingPanel != null ? baseComposingPanel : getActivity();
    }

    public final boolean R3() {
        BaseComposingPanel baseComposingPanel = this.f65158w;
        return baseComposingPanel != null && baseComposingPanel.isShown();
    }

    public abstract BaseComposingPanel S3();

    /* renamed from: T3 */
    public void q4(BaseComposingPanel panel) {
        kotlin.jvm.internal.o.g(panel, "panel");
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.n
    public final void U1(q composingPanel) {
        kotlin.jvm.internal.o.g(composingPanel, "composingPanel");
        Y3();
    }

    public abstract void U3(BaseComposingPanel baseComposingPanel);

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.n
    public final void V0(q composingPanel) {
        kotlin.jvm.internal.o.g(composingPanel, "composingPanel");
        U3((BaseComposingPanel) composingPanel);
    }

    public void V3() {
    }

    public void W3(BaseComposingPanel panel) {
        kotlin.jvm.internal.o.g(panel, "panel");
    }

    public void X3() {
    }

    public void Y3() {
    }

    public void a4(BaseComposingPanel panel) {
        kotlin.jvm.internal.o.g(panel, "panel");
    }

    public final void b4(BaseComposingPanel childPanel) {
        kotlin.jvm.internal.o.g(childPanel, "childPanel");
        BaseComposingPanel baseComposingPanel = this.f65158w;
        if (baseComposingPanel != null) {
            ViewGroup viewGroup = baseComposingPanel.f65124f;
            if (viewGroup == null) {
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                viewGroup = null;
            }
            ViewGroup viewGroup2 = viewGroup;
            if (viewGroup2 != null) {
                yo0.e childPanelNavigation = baseComposingPanel.getChildPanelNavigation();
                kq0.e eVar = new kq0.e(baseComposingPanel.getEntrance(), baseComposingPanel.getPanelLevel());
                yo0.b bVar = (yo0.b) childPanelNavigation;
                bVar.getClass();
                bVar.d(childPanel, viewGroup2, eVar, null, null, null, true);
            }
        }
    }

    public final void c4(k childPanelUIC, Map map, kq0.e panelEntrance, m mVar, o oVar) {
        kotlin.jvm.internal.o.g(childPanelUIC, "childPanelUIC");
        kotlin.jvm.internal.o.g(panelEntrance, "panelEntrance");
        yo0.e eVar = (yo0.e) ((oh5.n) this.f65159x).getValue();
        if (eVar != null) {
            yo0.e.c(eVar, childPanelUIC, map, panelEntrance, mVar, oVar, false, 32, null);
        }
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.n
    public final void d3(q composingPanel) {
        kotlin.jvm.internal.o.g(composingPanel, "composingPanel");
        a4((BaseComposingPanel) composingPanel);
    }

    @Override // d05.o, d05.p
    public View getFindViewIdRootView() {
        return this.f65158w;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        BaseComposingPanel baseComposingPanel = this.f65158w;
        boolean z16 = false;
        if (baseComposingPanel != null && baseComposingPanel.q()) {
            z16 = true;
        }
        if (z16) {
            return true;
        }
        return super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        BaseComposingPanel baseComposingPanel = this.f65158w;
        if (baseComposingPanel != null) {
            baseComposingPanel.f65128m.remove(this);
        }
        BaseComposingPanel baseComposingPanel2 = this.f65158w;
        if (baseComposingPanel2 != null) {
            baseComposingPanel2.g();
        }
    }

    @Override // ao0.p, com.tencent.mm.ui.component.UIComponent
    public final void onViewCreated(View contentView) {
        kotlin.jvm.internal.o.g(contentView, "contentView");
        super.onViewCreated(contentView);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.n
    public final void u(q composingPanel) {
        kotlin.jvm.internal.o.g(composingPanel, "composingPanel");
        W3((BaseComposingPanel) composingPanel);
    }
}
