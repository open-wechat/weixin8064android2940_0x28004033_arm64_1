package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes13.dex */
public class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f90690d;

    public x(y yVar) {
        this.f90690d = yVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16;
        this.f90690d.f90696d.f90421d++;
        if (o2.INSTANCE.f90570n != n2.InRoom) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.OpenVoice.OpenVoiceMemberMgr", "hy: not in room, ignore speaker change", null);
            return;
        }
        ArrayList arrayList = new ArrayList(5);
        Iterator it = this.f90690d.f90696d.f90418a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            no1.c cVar = (no1.c) it.next();
            o2.INSTANCE.getClass();
            z16 = g0.f90470c.GetVoiceActivity(cVar.f312986a) > 0;
            long j16 = this.f90690d.f90696d.f90421d % 5;
            if (z16) {
                arrayList.add(cVar);
            }
        }
        Collections.sort(arrayList, new w(this));
        a0 a0Var = this.f90690d.f90696d;
        if (a0Var.f90420c == null) {
            z16 = true;
        } else if (arrayList.size() == a0Var.f90420c.size()) {
            for (int i16 = 0; i16 < arrayList.size(); i16++) {
                if (((no1.c) arrayList.get(i16)).f312986a != ((no1.c) a0Var.f90420c.get(i16)).f312986a) {
                    break;
                }
            }
            z16 = true;
        }
        if (!z16) {
            synchronized (this.f90690d.f90696d.f90422e) {
                Iterator it5 = this.f90690d.f90696d.f90422e.iterator();
                while (it5.hasNext()) {
                    f1 f1Var = (f1) ((z) it5.next());
                    f1Var.getClass();
                    f1Var.f90462a.m(new e1(f1Var, arrayList));
                }
            }
        }
        this.f90690d.f90696d.f90420c = arrayList;
    }
}
