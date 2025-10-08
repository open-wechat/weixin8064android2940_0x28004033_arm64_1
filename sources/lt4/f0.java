package lt4;

import android.database.Cursor;

/* loaded from: classes.dex */
public final class f0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Cursor f300481d;

    public f0(Cursor cursor) {
        this.f300481d = cursor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Cursor cursor = this.f300481d;
        if (((ht4.h0) cursor).a() || cursor.isClosed()) {
            return;
        }
        ((ht4.h0) cursor).cancel();
    }
}
