package com.tencent.mm.ui.chatting.component;

import android.content.ContentValues;
import android.content.DialogInterface;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class yd implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f188376d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ud f188377e;

    public yd(ud udVar, com.tencent.mm.storage.i8 i8Var) {
        this.f188377e = udVar;
        this.f188376d = i8Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) throws Throwable {
        androidx.lifecycle.c1 c1VarA;
        ud.k0(this.f188376d, this.f188377e.f186947d.v());
        if (((d7) ((hx4.d0) this.f188377e.f186947d.f315255c.a(hx4.d0.class))).o0()) {
            if (((d7) ((hx4.d0) this.f188377e.f186947d.f315255c.a(hx4.d0.class))).m0(this.f188376d.getMsgId())) {
                if (((d7) ((hx4.d0) this.f188377e.f186947d.f315255c.a(hx4.d0.class))).j0(this.f188376d.getMsgId()) >= 0) {
                    Iterator it = ((ArrayList) ((d7) ((hx4.d0) this.f188377e.f186947d.f315255c.a(hx4.d0.class))).k0(this.f188376d.getMsgId())).iterator();
                    while (it.hasNext()) {
                        com.tencent.mm.storage.i8 i8Var = (com.tencent.mm.storage.i8) it.next();
                        nt0.g9.f(i8Var.getMsgId(), i8Var.V0());
                    }
                }
            }
        }
        if (((l6) ((hx4.a0) this.f188377e.f186947d.f315255c.a(hx4.a0.class))).p0() && pz4.l0.f331997a.a()) {
            synchronized (ug0.k.f372755i) {
                rg0.j1.b().c();
                if (!ug0.k.class.isAssignableFrom(com.tencent.mm.storage.k9.class)) {
                    throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
                }
                c1VarA = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(com.tencent.mm.storage.k9.class);
            }
            com.tencent.mm.storage.j9 j9Var = (com.tencent.mm.storage.j9) ((com.tencent.mm.storage.k9) c1VarA).C3(com.tencent.mm.storage.j9.class);
            com.tencent.mm.storage.i8 i8Var2 = this.f188376d;
            com.tencent.mm.storage.d8 d8Var = i8Var2.W1;
            if (d8Var instanceof com.tencent.mm.storage.l9) {
                long j16 = ((com.tencent.mm.storage.l9) d8Var).field_groupId;
                long msgId = i8Var2.getMsgId();
                String strV0 = this.f188376d.V0();
                com.tencent.mm.sdk.platformtools.m2.j("ServiceNotifyAggregationMsgStorage", "deleteGroupItem groupId " + j16 + " msgId " + msgId + " talker " + strV0, null);
                lt4.i0 i0Var = gl.v9.f253175i;
                LinkedList linkedList = new LinkedList();
                LinkedList linkedList2 = new LinkedList();
                LinkedList linkedList3 = new LinkedList();
                linkedList.add(gl.v9.f253176m);
                lt4.h0 h0VarI = gl.v9.f253177n.i(Long.valueOf(j16));
                lt4.d0 d0VarG = gl.v9.f253175i.g(linkedList);
                d0VarG.f300465d = h0VarI;
                d0VarG.f300467f = linkedList2;
                d0VarG.f300468g = linkedList3;
                lt4.g0 g0VarA = d0VarG.a();
                jt4.b bVar = j9Var.f182664g;
                List listJ = g0VarA.j(bVar.L2());
                int i17 = 0;
                while (true) {
                    ArrayList arrayList = (ArrayList) listJ;
                    if (i17 >= arrayList.size()) {
                        break;
                    }
                    long jLongValue = ((Long) arrayList.get(i17)).longValue();
                    if (jLongValue != msgId) {
                        nt0.g9.f(jLongValue, strV0);
                    }
                    i17++;
                }
                lt4.h0 h0VarI2 = gl.v9.f253177n.i(Long.valueOf(j16));
                lt4.i0 i0Var2 = gl.v9.f253175i;
                i0Var2.getClass();
                if (i0Var2 instanceof lt4.v) {
                    throw new IllegalArgumentException("Not support multi table delete");
                }
                String table = i0Var2.f300486a;
                lt4.e eVar = (lt4.e) h0VarI2;
                String strC = eVar.c();
                String[] strArrE = eVar.e();
                kotlin.jvm.internal.o.g(table, "table");
                ht4.i0 i0VarL2 = bVar.L2();
                if (i0VarL2 != null) {
                    i0VarL2.delete(table, strC, strArrE);
                    return;
                }
                return;
            }
            long msgId2 = i8Var2.getMsgId();
            lt4.i0 i0Var3 = gl.v9.f253175i;
            lt4.d0 d0VarI = i0Var3.i();
            lt4.a aVar = gl.v9.f253176m;
            d0VarI.f300465d = aVar.i(Long.valueOf(msgId2));
            d0VarI.f300464c = "MicroMsg.SDK.BaseServiceNotifyAggregationMsg";
            lt4.g0 g0VarA2 = d0VarI.a();
            jt4.b bVar2 = j9Var.f182664g;
            com.tencent.mm.storage.l9 l9Var = (com.tencent.mm.storage.l9) g0VarA2.o(bVar2.L2(), com.tencent.mm.storage.l9.class);
            if (l9Var == null) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("ServiceNotifyAggregationMsgStorage", "deleteSingleItem:" + l9Var.field_msgId, null);
            lt4.h0 h0VarI3 = aVar.i(Long.valueOf(l9Var.field_msgId));
            if (i0Var3 instanceof lt4.v) {
                throw new IllegalArgumentException("Not support multi table delete");
            }
            String table2 = i0Var3.f300486a;
            lt4.e eVar2 = (lt4.e) h0VarI3;
            String strC2 = eVar2.c();
            String[] strArrE2 = eVar2.e();
            kotlin.jvm.internal.o.g(table2, "table");
            ht4.i0 i0VarL22 = bVar2.L2();
            if (i0VarL22 != null) {
                i0VarL22.delete(table2, strC2, strArrE2);
            }
            if (!((l9Var.field_showStatus & 1) == 1)) {
                LinkedList linkedList4 = new LinkedList();
                LinkedList linkedList5 = new LinkedList();
                LinkedList linkedList6 = new LinkedList();
                lt4.i iVarD = gl.v9.f253177n.i(Long.valueOf(l9Var.field_groupId)).d(gl.v9.f253178o.g(1, 1));
                lt4.d0 d0VarG2 = i0Var3.g(linkedList4);
                d0VarG2.f300465d = iVarD;
                d0VarG2.f300467f = linkedList5;
                d0VarG2.f300468g = linkedList6;
                com.tencent.mm.storage.l9 l9Var2 = (com.tencent.mm.storage.l9) d0VarG2.a().o(bVar2.L2(), com.tencent.mm.storage.l9.class);
                if (l9Var2 != null) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("foldCount", Integer.valueOf(l9Var2.field_foldCount - 1));
                    lt4.h0 h0VarI4 = aVar.i(Long.valueOf(l9Var2.field_msgId));
                    lt4.c1 c1VarJ = i0Var3.j(contentValues);
                    c1VarJ.f300459c = h0VarI4;
                    c1VarJ.a().f(bVar2.L2());
                    return;
                }
                return;
            }
            if (l9Var.field_foldCount < 2) {
                return;
            }
            LinkedList linkedList7 = new LinkedList();
            LinkedList linkedList8 = new LinkedList();
            LinkedList linkedList9 = new LinkedList();
            lt4.i iVarD2 = gl.v9.f253177n.i(Long.valueOf(l9Var.field_groupId)).d(aVar.x(Long.valueOf(l9Var.field_msgId)));
            linkedList8.add(aVar.u());
            lt4.d0 d0VarG3 = i0Var3.g(linkedList7);
            d0VarG3.f300465d = iVarD2;
            d0VarG3.f300467f = linkedList8;
            d0VarG3.f300468g = linkedList9;
            d0VarG3.c(1, 0);
            com.tencent.mm.storage.l9 l9Var3 = (com.tencent.mm.storage.l9) d0VarG3.a().o(bVar2.L2(), com.tencent.mm.storage.l9.class);
            if (l9Var3 != null) {
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("foldCount", Integer.valueOf(l9Var.field_foldCount - 1));
                contentValues2.put("showStatus", Integer.valueOf(l9Var.field_showStatus));
                contentValues2.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, l9Var.field_title);
                lt4.h0 h0VarI5 = aVar.i(Long.valueOf(l9Var3.field_msgId));
                lt4.c1 c1VarJ2 = i0Var3.j(contentValues2);
                c1VarJ2.f300459c = h0VarI5;
                int iF = c1VarJ2.a().f(bVar2.L2());
                StringBuilder sb6 = new StringBuilder("deleteSingleItem: update new header");
                sb6.append(iF);
                sb6.append(" ");
                sb6.append((l9Var.field_showStatus & 1) == 1);
                com.tencent.mm.sdk.platformtools.m2.j("ServiceNotifyAggregationMsgStorage", sb6.toString(), null);
            }
        }
    }
}
