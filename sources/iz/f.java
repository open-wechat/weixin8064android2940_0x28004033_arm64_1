package iz;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import bv4.w;
import d05.z;
import java.util.Set;
import jz.n;
import kotlin.jvm.internal.o;
import pz4.r0;

@cv4.b
/* loaded from: classes6.dex */
public final class f extends w implements n {
    public Set aa(Context context) {
        o.g(context, "context");
        z zVar = z.f207384a;
        if (context instanceof AppCompatActivity) {
            return ((r0) zVar.a((AppCompatActivity) context).a(r0.class)).C3();
        }
        throw new IllegalStateException("Check failed.".toString());
    }
}
