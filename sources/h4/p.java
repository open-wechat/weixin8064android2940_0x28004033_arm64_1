package h4;

import android.os.Build;
import android.os.Bundle;

/* loaded from: classes12.dex */
public class p {

    /* renamed from: a */
    public final Object f258883a;

    public p() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f258883a = new o(this);
        } else {
            this.f258883a = new n(this);
        }
    }

    public l a(int i16) {
        return null;
    }

    public l b(int i16) {
        return null;
    }

    public boolean c(int i16, int i17, Bundle bundle) {
        return false;
    }

    public p(Object obj) {
        this.f258883a = obj;
    }
}
