package ml2;

import ac5.m;
import ac5.p;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.sync.l;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

/* loaded from: classes11.dex */
public final class d implements ll2.e {

    /* renamed from: d */
    public static final a f305786d = new a(null);

    /* renamed from: a */
    public final e f305787a = new e();

    /* renamed from: b */
    public final x0 f305788b = y0.a(p1.f293214a.plus(r3.a(null, 1, null)));

    /* renamed from: c */
    public final kotlinx.coroutines.sync.d f305789c = l.a(false, 1, null);

    public void b(m calculator, p uniqueTag, boolean z16) {
        o.g(calculator, "calculator");
        o.g(uniqueTag, "uniqueTag");
        if (uniqueTag.f2450a.f2440d || a.a(f305786d)) {
            kotlinx.coroutines.l.d(this.f305788b, null, null, new b(this, calculator, uniqueTag, z16, null), 3, null);
        }
    }
}
