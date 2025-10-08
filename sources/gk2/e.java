package gk2;

import android.app.Application;
import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

/* loaded from: classes9.dex */
public final class e {

    /* renamed from: f, reason: collision with root package name */
    public static final e f247895f;

    /* renamed from: a, reason: collision with root package name */
    public final x0 f247896a;

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f247897b;

    /* renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f247898c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f247899d;

    /* renamed from: e, reason: collision with root package name */
    public int f247900e;

    static {
        e eVar = c.f247891a;
        f247895f = c.f247891a;
    }

    public e(i iVar) {
        Object objA = r3.a(null, 1, null);
        o0 o0Var = p1.f293214a;
        this.f247896a = y0.a(((b3) objA).plus(b0.f293133a));
        this.f247897b = new ConcurrentHashMap();
        this.f247898c = new ConcurrentHashMap();
        this.f247899d = new HashMap();
        Context applicationContext = a3.f181960a.getApplicationContext();
        o.e(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new b(this));
    }
}
