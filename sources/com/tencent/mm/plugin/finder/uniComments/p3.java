package com.tencent.mm.plugin.finder.uniComments;

import android.database.Cursor;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.cs2;
import wq4.ds2;

/* loaded from: classes2.dex */
public final class p3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f122582d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q3 f122583e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p3(boolean z16, q3 q3Var) {
        super(1);
        this.f122582d = z16;
        this.f122583e = q3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        bm2.a aVar;
        pj0.r task = (pj0.r) obj;
        kotlin.jvm.internal.o.g(task, "task");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicUni.DrawerPresenter", "refreshData " + this.f122582d, null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        ph5.p0 p0Var = ph5.p0.f327427d;
        h0Var.f292782d = p0Var;
        kotlin.jvm.internal.h0 h0Var2 = new kotlin.jvm.internal.h0();
        h0Var2.f292782d = p0Var;
        if (this.f122583e.f122604t == 0) {
            fm2.h hVarA = fm2.h.f231783f.a();
            em2.b bVar = this.f122583e.f122595h;
            if (bVar == null) {
                kotlin.jvm.internal.o.o("feedObj");
                throw null;
            }
            long j16 = bVar.f222085f;
            String str = hVarA.f231788e + " WHERE actionType = 1 and feedId = " + j16 + " ORDER BY postTime DESC";
            Cursor cursorA = hVarA.f231787d.a(str, null, 2);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicUni.UniActionStorage", "getAllUnsentCommentsByFeedId " + j16 + ' ' + str, null);
            LinkedList linkedList = new LinkedList();
            try {
                if (cursorA.moveToFirst()) {
                    do {
                        fm2.c cVar = new fm2.c();
                        cVar.convertFrom(cursorA);
                        linkedList.add(cVar);
                    } while (cursorA.moveToNext());
                }
                ai5.b.a(cursorA, null);
                h0Var.f292782d = linkedList;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : linkedList) {
                    if (((fm2.c) obj2).Q0() != 0) {
                        arrayList.add(obj2);
                    }
                }
                h0Var2.f292782d = arrayList;
                Iterable iterable = (Iterable) h0Var.f292782d;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : iterable) {
                    if (((fm2.c) obj3).Q0() == 0) {
                        arrayList2.add(obj3);
                    }
                }
                h0Var.f292782d = arrayList2;
            } finally {
            }
        }
        if (this.f122582d) {
            aVar = new bm2.a();
            q3 q3Var = this.f122583e;
            em2.b bVar2 = q3Var.f122595h;
            if (bVar2 == null) {
                kotlin.jvm.internal.o.o("feedObj");
                throw null;
            }
            String app_name = bVar2.f222080a;
            String entity_id = bVar2.f222081b;
            long j17 = q3Var.f122604t;
            kotlin.jvm.internal.o.g(app_name, "app_name");
            kotlin.jvm.internal.o.g(entity_id, "entity_id");
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            cs2 cs2Var = new cs2();
            cs2Var.f396729e = app_name;
            cs2Var.f396730f = entity_id;
            cs2Var.f396728d = g32.i4.f235504a.a(6953);
            Long lValueOf = Long.valueOf(j17);
            if (!(lValueOf.longValue() != 0)) {
                lValueOf = null;
            }
            if (lValueOf != null) {
                lValueOf.longValue();
                cs2Var.f396733i = j17;
            }
            lVar.f66574a = cs2Var;
            lVar.f66575b = new ds2();
            lVar.f66576c = "/cgi-bin/micromsg-bin/finderunigetcomment";
            lVar.f66577d = 6953;
            aVar.k(lVar.a());
        } else {
            aVar = new bm2.a();
            q3 q3Var2 = this.f122583e;
            em2.b bVar3 = q3Var2.f122595h;
            if (bVar3 == null) {
                kotlin.jvm.internal.o.o("feedObj");
                throw null;
            }
            String app_name2 = bVar3.f222080a;
            String entity_id2 = bVar3.f222081b;
            com.tencent.mm.protobuf.g gVar = q3Var2.f122599o;
            kotlin.jvm.internal.o.g(app_name2, "app_name");
            kotlin.jvm.internal.o.g(entity_id2, "entity_id");
            com.tencent.mm.modelbase.l lVar2 = new com.tencent.mm.modelbase.l();
            cs2 cs2Var2 = new cs2();
            cs2Var2.f396729e = app_name2;
            cs2Var2.f396730f = entity_id2;
            cs2Var2.f396728d = g32.i4.f235504a.a(6953);
            cs2Var2.f396735n = 1;
            cs2Var2.f396739r = gVar;
            lVar2.f66574a = cs2Var2;
            lVar2.f66575b = new ds2();
            lVar2.f66576c = "/cgi-bin/micromsg-bin/finderunigetcomment";
            lVar2.f66577d = 6953;
            aVar.k(lVar2.a());
        }
        aVar.j().i(new m3(this.f122583e, this.f122582d, h0Var2, h0Var)).s(new o3(this.f122583e, this.f122582d, jCurrentTimeMillis, task)).m(this.f122583e);
        return oh5.f0.f319900a;
    }
}
