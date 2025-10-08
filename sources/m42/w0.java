package m42;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import nt0.kc;

/* loaded from: classes9.dex */
public final class w0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1 f302415d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f302416e;

    public w0(g1 g1Var, int i16) {
        this.f302415d = g1Var;
        this.f302416e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16;
        Object next;
        int iE = kc.e();
        c cVarD = this.f302415d.d();
        k.f302330e.getClass();
        Iterator it = ((ph5.h) k.f302347y).iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            i16 = this.f302416e;
            if (!zHasNext) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((k) next).f302348d == i16 + 1) {
                    break;
                }
            }
        }
        k kVar = (k) next;
        if (kVar == null) {
            kVar = k.f302331f;
        }
        cVarD.a(new a(kVar, iE));
        m2.j("FinderKaraInfoManager", "onPageSelected(" + Thread.currentThread().getName() + ") selectTime=" + iE + " position=" + i16, null);
    }
}
