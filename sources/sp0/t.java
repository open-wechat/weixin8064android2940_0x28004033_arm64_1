package sp0;

import android.content.Context;
import android.view.View;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.sticker.subviews.ReplaceStyleView;
import java.util.List;
import java.util.Objects;
import ph5.n0;

/* loaded from: classes6.dex */
public final class t extends zo0.t {

    /* renamed from: r1, reason: collision with root package name */
    public boolean f357858r1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
    }

    private final void setStyleDataList(List<vp0.a> list) {
        View stylePageView = getStylePageView();
        ReplaceStyleView replaceStyleView = stylePageView instanceof ReplaceStyleView ? (ReplaceStyleView) stylePageView : null;
        if (replaceStyleView != null) {
            replaceStyleView.setStyleDataList(list);
        }
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.y
    public void E() {
        super.E();
        if (getEditPurpose$plugin_mj_template_release() != xo0.c.f425693d || this.f357858r1) {
            return;
        }
        Objects.toString(getEditText().getText());
        this.f357858r1 = true;
        getEditText().selectAll();
    }

    @Override // zo0.t
    public void L() {
        getNextBtn().setVisibility(8);
    }

    public final void S(int i16) {
        View stylePageView = getStylePageView();
        ReplaceStyleView replaceStyleView = stylePageView instanceof ReplaceStyleView ? (ReplaceStyleView) stylePageView : null;
        if (replaceStyleView != null) {
            replaceStyleView.a(i16);
        }
    }

    public final xo0.c getEditPurpose$plugin_mj_template_release() {
        xo0.c cVar = (xo0.c) BaseComposingPanel.k(this, "key_edit_purpose", null, 2, null);
        return cVar == null ? xo0.c.f425694e : cVar;
    }

    public final void setFancyTextUiState(vp0.e state) {
        kotlin.jvm.internal.o.g(state, "state");
        List<vp0.a> list = state.f385298a;
        if (list.isEmpty()) {
            return;
        }
        vp0.k kVar = state.f385300c;
        if (kVar instanceof vp0.f) {
            return;
        }
        boolean z16 = kVar instanceof vp0.g;
        int i16 = state.f385299b;
        if (!z16) {
            if (kVar instanceof vp0.i) {
                setStyleDataList(list);
                S(i16);
                return;
            } else {
                if (kVar instanceof vp0.j) {
                    S(i16);
                    return;
                }
                return;
            }
        }
        vp0.g gVar = (vp0.g) kVar;
        vp0.a aVar = (vp0.a) n0.Y(list, gVar.f385302a);
        if (aVar != null) {
            View stylePageView = getStylePageView();
            ReplaceStyleView replaceStyleView = stylePageView instanceof ReplaceStyleView ? (ReplaceStyleView) stylePageView : null;
            if (replaceStyleView != null) {
                tp0.c cVar = replaceStyleView.f65232e;
                cVar.getClass();
                cVar.v(gVar.f385302a, aVar);
            }
        }
        if (kVar instanceof vp0.h) {
            S(i16);
        }
    }

    public final void setSelectedCallback(xp0.h stickerStyleCallback) {
        kotlin.jvm.internal.o.g(stickerStyleCallback, "stickerStyleCallback");
        View stylePageView = getStylePageView();
        ReplaceStyleView replaceStyleView = stylePageView instanceof ReplaceStyleView ? (ReplaceStyleView) stylePageView : null;
        if (replaceStyleView == null) {
            return;
        }
        replaceStyleView.setSelectedStickerStyleCallback(stickerStyleCallback);
    }
}
