package com.tencent.mm.feature.finder.live;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import wq4.a21;
import wq4.hp1;
import wq4.jp1;
import wq4.qx3;
import wq4.vh1;
import x52.nl;

/* loaded from: classes9.dex */
public final class i2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f62895d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v4 f62896e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f62897f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f62898g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ s00.u0 f62899h;

    public i2(com.tencent.mm.modelbase.f fVar, v4 v4Var, long j16, int i16, s00.u0 u0Var) {
        this.f62895d = fVar;
        this.f62896e = v4Var;
        this.f62897f = j16;
        this.f62898g = i16;
        this.f62899h = u0Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        hp1 hp1Var;
        jp1 jp1Var;
        jp1 jp1Var2;
        LinkedList list;
        LinkedList list2;
        Object next;
        qx3 qx3Var;
        com.tencent.mm.modelbase.f fVar = this.f62895d;
        int i16 = fVar.f66520a;
        long j16 = this.f62897f;
        if (i16 != 0 || fVar.f66521b != 0) {
            ah0.v.V(new h2(this.f62899h, j16));
            return;
        }
        jp1 jp1Var3 = (jp1) ((a21) fVar.f66523d).getCustom(1);
        int integer = jp1Var3 != null ? jp1Var3.getInteger(2) : 1;
        a21 a21Var = (a21) fVar.f66523d;
        v4 v4Var = this.f62896e;
        if (a21Var != null && (qx3Var = (qx3) a21Var.getCustom(9)) != null) {
            String string = qx3Var.getString(0);
            if (!(string == null || string.length() == 0)) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(qx3Var.getString(0));
                String string2 = qx3Var.getString(1);
                boolean z16 = x8.f182599a;
                if (string2 == null) {
                    string2 = "";
                }
                sb6.append(string2);
                v4Var.Re(j16, sb6.toString());
            }
        }
        a21 a21Var2 = (a21) fVar.f66523d;
        if (a21Var2 == null || (list2 = a21Var2.getList(15)) == null) {
            hp1Var = null;
        } else {
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((hp1) next).getInteger(5) == 2) {
                        break;
                    }
                }
            }
            hp1Var = (hp1) next;
        }
        String string3 = hp1Var != null ? hp1Var.getString(0) : null;
        if (!(string3 == null || string3.length() == 0)) {
            StringBuilder sb7 = new StringBuilder();
            sb7.append(hp1Var != null ? hp1Var.getString(0) : null);
            String string4 = hp1Var != null ? hp1Var.getString(1) : null;
            boolean z17 = x8.f182599a;
            sb7.append(string4 != null ? string4 : "");
            v4Var.Re(j16, sb7.toString());
        }
        ah0.v.V(new g2(this.f62899h, this.f62897f, integer, this.f62895d));
        v4Var.f63092g.put(Long.valueOf(j16), new oh5.o(Integer.valueOf(integer), Long.valueOf(System.currentTimeMillis()), fVar.f66523d));
        v4Var.f63095m.put(new oh5.l(Long.valueOf(j16), Integer.valueOf(this.f62898g)), Integer.valueOf(((a21) fVar.f66523d).getInteger(25)));
        a21 a21Var3 = (a21) fVar.f66523d;
        if (a21Var3 != null && (jp1Var2 = (jp1) a21Var3.getCustom(1)) != null && (list = jp1Var2.getList(52)) != null) {
            v4Var.f63094i.put(Long.valueOf(j16), list);
        }
        pp2.r.f329564b = ((a21) fVar.f66523d).getInteger(3);
        nl nlVar = nl.f420402a;
        if (((Number) ((o32.g) ((oh5.n) nl.f420550s3).getValue()).p()).intValue() != 1 || (jp1Var = (jp1) ((a21) fVar.f66523d).getCustom(1)) == null) {
            return;
        }
        vh1 vh1Var = new vh1();
        vh1Var.set(0, 1);
        vh1Var.set(1, "\u5c4f\u853d\u6d4b\u8bd5\nBAN_TEST");
        jp1Var.set(43, vh1Var);
    }
}
