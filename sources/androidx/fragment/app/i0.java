package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcelable;

/* loaded from: classes12.dex */
public class i0 implements h5.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f7018a;

    public i0(FragmentActivity fragmentActivity) {
        this.f7018a = fragmentActivity;
    }

    @Override // h5.d
    public Bundle a() {
        Bundle bundle = new Bundle();
        FragmentActivity fragmentActivity = this.f7018a;
        fragmentActivity.markFragmentsCreated();
        fragmentActivity.mFragmentLifecycleRegistry.f(androidx.lifecycle.m.ON_STOP);
        Parcelable parcelableSaveAllState = fragmentActivity.mFragments.f7151a.f7171g.saveAllState();
        if (parcelableSaveAllState != null) {
            bundle.putParcelable("android:support:fragments", parcelableSaveAllState);
        }
        return bundle;
    }
}
