package androidx.fragment.app;

import android.view.View;

/* loaded from: classes12.dex */
public class y extends s0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Fragment f7188d;

    public y(Fragment fragment) {
        this.f7188d = fragment;
    }

    @Override // androidx.fragment.app.s0
    public View b(int i16) {
        Fragment fragment = this.f7188d;
        View view = fragment.mView;
        if (view != null) {
            return view.findViewById(i16);
        }
        throw new IllegalStateException("Fragment " + fragment + " does not have a view");
    }

    @Override // androidx.fragment.app.s0
    public boolean c() {
        return this.f7188d.mView != null;
    }
}
