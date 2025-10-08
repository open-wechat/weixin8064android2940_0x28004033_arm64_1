package te2;

import android.widget.CompoundButton;

/* loaded from: classes6.dex */
public final class f1 implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o2 f363927a;

    public f1(o2 o2Var) {
        this.f363927a = o2Var;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton buttonView, boolean z16) {
        kotlin.jvm.internal.o.g(buttonView, "buttonView");
        o2 o2Var = this.f363927a;
        f fVar = o2Var.f363997f;
        o2Var.q(fVar != null ? ((x0) fVar).e() : false, 2);
    }
}
