package androidx.preference;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes12.dex */
public class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PreferenceFragmentCompat f7513d;

    public s(PreferenceFragmentCompat preferenceFragmentCompat) {
        this.f7513d = preferenceFragmentCompat;
    }

    @Override // java.lang.Runnable
    public void run() {
        RecyclerView recyclerView = this.f7513d.f7452e;
        recyclerView.focusableViewAvailable(recyclerView);
    }
}
