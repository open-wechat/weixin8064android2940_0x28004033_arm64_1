package mp0;

import android.content.Context;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import gq0.d0;
import gq0.i0;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class a extends bp0.f {
    public final i0 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context) {
        super(context);
        o.g(context, "context");
        this.I = new i0(context);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q
    public void c(Context context, FrameLayout bodyContainerLayout) {
        o.g(context, "context");
        o.g(bodyContainerLayout, "bodyContainerLayout");
        bodyContainerLayout.addView(this.I, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // bp0.f
    public String getToolbarTitle() {
        String strB = js4.m.b(getContext(), R.string.lmm);
        o.f(strB, "safeGetString(...)");
        return strB;
    }

    public final void setColorDataList(dq0.e textMaterialUiState) {
        o.g(textMaterialUiState, "textMaterialUiState");
        this.I.setColorStyleState$plugin_mj_template_release(textMaterialUiState);
    }

    public final void setFontDataList(dq0.e textMaterialUiState) {
        o.g(textMaterialUiState, "textMaterialUiState");
        this.I.setFontStyleState(textMaterialUiState);
    }

    public final void setSelectedCallback(d0 textStyleCallback) {
        o.g(textStyleCallback, "textStyleCallback");
        this.I.setSelectedTextStyleCallback(textStyleCallback);
    }

    public final void setTextStyleState(dq0.e textStyleUiState) {
        o.g(textStyleUiState, "textStyleUiState");
        this.I.setTextStyleState(textStyleUiState);
    }
}
