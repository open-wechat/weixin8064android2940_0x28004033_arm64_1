package ea;

import android.database.DataSetObserver;
import com.google.android.material.tabs.TabLayout;

/* loaded from: classes12.dex */
public class e extends DataSetObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TabLayout f219918a;

    public e(TabLayout tabLayout) {
        this.f219918a = tabLayout;
    }

    @Override // android.database.DataSetObserver
    public void onChanged() {
        this.f219918a.m();
    }

    @Override // android.database.DataSetObserver
    public void onInvalidated() {
        this.f219918a.m();
    }
}
