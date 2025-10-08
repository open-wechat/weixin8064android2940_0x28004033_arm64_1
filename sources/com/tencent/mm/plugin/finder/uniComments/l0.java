package com.tencent.mm.plugin.finder.uniComments;

import android.database.Cursor;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.cs2;
import wq4.ds2;

/* loaded from: classes2.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f122515d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o0 f122516e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(boolean z16, o0 o0Var) {
        super(1);
        this.f122515d = z16;
        this.f122516e = o0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        bm2.c cVar;
        pj0.r task = (pj0.r) obj;
        kotlin.jvm.internal.o.g(task, "task");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusCommentDrawerPresenter", "refreshData " + this.f122515d, null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        ph5.p0 p0Var = ph5.p0.f327427d;
        h0Var.f292782d = p0Var;
        kotlin.jvm.internal.h0 h0Var2 = new kotlin.jvm.internal.h0();
        h0Var2.f292782d = p0Var;
        if (this.f122516e.f122562w == 0) {
            defpackage.t tVarA = defpackage.t.f360018f.a();
            em2.a aVar = this.f122516e.f122552m;
            if (aVar == null) {
                kotlin.jvm.internal.o.o("feedObj");
                throw null;
            }
            long j16 = aVar.f222078f;
            String str = tVarA.f360023e + " WHERE actionType = 1 and feedId = " + j16 + " ORDER BY postTime DESC";
            Cursor cursorA = tVarA.f360022d.a(str, null, 2);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusActionStorage", "getAllUnsentCommentsByFeedId " + j16 + ' ' + str, null);
            LinkedList linkedList = new LinkedList();
            try {
                if (cursorA.moveToFirst()) {
                    do {
                        fm2.a aVar2 = new fm2.a();
                        aVar2.convertFrom(cursorA);
                        linkedList.add(aVar2);
                    } while (cursorA.moveToNext());
                }
                ai5.b.a(cursorA, null);
                h0Var.f292782d = linkedList;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : linkedList) {
                    if (((fm2.a) obj2).J0() != 0) {
                        arrayList.add(obj2);
                    }
                }
                h0Var2.f292782d = arrayList;
                Iterable iterable = (Iterable) h0Var.f292782d;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : iterable) {
                    if (((fm2.a) obj3).J0() == 0) {
                        arrayList2.add(obj3);
                    }
                }
                h0Var.f292782d = arrayList2;
            } finally {
            }
        }
        if (this.f122515d) {
            cVar = new bm2.c();
            o0 o0Var = this.f122516e;
            em2.a aVar3 = o0Var.f122552m;
            if (aVar3 == null) {
                kotlin.jvm.internal.o.o("feedObj");
                throw null;
            }
            String userName = aVar3.f222074b;
            String entity_id = aVar3.f222073a;
            long j17 = o0Var.f122562w;
            kotlin.jvm.internal.o.g(userName, "userName");
            kotlin.jvm.internal.o.g(entity_id, "entity_id");
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            cs2 cs2Var = new cs2();
            cs2Var.f396730f = entity_id;
            cs2Var.f396738q = userName;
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
            lVar.f66576c = "/cgi-bin/micromsg-bin/statusgetcommentlist";
            lVar.f66577d = 7865;
            cVar.k(lVar.a());
        } else {
            cVar = new bm2.c();
            o0 o0Var2 = this.f122516e;
            em2.a aVar4 = o0Var2.f122552m;
            if (aVar4 == null) {
                kotlin.jvm.internal.o.o("feedObj");
                throw null;
            }
            String userName2 = aVar4.f222074b;
            String entity_id2 = aVar4.f222073a;
            com.tencent.mm.protobuf.g gVar = o0Var2.f122557r;
            kotlin.jvm.internal.o.g(userName2, "userName");
            kotlin.jvm.internal.o.g(entity_id2, "entity_id");
            com.tencent.mm.modelbase.l lVar2 = new com.tencent.mm.modelbase.l();
            cs2 cs2Var2 = new cs2();
            cs2Var2.f396730f = entity_id2;
            cs2Var2.f396738q = userName2;
            cs2Var2.f396735n = 1;
            cs2Var2.f396739r = gVar;
            lVar2.f66574a = cs2Var2;
            lVar2.f66575b = new ds2();
            lVar2.f66576c = "/cgi-bin/micromsg-bin/statusgetcommentlist";
            lVar2.f66577d = 7865;
            cVar.k(lVar2.a());
        }
        cVar.j().i(new i0(this.f122516e, this.f122515d, h0Var2, h0Var)).s(new k0(this.f122516e, this.f122515d, jCurrentTimeMillis, task)).m(this.f122516e);
        return oh5.f0.f319900a;
    }
}
