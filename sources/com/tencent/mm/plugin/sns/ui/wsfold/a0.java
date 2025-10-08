package com.tencent.mm.plugin.sns.ui.wsfold;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
import rg0.j1;
import tw4.g4;
import tw4.o4;
import wq4.ty5;
import wq4.uy5;

/* loaded from: classes4.dex */
public final class a0 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsWsFoldDetailUIV3 f161481d;

    public a0(SnsWsFoldDetailUIV3 snsWsFoldDetailUIV3) {
        this.f161481d = snsWsFoldDetailUIV3;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) throws NoSuchAlgorithmException {
        Object next;
        SnsMethodCalculate.markStartTimeMs("onCreateMMMenu", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3$setupBottomSheet$1");
        g4Var.clear();
        String stringExtra = this.f161481d.getIntent().getStringExtra("key_ws_detail_username");
        if (!x8.K0(stringExtra)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            fz3.d dVar = fz3.d.f234378a;
            kotlin.jvm.internal.o.d(stringExtra);
            SnsMethodCalculate.markStartTimeMs("getUserExpireTime", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
            byte[] bArrJ = r4.E("sns_config", j1.b().h(), 1).j("KVWsUserTimeKey");
            ty5 ty5Var = new ty5();
            if (!x8.M0(bArrJ)) {
                ty5Var.parseFrom(bArrJ);
            }
            LinkedList entries = ty5Var.f411156d;
            kotlin.jvm.internal.o.f(entries, "entries");
            Iterator it = entries.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (kotlin.jvm.internal.o.b(((uy5) next).f412097d, stringExtra)) {
                        break;
                    }
                }
            }
            uy5 uy5Var = (uy5) next;
            long j16 = uy5Var != null ? uy5Var.f412098e : 0L;
            SnsMethodCalculate.markEndTimeMs("getUserExpireTime", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
            kx3.b bVar = kx3.b.f294493a;
            if (j16 == 0) {
                g4Var.a(1, R.string.o_4);
                bVar.g("view_exp", 1);
            } else if (jCurrentTimeMillis >= j16) {
                fz3.d dVar2 = fz3.d.f234378a;
                SnsMethodCalculate.markStartTimeMs("updateIsNotFirstTime", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
                r4 r4VarE = r4.E("sns_config", j1.b().h(), 1);
                byte[] bArrJ2 = r4VarE.j("KVWsUserTimeKey");
                ty5 ty5Var2 = new ty5();
                if (!x8.M0(bArrJ2)) {
                    ty5Var2.parseFrom(bArrJ2);
                }
                ListIterator listIterator = ty5Var2.f411156d.listIterator();
                kotlin.jvm.internal.o.f(listIterator, "listIterator(...)");
                while (true) {
                    if (!listIterator.hasNext()) {
                        r4VarE.D("KVWsUserTimeKey", ty5Var2.toByteArray());
                        SnsMethodCalculate.markEndTimeMs("updateIsNotFirstTime", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
                        break;
                    }
                    uy5 uy5Var2 = (uy5) listIterator.next();
                    if (kotlin.jvm.internal.o.b(uy5Var2.f412097d, stringExtra)) {
                        m2.j("MicroMsg.Improve.SnsConfig", "[wsAvoidFold] updateIsNotFirstTime update: userName: " + uy5Var2.f412097d + " isNotFirstTime old:" + uy5Var2.f412099f + " new:true}", null);
                        uy5Var2.f412099f = true;
                        r4VarE.D("KVWsUserTimeKey", ty5Var2.toByteArray());
                        SnsMethodCalculate.markEndTimeMs("updateIsNotFirstTime", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
                        break;
                    }
                }
                g4Var.a(2, R.string.o_3);
                bVar.g("view_exp", 2);
            } else {
                g4Var.a(3, R.string.o_0);
                bVar.g("view_exp", 3);
            }
            bVar.g("view_exp", 4);
        }
        SnsMethodCalculate.markEndTimeMs("onCreateMMMenu", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3$setupBottomSheet$1");
    }
}
