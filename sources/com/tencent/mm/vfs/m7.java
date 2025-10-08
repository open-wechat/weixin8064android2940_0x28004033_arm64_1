package com.tencent.mm.vfs;

import android.os.CancellationSignal;
import android.util.Pair;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public final class m7 implements x2 {

    /* renamed from: a, reason: collision with root package name */
    public static final m7 f199763a = new m7();

    /* renamed from: b, reason: collision with root package name */
    public static r f199764b;

    @Override // com.tencent.mm.vfs.x2
    public void a(CancellationSignal cancellationSignal) throws IOException {
        List<Pair> listA = q7.a(false);
        ArrayList arrayList = new ArrayList(ph5.d0.q(listA, 10));
        for (Pair pair : listA) {
            arrayList.add(new oh5.l(pair.first, pair.second));
        }
        b3 b3Var = a3.f199467a;
        Map mapC = b3Var.c();
        qh5.m mVar = new qh5.m();
        for (String str : b3Var.e().keySet()) {
            e7 e7Var = e7.f199597a;
            kotlin.jvm.internal.o.d(str);
            String strC = e7Var.c(str);
            if (strC != null) {
                mVar.put(str, strC);
            }
        }
        Map mapB = ph5.b1.b(mVar);
        String strD = e8.d(mapC, "account");
        if (strD == null) {
            strD = "";
        }
        String strD2 = e8.d(mapC, "accountSalt");
        f199764b = new r(arrayList, mapB, strD, strD2 != null ? strD2 : "");
    }

    @Override // com.tencent.mm.vfs.x2
    public boolean b(String name, q2 fs5, CancellationSignal cancellationSignal) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(fs5, "fs");
        r rVar = f199764b;
        kotlin.jvm.internal.o.d(rVar);
        boolean zBooleanValue = true;
        vk5.l lVarB = ph5.z.B(new q2[]{fs5});
        p2 p2Var = fs5 instanceof p2 ? (p2) fs5 : null;
        List listA = p2Var != null ? p2Var.A() : null;
        if (listA == null) {
            listA = ph5.p0.f327427d;
        }
        vk5.h hVar = new vk5.h((vk5.i) vk5.d0.r(lVarB, listA));
        while (hVar.hasNext()) {
            q2 q2Var = (q2) hVar.next();
            for (oh5.l lVar : p7.f199814b) {
                if (((Class) lVar.f319907d).isInstance(q2Var)) {
                    di5.p pVar = (di5.p) lVar.f319908e;
                    kotlin.jvm.internal.o.d(q2Var);
                    zBooleanValue &= ((Boolean) pVar.invoke(rVar, q2Var)).booleanValue();
                }
            }
        }
        if (cancellationSignal != null) {
            cancellationSignal.throwIfCanceled();
        }
        return zBooleanValue;
    }

    @Override // com.tencent.mm.vfs.x2
    public void c(boolean z16, boolean z17, CancellationSignal cancellationSignal) {
    }
}
