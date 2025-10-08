package androidx.work;

import android.content.Context;
import java.util.Collections;
import java.util.List;
import k5.b;
import t5.a0;
import t5.c;
import t5.d;
import u5.w;

/* loaded from: classes11.dex */
public final class WorkManagerInitializer implements b {

    /* renamed from: a, reason: collision with root package name */
    public static final String f8145a = a0.e("WrkMgrInitializer");

    @Override // k5.b
    public Object c0(Context context) {
        a0.c().a(f8145a, "Initializing WorkManager with default configuration.", new Throwable[0]);
        w.d(context, new d(new c()));
        return w.c(context);
    }

    @Override // k5.b
    public List dependencies() {
        return Collections.emptyList();
    }
}
