package xf2;

import di5.l;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes6.dex */
public final class a extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public static final a f422987d = new a();

    public a() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        ec5.c cVar = ec5.c.f220473a;
        if (iIntValue == 0) {
            ec5.c.g(cVar, ec5.b.f220468d, true, true, false, 8, null);
        } else if (iIntValue == 1) {
            ec5.c.g(cVar, ec5.b.f220468d, true, false, false, 8, null);
        } else if (iIntValue == 2) {
            ec5.c.g(cVar, ec5.b.f220468d, false, false, false, 8, null);
        } else if (iIntValue == 3) {
            ec5.c.g(cVar, ec5.b.f220468d, false, true, false, 8, null);
        } else if (iIntValue == 4) {
            cVar.f(ec5.b.f220468d, true, false, true);
        } else if (iIntValue == 5) {
            cVar.f(ec5.b.f220468d, true, true, true);
        }
        return f0.f319900a;
    }
}
