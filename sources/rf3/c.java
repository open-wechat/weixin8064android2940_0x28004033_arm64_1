package rf3;

import android.content.Intent;
import d05.j0;
import java.util.function.Consumer;

/* loaded from: classes.dex */
public final class c implements Consumer {

    /* renamed from: a, reason: collision with root package name */
    public static final c f344933a = new c();

    @Override // java.util.function.Consumer
    public void accept(Object obj) {
        Intent intent = (Intent) obj;
        kotlin.jvm.internal.o.d(intent);
        j0.a(intent, p.class);
    }
}
