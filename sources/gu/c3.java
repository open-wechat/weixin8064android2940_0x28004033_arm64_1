package gu;

import android.database.Cursor;
import com.tencent.pigeon.brand_service.BrandServiceAccountInfo;
import com.tencent.pigeon.brand_service.BrandServiceContactInfo;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import kotlin.Result;

/* loaded from: classes7.dex */
public final class c3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ long f255888d;

    /* renamed from: e */
    public final /* synthetic */ di5.l f255889e;

    public c3(long j16, di5.l lVar) {
        this.f255888d = j16;
        this.f255889e = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        ArrayList arrayList = new ArrayList();
        Cursor cursorS = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().s(1, null, "service_officialaccounts", (int) this.f255888d);
        com.tencent.mm.storage.o3 o3VarFa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa();
        p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
        try {
            if (cursorS.moveToFirst()) {
                do {
                    com.tencent.mm.storage.p3 p3Var = new com.tencent.mm.storage.p3();
                    p3Var.convertFrom(cursorS);
                    com.tencent.mm.storage.d3 d3VarN = o3VarFa.n(p3Var.l1(), true);
                    String strL1 = p3Var.l1();
                    String strL12 = p3Var.l1();
                    boolean zE4 = com.tencent.mm.storage.d3.E4(p3Var.l1());
                    ((o53.a) u0Var).getClass();
                    arrayList.add(new BrandServiceAccountInfo(new BrandServiceContactInfo(strL1, nt0.x1.b(d3VarN, strL12, zE4), Boolean.valueOf(d3VarN != null && d3VarN.u2()), Boolean.valueOf(s53.a.b(p3Var, 4, 0L) != 0)), Boolean.valueOf(p3Var.g1() > 0), Long.valueOf(p3Var.F0())));
                } while (cursorS.moveToNext());
            }
            ai5.b.a(cursorS, null);
            this.f255889e.invoke(Result.m310boximpl(Result.m311constructorimpl(arrayList)));
        } finally {
        }
    }
}
