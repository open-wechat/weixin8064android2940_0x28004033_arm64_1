package v4;

import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import androidx.media.MediaBrowserServiceCompat;
import java.util.HashMap;

/* loaded from: classes11.dex */
public class n implements IBinder.DeathRecipient {

    /* renamed from: d */
    public final String f378168d;

    /* renamed from: e */
    public final int f378169e;

    /* renamed from: f */
    public final int f378170f;

    /* renamed from: g */
    public final l0 f378171g;

    /* renamed from: h */
    public final HashMap f378172h = new HashMap();

    /* renamed from: i */
    public l f378173i;

    /* renamed from: m */
    public final /* synthetic */ MediaBrowserServiceCompat f378174m;

    public n(MediaBrowserServiceCompat mediaBrowserServiceCompat, String str, int i16, int i17, Bundle bundle, l0 l0Var) {
        this.f378174m = mediaBrowserServiceCompat;
        this.f378168d = str;
        this.f378169e = i16;
        this.f378170f = i17;
        if (str == null) {
            throw new NullPointerException("package shouldn't be null");
        }
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("packageName should be nonempty");
        }
        if (Build.VERSION.SDK_INT >= 28) {
            new q0(str, i16, i17);
        }
        this.f378171g = l0Var;
    }

    @Override // android.os.IBinder.DeathRecipient
    public void binderDied() {
        this.f378174m.f7381h.post(new m(this));
    }
}
