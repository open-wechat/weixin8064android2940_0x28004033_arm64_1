package y60;

import android.content.Context;
import com.tencent.mm.pluginsdk.model.u3;
import com.tencent.mm.sdk.platformtools.a3;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes6.dex */
public final class e extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final e f430148d = new e();

    public e() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        u3 u3Var = u3.f179165a;
        Context context = a3.f181960a;
        o.f(context, "getContext(...)");
        return Integer.valueOf(u3Var.a(context) ? 1 : 0);
    }
}
