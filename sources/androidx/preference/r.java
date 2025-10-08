package androidx.preference;

import android.os.Handler;
import android.os.Message;

/* loaded from: classes12.dex */
public class r extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PreferenceFragmentCompat f7512a;

    public r(PreferenceFragmentCompat preferenceFragmentCompat) {
        this.f7512a = preferenceFragmentCompat;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message.what != 1) {
            return;
        }
        PreferenceFragmentCompat preferenceFragmentCompat = this.f7512a;
        PreferenceScreen preferenceScreen = preferenceFragmentCompat.f7451d.f7476g;
        if (preferenceScreen != null) {
            preferenceFragmentCompat.f7452e.setAdapter(new x(preferenceScreen));
            preferenceScreen.p();
        }
    }
}
