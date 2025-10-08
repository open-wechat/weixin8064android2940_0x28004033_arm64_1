package y44;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import d05.z;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class f {
    public f(kotlin.jvm.internal.i iVar) {
    }

    public final int a(Context context) {
        o.g(context, "context");
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        c1 c1VarA = zVar.a((AppCompatActivity) context).a(j.class);
        o.f(c1VarA, "get(...)");
        return ((Number) ((oh5.n) ((j) c1VarA).f429758e).getValue()).intValue();
    }
}
