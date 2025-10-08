package ko0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlinx.coroutines.b0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

/* loaded from: classes12.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final f f291786a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicInteger f291787b;

    /* renamed from: c, reason: collision with root package name */
    public final kotlinx.coroutines.sync.d f291788c;

    /* renamed from: d, reason: collision with root package name */
    public final ConcurrentHashMap f291789d;

    /* renamed from: e, reason: collision with root package name */
    public final ConcurrentHashMap f291790e;

    /* renamed from: f, reason: collision with root package name */
    public final ConcurrentHashMap f291791f;

    /* renamed from: g, reason: collision with root package name */
    public final q0 f291792g;

    /* renamed from: h, reason: collision with root package name */
    public final b0 f291793h;

    /* renamed from: i, reason: collision with root package name */
    public final x0 f291794i;

    public m(f executor) {
        kotlin.jvm.internal.o.g(executor, "executor");
        this.f291786a = executor;
        this.f291787b = new AtomicInteger(0);
        this.f291788c = kotlinx.coroutines.sync.l.a(false, 1, null);
        this.f291789d = new ConcurrentHashMap();
        this.f291790e = new ConcurrentHashMap();
        this.f291791f = new ConcurrentHashMap();
        int i16 = q0.J0;
        this.f291792g = new j(p0.f293213d, this);
        b0 b0VarA = r3.a(null, 1, null);
        this.f291793h = b0VarA;
        this.f291794i = y0.a(p1.f293214a.plus(b0VarA));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Type inference failed for: r11v5, types: [kotlinx.coroutines.sync.d] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(ko0.m r11, java.lang.String r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ko0.m.a(ko0.m, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static void c(m mVar, String str, boolean z16, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            z16 = true;
        }
        mVar.getClass();
        if (z16) {
            m2.j("MJAudioTaskManager", str, null);
        }
    }

    public final void b() {
        this.f291786a.cancel();
        kotlinx.coroutines.l.d(this.f291794i, null, null, new i(this, null), 3, null);
    }
}
