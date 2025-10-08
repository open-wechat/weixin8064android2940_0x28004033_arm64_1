package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import wq4.v40;
import wq4.w40;

/* loaded from: classes13.dex */
public class v0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w40 f90673d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f90674e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w0 f90675f;

    public v0(w0 w0Var, w40 w40Var, int i16) {
        this.f90675f = w0Var;
        this.f90673d = w40Var;
        this.f90674e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        LinkedList linkedList;
        LinkedList linkedList2;
        a0 a0Var = this.f90675f.f90687a.f90564f;
        w40 w40Var = this.f90673d;
        ArrayList arrayList = a0Var.f90418a;
        arrayList.clear();
        if (w40Var != null && (linkedList2 = w40Var.f413142f) != null && linkedList2.size() != 0) {
            linkedList2.size();
            Iterator it = linkedList2.iterator();
            while (it.hasNext()) {
                v40 v40Var = (v40) it.next();
                no1.c cVar = new no1.c();
                cVar.f312986a = v40Var.f412221d;
                cVar.f312987b = v40Var.f412222e;
                cVar.f312988c = v40Var.f412224g;
                arrayList.add(cVar);
                cVar.toString();
            }
        }
        v2 v2Var = this.f90675f.f90687a.f90566h;
        w40 w40Var2 = this.f90673d;
        v2Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceVideoMgr", "updateMemberId", null);
        if (w40Var2 != null && (linkedList = w40Var2.f413142f) != null && linkedList.size() != 0) {
            LinkedList linkedList3 = w40Var2.f413142f;
            synchronized (v2Var.f90682b) {
                Iterator it5 = linkedList3.iterator();
                while (it5.hasNext()) {
                    v40 v40Var2 = (v40) it5.next();
                    Iterator it6 = ((HashMap) v2Var.f90682b).entrySet().iterator();
                    while (it6.hasNext()) {
                        d dVar = (d) ((Map.Entry) it6.next()).getValue();
                        if (dVar != null && dVar.getOpenId().equals(v40Var2.f412222e)) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceVideoMgr", "updateMemberId viewId: " + dVar.getViewId() + " openId: " + dVar.getOpenId() + " mid: [" + dVar.getMemberId() + "->" + v40Var2.f412221d, null);
                            dVar.h(v40Var2.f412221d);
                        }
                    }
                }
            }
        }
        Iterator it7 = this.f90675f.f90687a.I1.entrySet().iterator();
        while (true) {
            boolean z16 = false;
            if (!it7.hasNext()) {
                break;
            }
            int iIntValue = ((Integer) ((Map.Entry) it7.next()).getKey()).intValue();
            ArrayList arrayList2 = this.f90675f.f90687a.f90564f.f90418a;
            if (arrayList2 != null) {
                Iterator it8 = arrayList2.iterator();
                while (true) {
                    if (!it8.hasNext()) {
                        break;
                    }
                    no1.c cVar2 = (no1.c) it8.next();
                    if (cVar2 != null && iIntValue == cVar2.f312986a) {
                        z16 = true;
                        break;
                    }
                }
            }
            if (!z16) {
                this.f90675f.f90687a.t(Integer.valueOf(iIntValue), 1, "memberExit");
            }
        }
        o2 o2Var = this.f90675f.f90687a;
        if (o2Var.f90570n != n2.InRoom) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceService", "hy: not in room. do not notify", null);
            return;
        }
        b bVar = o2Var.B;
        if (bVar == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceService", "hy: mCurrentMemeberChangeCallback is null", null);
        } else if (this.f90674e == 0) {
            bVar.a(0, 0, "ok", o2Var.f90564f.f90418a);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenVoice.OpenVoiceService", "hy: invalid member list change. will ignore", null);
            this.f90675f.f90687a.B.a(-10087, this.f90674e, "error in member change", null);
        }
    }
}
