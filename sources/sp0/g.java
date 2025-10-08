package sp0;

import android.content.Context;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.viewpager.widget.ViewPager;
import ao0.g0;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.sticker.subviews.EmotionView;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.sticker.subviews.WhenWhereView;
import com.tencent.mm.mj_publisher.finder.movie_composing.widgets.MJSlidingTabLayout;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ph5.n0;

/* loaded from: classes6.dex */
public final class g extends BaseComposingPanel {
    public final oh5.g A;
    public final oh5.g B;
    public a C;
    public final ArrayList D;
    public final d E;
    public up0.a F;
    public final di5.l G;
    public final di5.l H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Context context) {
        super(context, null, 0, 6, null);
        kotlin.jvm.internal.o.g(context, "context");
        this.A = oh5.h.a(new c(this));
        this.B = oh5.h.a(new e(this));
        this.D = new ArrayList();
        this.E = new d(this);
        this.G = new b(this);
        this.H = new f(this);
    }

    private final MJSlidingTabLayout getTabLayout() {
        Object value = ((oh5.n) this.A).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (MJSlidingTabLayout) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ViewPager getViewPager() {
        Object value = ((oh5.n) this.B).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (ViewPager) value;
    }

    public final void C(List tabs, a tabChangeListener, up0.a stickerCallback) throws Resources.NotFoundException {
        Object next;
        kotlin.jvm.internal.o.g(tabs, "tabs");
        kotlin.jvm.internal.o.g(tabChangeListener, "tabChangeListener");
        kotlin.jvm.internal.o.g(stickerCallback, "stickerCallback");
        this.C = tabChangeListener;
        this.F = stickerCallback;
        ArrayList arrayList = this.D;
        arrayList.clear();
        arrayList.addAll(tabs);
        getViewPager().setAdapter(new tp0.a(tabs));
        getTabLayout().setViewPager(getViewPager());
        getTabLayout().setOnTabSelectListener(this.E);
        vp0.c cVar = vp0.c.f385292d;
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((vp0.d) next).f385296b == cVar) {
                    break;
                }
            }
        }
        vp0.d dVar = (vp0.d) next;
        View view = dVar != null ? dVar.f385297c : null;
        EmotionView emotionView = (EmotionView) (view instanceof EmotionView ? view : null);
        if (emotionView != null) {
            emotionView.setEmotionTabData(this.G);
        }
    }

    public final void D(vp0.c initPage, boolean z16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(initPage, "initPage");
        Iterator it = this.D.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            } else {
                if (((vp0.d) it.next()).f385296b == initPage) {
                    break;
                } else {
                    i16++;
                }
            }
        }
        getTabLayout().e(i16, z16);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel, com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q
    public g0 b() {
        return new ao0.c0(false, 1, null);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q
    public void c(Context context, FrameLayout bodyContainerLayout) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(bodyContainerLayout, "bodyContainerLayout");
        ad.b(context).inflate(R.layout.f45298dg4, bodyContainerLayout);
    }

    public final vp0.c getCurrentPage$plugin_mj_template_release() {
        vp0.c cVar;
        vp0.d dVar = (vp0.d) n0.Y(this.D, getTabLayout().getCurrentTab());
        return (dVar == null || (cVar = dVar.f385296b) == null) ? vp0.c.f385293e : cVar;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public boolean n(MotionEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        return true;
    }

    public final void setWhenWhereUiState(vp0.e state) {
        Object next;
        kotlin.jvm.internal.o.g(state, "state");
        List list = state.f385298a;
        if (list.isEmpty()) {
            return;
        }
        vp0.c cVar = vp0.c.f385293e;
        Iterator it = this.D.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((vp0.d) next).f385296b == cVar) {
                    break;
                }
            }
        }
        vp0.d dVar = (vp0.d) next;
        View view = dVar != null ? dVar.f385297c : null;
        WhenWhereView whenWhereView = (WhenWhereView) (view instanceof WhenWhereView ? view : null);
        if (whenWhereView == null) {
            return;
        }
        vp0.k kVar = state.f385300c;
        if (kVar instanceof vp0.i) {
            whenWhereView.a(list, this.H);
            return;
        }
        if (kVar instanceof vp0.g) {
            vp0.g gVar = (vp0.g) kVar;
            vp0.a aVar = (vp0.a) n0.Y(list, gVar.f385302a);
            if (aVar != null) {
                whenWhereView.b(gVar.f385302a, aVar);
            }
        }
    }
}
