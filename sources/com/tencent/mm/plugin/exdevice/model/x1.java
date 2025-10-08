package com.tencent.mm.plugin.exdevice.model;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.p44;
import wq4.q44;
import wq4.rg3;

/* loaded from: classes7.dex */
public class x1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f93558d;

    /* renamed from: e */
    public final /* synthetic */ rg3 f93559e;

    public x1(a2 a2Var, int i16, rg3 rg3Var) {
        this.f93558d = i16;
        this.f93559e = rg3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        Cursor cursorK;
        boolean z16;
        rg0.j1.i();
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_EXDEVICE_BIND_STORAGE_DEVICE_COUNT_INT_SYNC, Integer.valueOf(this.f93558d));
        rg3 rg3Var = this.f93559e;
        int i16 = rg3Var.f409045d;
        rg0.j1.i();
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_EXDEVICE_BIND_IOT_DEVICE_COUNT_INT_SYNC, Integer.valueOf(i16));
        LinkedList linkedList = rg3Var.f409046e;
        List<zv1.f> listX0 = l3.Fa().x0();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.HardIotDeviceInfoStorage", "iotDevice old size = %d new size = %d", Integer.valueOf(((LinkedList) listX0).size()), Integer.valueOf(linkedList.size()));
        for (zv1.f fVar : listX0) {
            Iterator it = linkedList.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((q44) it.next()).f407998e.equals(fVar.field_deviceId)) {
                        z16 = true;
                        break;
                    }
                } else {
                    z16 = false;
                    break;
                }
            }
            if (!z16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.HardIotDeviceInfoStorage", "delete iot deviceId %s, deviceType %s ", fVar.field_deviceId, Integer.valueOf(fVar.field_deviceType));
                l3.Fa().delete(fVar, new String[0]);
            }
        }
        Iterator it5 = linkedList.iterator();
        while (it5.hasNext()) {
            q44 q44Var = (q44) it5.next();
            zv1.g gVarFa = l3.Fa();
            String str = q44Var.f407998e;
            gVarFa.getClass();
            zv1.f fVar2 = null;
            if (!x8.K0(str) && (cursorK = gVarFa.f447622d.k("HardIotDeviceInfo", null, "deviceId=?", new String[]{str}, null, null, null, 2)) != null) {
                if (cursorK.moveToFirst()) {
                    fVar2 = new zv1.f();
                    fVar2.convertFrom(cursorK);
                    cursorK.close();
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.exdevice.HardIotDeviceInfoStorage", "get null with deviceId:" + str, null);
                    cursorK.close();
                }
            }
            zv1.f fVar3 = new zv1.f();
            fVar3.field_deviceId = q44Var.f407998e;
            fVar3.field_deviceType = q44Var.f407997d;
            fVar3.field_iconUrl = q44Var.f408000g;
            fVar3.field_nickName = q44Var.f407999f;
            LinkedList linkedList2 = q44Var.f408001h;
            StringBuffer stringBuffer = new StringBuffer();
            if (linkedList2 != null && linkedList2.size() > 0) {
                Iterator it6 = linkedList2.iterator();
                while (it6.hasNext()) {
                    stringBuffer.append((Integer) it6.next());
                    stringBuffer.append(" ");
                }
                stringBuffer.trimToSize();
            }
            fVar3.field_supportMsgTypeList = stringBuffer.toString().replace(" ", ",");
            p44 p44Var = q44Var.f408002i;
            if (p44Var != null) {
                fVar3.field_productType = p44Var.f407069e;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.HardIotDeviceInfoStorage", "update deviceId %s, deviceType = %d, nickName = %s, supportMsgTypeList = %s ret = %b", fVar3.field_deviceId, Integer.valueOf(fVar3.field_deviceType), fVar3.field_nickName, fVar3.field_supportMsgTypeList, Boolean.valueOf(fVar2 == null ? l3.Fa().insert(fVar3) : l3.Fa().update(fVar3, new String[0])));
        }
    }
}
