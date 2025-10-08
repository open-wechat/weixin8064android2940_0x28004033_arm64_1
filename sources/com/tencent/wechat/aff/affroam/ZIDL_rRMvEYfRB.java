package com.tencent.wechat.aff.affroam;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.zidl2.ZidlBaseBridge;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
class ZIDL_rRMvEYfRB extends ZidlBaseBridge implements y0 {

    /* renamed from: a, reason: collision with root package name */
    public z0 f202373a;

    private native void ZIDL_BI(long j16, byte[] bArr, byte[] bArr2);

    public void ZIDL_A() {
        ih1.e eVar;
        w wVar;
        ah1.w wVar2 = (ah1.w) this.f202373a;
        wVar2.getClass();
        m2.j("MicroMsg.CustomRoamDiskManagerImpl", "[+] Scan devices for custom roam disks.", null);
        hh1.l lVar = hh1.l.f261626a;
        kh1.v vVar = kh1.v.f289500a;
        List listA = vVar.a();
        m2.j("MicroMsg.UsbVolumeHelper", "allDevices=" + listA, null);
        List listB = vVar.b();
        HashMap map = new HashMap();
        Iterator it = ((ArrayList) listB).iterator();
        while (it.hasNext()) {
            ih1.d dVar = (ih1.d) it.next();
            map.put(dVar.f270026f, dVar);
        }
        m2.j("MicroMsg.UsbVolumeHelper", "connectedDevices=" + map, null);
        ArrayList arrayList = new ArrayList();
        Iterator it5 = ((ArrayList) listA).iterator();
        while (it5.hasNext()) {
            Object next = it5.next();
            if (map.containsKey(((ih1.d) next).f270026f)) {
                arrayList.add(next);
            }
        }
        m2.j("MicroMsg.UsbVolumeHelper", "availableDevices=" + arrayList, null);
        Iterator it6 = arrayList.iterator();
        while (it6.hasNext()) {
            ih1.d dVar2 = (ih1.d) it6.next();
            m2.j("MicroMsg.CustomRoamDiskManagerImpl", "discoverUSBDisk device=" + dVar2, null);
            dVar2.getClass();
            p pVar = new p();
            pVar.f202530e = dVar2.f270021a;
            pVar.f202529d = dVar2.b();
            ih1.g gVar = dVar2.f270022b;
            gVar.getClass();
            ih1.e[] eVarArr = ih1.g.f270033e;
            int length = eVarArr.length;
            int i16 = 0;
            while (true) {
                if (i16 >= length) {
                    eVar = null;
                    break;
                }
                eVar = eVarArr[i16];
                if (eVar.f270029a == gVar) {
                    break;
                } else {
                    i16++;
                }
            }
            if (eVar == null || (wVar = eVar.f270030b) == null) {
                wVar = w.AFFROAM_DEVICE_TYPE_UNKNOWN;
            }
            pVar.f202531f = wVar;
            y0 y0Var = wVar2.f3516a;
            if (y0Var != null) {
                ((ZIDL_rRMvEYfRB) y0Var).f0(pVar, pVar.f202532g.g());
            }
        }
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseBridge
    public void attachStub(Object obj) {
        z0 z0Var = (z0) obj;
        this.f202373a = z0Var;
        ((ah1.w) z0Var).f3516a = this;
    }

    public void f0(p pVar, byte[] bArr) {
        ZIDL_BI(this.nativeHandler, pVar.toByteArrayOrNull(), bArr);
    }
}
