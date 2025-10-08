package androidx.appcompat.widget;

import android.view.View;

/* loaded from: classes12.dex */
public class m0 extends f1 {

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ r0 f5505p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ AppCompatSpinner f5506q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(AppCompatSpinner appCompatSpinner, View view, r0 r0Var) {
        super(view);
        this.f5506q = appCompatSpinner;
        this.f5505p = r0Var;
    }

    @Override // androidx.appcompat.widget.f1
    public l0.k0 b() {
        return this.f5505p;
    }

    @Override // androidx.appcompat.widget.f1
    public boolean c() {
        AppCompatSpinner appCompatSpinner = this.f5506q;
        if (appCompatSpinner.f5237i.isShowing()) {
            return true;
        }
        appCompatSpinner.f5237i.show();
        return true;
    }
}
