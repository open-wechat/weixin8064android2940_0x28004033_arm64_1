package fk;

import android.os.Looper;

/* loaded from: classes8.dex */
public class h extends t3 {
    @Override // fk.t3, fk.a
    public r d() {
        Looper.prepare();
        return new z(Looper.myLooper());
    }
}
