package cw2;

import android.widget.CompoundButton;

/* loaded from: classes6.dex */
public final class d0 implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zc1.e0 f206484a;

    public d0(zc1.e0 e0Var) {
        this.f206484a = e0Var;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton buttonView, boolean z16) {
        kotlin.jvm.internal.o.g(buttonView, "buttonView");
        this.f206484a.f443487a = Boolean.valueOf(z16);
    }
}
