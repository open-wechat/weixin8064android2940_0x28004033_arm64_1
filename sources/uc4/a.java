package uc4;

import android.view.View;
import com.tencent.mm.plugin.vlog.ui.widget.PagInputView;

/* loaded from: classes4.dex */
public final class a implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PagInputView f372118d;

    public a(PagInputView pagInputView) {
        this.f372118d = pagInputView;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z16) {
        this.f372118d.setImeVisibility(z16);
    }
}
