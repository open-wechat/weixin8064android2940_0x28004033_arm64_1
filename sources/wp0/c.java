package wp0;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.viewpager.widget.ViewPager;
import ao0.c0;
import ao0.g0;
import com.tencent.maas.moviecomposing.segments.Segment;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.sticker.subviews.ReplaceStyleView;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.sticker.subviews.WhenPickerView;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ph5.n0;

/* loaded from: classes6.dex */
public final class c extends bp0.f {
    public ViewPager I;

    /* renamed from: J, reason: collision with root package name */
    public final ArrayList f394126J;
    public final b K;
    public a L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f394126J = new ArrayList();
        this.K = new b(this);
    }

    private final void setStyleDataList(List<vp0.a> list) {
        ReplaceStyleView replaceStyleViewL = L();
        if (replaceStyleViewL != null) {
            replaceStyleViewL.setStyleDataList(list);
        }
    }

    public final WhenPickerView K() {
        Object next;
        xo0.d dVar = xo0.d.f425696d;
        Iterator it = this.f394126J.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((xo0.e) next).f425700b == dVar) {
                break;
            }
        }
        xo0.e eVar = (xo0.e) next;
        View view = eVar != null ? eVar.f425701c : null;
        return (WhenPickerView) (view instanceof WhenPickerView ? view : null);
    }

    public final ReplaceStyleView L() {
        Object next;
        xo0.d dVar = xo0.d.f425697e;
        Iterator it = this.f394126J.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((xo0.e) next).f425700b == dVar) {
                break;
            }
        }
        xo0.e eVar = (xo0.e) next;
        View view = eVar != null ? eVar.f425701c : null;
        return (ReplaceStyleView) (view instanceof ReplaceStyleView ? view : null);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel, com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q
    public g0 b() {
        return new c0(false, 1, null);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q
    public void c(Context context, FrameLayout bodyContainerLayout) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(bodyContainerLayout, "bodyContainerLayout");
        ad.b(context).inflate(R.layout.dfy, bodyContainerLayout);
        View viewFindViewById = findViewById(R.id.q9c);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.I = (ViewPager) viewFindViewById;
    }

    public final Segment getDestSegment$plugin_mj_template_release() {
        return (Segment) BaseComposingPanel.k(this, "ket_dest_segment", null, 2, null);
    }

    public final xo0.c getEditPurpose$plugin_mj_template_release() {
        xo0.c cVar = (xo0.c) BaseComposingPanel.k(this, "ket_edit_purpose", null, 2, null);
        return cVar == null ? xo0.c.f425694e : cVar;
    }

    @Override // bp0.f
    public String getToolbarTitle() {
        String strB = js4.m.b(getContext(), R.string.lmm);
        kotlin.jvm.internal.o.f(strB, "safeGetString(...)");
        return strB;
    }

    public final void setSelectedCallback(xp0.h callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        ReplaceStyleView replaceStyleViewL = L();
        if (replaceStyleViewL == null) {
            return;
        }
        replaceStyleViewL.setSelectedStickerStyleCallback(callback);
    }

    public final void setWhenPickerView(View pickerView) {
        kotlin.jvm.internal.o.g(pickerView, "pickerView");
        WhenPickerView whenPickerViewK = K();
        if (whenPickerViewK != null) {
            whenPickerViewK.setPickerView(pickerView);
        }
    }

    public final void setWhenWhereUiState(vp0.e state) {
        ReplaceStyleView replaceStyleViewL;
        ReplaceStyleView replaceStyleViewL2;
        ReplaceStyleView replaceStyleViewL3;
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
        if (z16) {
            vp0.g gVar = (vp0.g) kVar;
            vp0.a aVar = (vp0.a) n0.Y(list, gVar.f385302a);
            if (aVar != null && (replaceStyleViewL3 = L()) != null) {
                tp0.c cVar = replaceStyleViewL3.f65232e;
                cVar.getClass();
                cVar.v(gVar.f385302a, aVar);
            }
            if (!(kVar instanceof vp0.h) || (replaceStyleViewL2 = L()) == null) {
                return;
            }
            replaceStyleViewL2.a(i16);
            return;
        }
        if (!(kVar instanceof vp0.i)) {
            if (!(kVar instanceof vp0.j) || (replaceStyleViewL = L()) == null) {
                return;
            }
            replaceStyleViewL.a(i16);
            return;
        }
        setStyleDataList(list);
        ReplaceStyleView replaceStyleViewL4 = L();
        if (replaceStyleViewL4 != null) {
            replaceStyleViewL4.a(i16);
        }
    }

    public final void setWhereText(String str) {
        WhenPickerView whenPickerViewK = K();
        if (whenPickerViewK != null) {
            whenPickerViewK.setWhereText(str);
        }
    }
}
