package ox0;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes4.dex */
public final class q1 {

    /* renamed from: a */
    public static final q1 f322949a = new q1();

    public final void a(Context context, String kfUsername, boolean z16, di5.l successCallback) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(kfUsername, "kfUsername");
        kotlin.jvm.internal.o.g(successCallback, "successCallback");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(mb3.b.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        mb3.b bVar = (mb3.b) c1VarA;
        us4.i.d(bVar.B3(), null, new p1(bVar, kfUsername, z16, successCallback, null), 1, null);
    }
}
