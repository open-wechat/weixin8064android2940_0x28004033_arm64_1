package ok5;

import di5.l;
import kk5.c3;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import ti5.d2;
import ti5.e2;
import ti5.j;

/* loaded from: classes11.dex */
public final class a extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public static final a f320359d = new a();

    public a() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        c3 it = (c3) obj;
        o.g(it, "it");
        j jVarI = it.w0().i();
        return Boolean.valueOf(jVarI != null && (jVarI instanceof e2) && (((e2) jVarI).e() instanceof d2));
    }
}
