package no4;

import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import ql3.f;

/* loaded from: classes.dex */
public final class a extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public static final a f313039d = new a();

    public a() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        long[] it = (long[]) obj;
        o.g(it, "it");
        f.INSTANCE.t(it[0], it[1], it[2]);
        return Boolean.TRUE;
    }
}
