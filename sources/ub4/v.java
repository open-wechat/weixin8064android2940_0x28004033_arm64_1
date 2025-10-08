package ub4;

import android.view.View;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes7.dex */
public final class v implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f371985d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f371986e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MMEditText f371987f;

    public v(x xVar, int i16, MMEditText mMEditText) {
        this.f371985d = xVar;
        this.f371986e = i16;
        this.f371987f = mMEditText;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z16) {
        x xVar = this.f371985d;
        MMEditText mMEditText = this.f371987f;
        if (!z16) {
            mMEditText.removeTextChangedListener(xVar.f371992f);
            return;
        }
        u uVar = xVar.f371992f;
        uVar.f371982d = this.f371986e;
        mMEditText.addTextChangedListener(uVar);
    }
}
