package com.tencent.mm.plugin.exdevice.model;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.gd4;
import wq4.t23;
import wq4.tl3;
import wq4.ul3;

/* loaded from: classes10.dex */
public class y1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ t23 f93566d;

    /* renamed from: e */
    public final /* synthetic */ a2 f93567e;

    public y1(a2 a2Var, t23 t23Var) {
        this.f93567e = a2Var;
        this.f93566d = t23Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        t23 t23Var;
        boolean zInsert;
        String str;
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        a2 a2Var = this.f93567e;
        a2Var.i(jCurrentTimeMillis);
        zv1.c cVarYa = l3.ya();
        cVarYa.getClass();
        LinkedList linkedList = new LinkedList();
        Cursor all = cVarYa.getAll();
        if (all != null && all.moveToFirst()) {
            do {
                zv1.b bVar = new zv1.b();
                bVar.convertFrom(all);
                linkedList.add(bVar);
            } while (all.moveToNext());
        }
        if (all != null) {
            all.close();
        }
        Iterator it = linkedList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            boolean z17 = true;
            t23Var = this.f93566d;
            if (!zHasNext) {
                break;
            }
            zv1.b bVar2 = (zv1.b) it.next();
            Iterator it5 = t23Var.f410414e.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    z17 = false;
                    break;
                }
                tl3 tl3Var = ((gd4) it5.next()).f399833d;
                if (bVar2.field_deviceType.equals(tl3Var.f410856d) && bVar2.field_deviceID.equals(tl3Var.f410857e)) {
                    break;
                }
            }
            if (!z17) {
                String str2 = bVar2.field_deviceID;
                a2.a(a2Var, bVar2);
                l3.ya().x0(bVar2.field_deviceID, bVar2.field_deviceType);
                l3.ga().o(bVar2.field_deviceID, false);
            }
        }
        Iterator it6 = t23Var.f410414e.iterator();
        while (it6.hasNext()) {
            gd4 gd4Var = (gd4) it6.next();
            ul3 ul3Var = gd4Var.f399834e;
            tl3 tl3Var2 = gd4Var.f399833d;
            if (tl3Var2 != null && ul3Var != null && !x8.K0(tl3Var2.f410857e)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.GetBoundDeviceLogic", "ModHardDevice deviceId = %s, deviceType = %s, BindFlag = %s", tl3Var2.f410857e, tl3Var2.f410856d, Integer.valueOf(gd4Var.f399835f));
                zv1.b bVarD1 = l3.ya().d1(tl3Var2.f410857e);
                if (2 == gd4Var.f399835f) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.exdevice.GetBoundDeviceLogic", "This Device is unbind, Just leave. deviceId = %s, mac = %s, brandName = %s", tl3Var2.f410857e, ul3Var.f411717f, ul3Var.f411715d);
                    if (bVarD1 != null) {
                        a2.a(a2Var, bVarD1);
                        l3.ya().x0(bVarD1.field_deviceID, bVarD1.field_deviceType);
                        l3.ga().o(bVarD1.field_deviceID, false);
                    }
                } else {
                    zv1.b bVar3 = new zv1.b();
                    bVar3.field_deviceID = tl3Var2.f410857e;
                    bVar3.field_deviceType = tl3Var2.f410856d;
                    bVar3.field_connProto = ul3Var.f411718g;
                    bVar3.field_connStrategy = ul3Var.f411719h;
                    bVar3.field_closeStrategy = ul3Var.f411720i;
                    int i16 = ul3Var.f411731w;
                    if (i16 == 2 && bVarD1 != null && (str = bVarD1.f248198y) != null) {
                        ul3Var.f411724p = str;
                    }
                    bVar3.f248198y = ul3Var.f411724p;
                    bVar3.D = ul3Var.f411729u;
                    bVar3.C = ul3Var.f411728t;
                    bVar3.B = ul3Var.f411727s;
                    bVar3.E = ul3Var.f411730v;
                    bVar3.f248199z = ul3Var.f411725q;
                    bVar3.A = ul3Var.f411726r;
                    bVar3.F = i16;
                    bVar3.G = ul3Var.f411732x;
                    bVar3.H = ul3Var.f411733y;
                    bVar3.I = ul3Var.f411734z;
                    bVar3.f248179J = ul3Var.A;
                    bVar3.K = ul3Var.B;
                    bVar3.f248193t = true;
                    bVar3.field_url = "";
                    bVar3.field_mac = ew1.i.h(ew1.i.k(ul3Var.f411717f));
                    bVar3.field_md5Str = rj.k.g(new String(tl3Var2.f410856d + tl3Var2.f410857e).getBytes());
                    bVar3.field_authKey = ul3Var.f411716e;
                    bVar3.field_brandName = ul3Var.f411715d;
                    if (bVar3.field_mac == 0) {
                        bVar3.field_mac = System.currentTimeMillis();
                    }
                    if (bVarD1 == null) {
                        zInsert = l3.ya().insert(bVar3);
                        if (zInsert) {
                            l3.ga().o(bVar3.field_deviceID, true);
                        }
                    } else {
                        zInsert = l3.ya().v1(bVar3) != 0;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.GetBoundDeviceLogic", "insert HardDeviceInfo %s, brandName = %s, deviceID = %s, deviceType = %s, connProto = %s, connStrategy = %s, closeStrategy = %s, mac = %s", Boolean.valueOf(zInsert), bVar3.field_brandName, bVar3.field_deviceID, tl3Var2.f410856d, bVar3.field_connProto, Integer.valueOf(bVar3.field_connStrategy), Integer.valueOf(bVar3.field_closeStrategy), Long.valueOf(bVar3.field_mac));
                }
            }
        }
    }
}
