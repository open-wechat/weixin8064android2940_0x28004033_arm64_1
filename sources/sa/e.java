package sa;

import android.os.Bundle;

/* loaded from: classes11.dex */
public final class e extends c {
    public e(int i16, int i17, Bundle bundle) {
        super(i16, 1, bundle);
    }

    @Override // sa.c
    public final void c(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("data");
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        a(bundle2);
    }

    @Override // sa.c
    public final boolean d() {
        return false;
    }
}
