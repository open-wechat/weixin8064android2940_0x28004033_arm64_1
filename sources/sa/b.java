package sa;

import android.os.Bundle;

/* loaded from: classes11.dex */
public final class b extends c {
    public b(int i16, int i17, Bundle bundle) {
        super(i16, 2, bundle);
    }

    @Override // sa.c
    public final void c(Bundle bundle) {
        if (bundle.getBoolean("ack", false)) {
            a(null);
        } else {
            b(new d(4, "Invalid response to one way request"));
        }
    }

    @Override // sa.c
    public final boolean d() {
        return true;
    }
}
