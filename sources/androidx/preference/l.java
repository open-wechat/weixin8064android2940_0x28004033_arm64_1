package androidx.preference;

import android.view.View;

/* loaded from: classes12.dex */
public class l implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Preference f7510d;

    public l(Preference preference) {
        this.f7510d = preference;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f7510d.B(view);
    }
}
