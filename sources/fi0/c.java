package fi0;

import android.content.Intent;
import zp2.v0;

/* loaded from: classes3.dex */
public final class c {
    public c(kotlin.jvm.internal.i iVar) {
    }

    public final void a(Intent intent, Class cls, int i16) {
        kotlin.jvm.internal.o.g(intent, "intent");
        v0 v0Var = v0.f446720a;
        intent.putExtra("NOTICE_LAUNCH_KEY", kotlin.jvm.internal.o.b(cls, (Class) ((oh5.n) v0.f446725f).getValue()) ? 2 : kotlin.jvm.internal.o.b(cls, (Class) ((oh5.n) v0.f446724e).getValue()) ? 1 : 0);
        intent.putExtra("START_SERVICE_FROM_KEY", i16);
    }
}
