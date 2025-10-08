package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;

/* loaded from: classes12.dex */
public class j0 implements d0.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f7040a;

    public j0(FragmentActivity fragmentActivity) {
        this.f7040a = fragmentActivity;
    }

    @Override // d0.b
    public void a(Context context) {
        FragmentActivity fragmentActivity = this.f7040a;
        v0 v0Var = fragmentActivity.mFragments.f7151a;
        v0Var.f7171g.attachController(v0Var, v0Var, null);
        Bundle bundleA = fragmentActivity.getSavedStateRegistry().a("android:support:fragments");
        if (bundleA != null) {
            Parcelable parcelable = bundleA.getParcelable("android:support:fragments");
            v0 v0Var2 = fragmentActivity.mFragments.f7151a;
            if (!(v0Var2 instanceof androidx.lifecycle.m1)) {
                throw new IllegalStateException("Your FragmentHostCallback must implement ViewModelStoreOwner to call restoreSaveState(). Call restoreAllState()  if you're still using retainNestedNonConfig().");
            }
            v0Var2.f7171g.restoreSaveState(parcelable);
        }
    }
}
