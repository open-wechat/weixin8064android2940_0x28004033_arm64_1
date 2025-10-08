package vi2;

import android.view.View;
import android.widget.CompoundButton;

/* loaded from: classes3.dex */
public final class k implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a */
    public final /* synthetic */ o f382289a;

    /* renamed from: b */
    public final /* synthetic */ View f382290b;

    public k(o oVar, View view) {
        this.f382289a = oVar;
        this.f382290b = view;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton buttonView, boolean z16) {
        kotlin.jvm.internal.o.g(buttonView, "buttonView");
        this.f382289a.getClass();
        this.f382290b.setEnabled(z16);
    }
}
