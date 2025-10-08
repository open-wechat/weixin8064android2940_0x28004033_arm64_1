package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.p41;

/* loaded from: classes2.dex */
public final class ea implements com.tencent.mm.modelbase.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fa f101975d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f101976e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f101977f;

    public ea(fa faVar, long j16, di5.l lVar) {
        this.f101975d = faVar;
        this.f101976e = j16;
        this.f101977f = lVar;
    }

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.protobuf.f fVar;
        LinkedList list;
        if (i16 != 0 || i17 != 0 || (fVar = oVar.f66621b.f66604a) == null) {
            vc5.g.d("MicroMsg.MegaVideoAutoPlayLoader", "try fetchAutoPlayFeed fail, errType:" + i16 + ", errCode:" + i17 + ", errMsg:" + str);
            return 0;
        }
        String strE0 = null;
        p41 p41Var = fVar instanceof p41 ? (p41) fVar : null;
        com.tencent.mm.protobuf.g byteString = p41Var != null ? p41Var.getByteString(2) : null;
        fa faVar = this.f101975d;
        faVar.f102006a = byteString;
        faVar.f102008c.put(Long.valueOf(this.f101976e), p41Var);
        di5.l lVar = this.f101977f;
        if (lVar != null && p41Var != null) {
            lVar.invoke(p41Var);
        }
        StringBuilder sb6 = new StringBuilder("try fetchAutoPlayFeed ok, ");
        if (p41Var != null && (list = p41Var.getList(1)) != null) {
            ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(((FinderObject) it.next()).getId()));
            }
            strE0 = ph5.n0.e0(arrayList, ";", null, null, 0, null, null, 62, null);
        }
        sb6.append(strE0);
        vc5.g.c("MicroMsg.MegaVideoAutoPlayLoader", sb6.toString());
        return 0;
    }
}
