package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.j40;
import wq4.k40;

/* loaded from: classes13.dex */
public class x0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k40 f90691d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f90692e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y0 f90693f;

    public x0(y0 y0Var, k40 k40Var, int i16) {
        this.f90693f = y0Var;
        this.f90691d = k40Var;
        this.f90692e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        LinkedList linkedList;
        y0 y0Var = this.f90693f;
        a0 a0Var = y0Var.f90697a.f90564f;
        ArrayList arrayList = a0Var.f90419b;
        arrayList.clear();
        k40 k40Var = this.f90691d;
        if (k40Var != null && (linkedList = k40Var.f402874f) != null && linkedList.size() != 0) {
            linkedList.size();
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                j40 j40Var = (j40) it.next();
                String strB = a0Var.b(j40Var.f402072d);
                if (!x8.K0(strB)) {
                    no1.c cVar = new no1.c();
                    cVar.f312987b = strB;
                    cVar.f312986a = j40Var.f402072d;
                    cVar.f312988c = j40Var.f402073e;
                    arrayList.add(cVar);
                    cVar.toString();
                }
            }
        }
        int i16 = this.f90692e;
        if (i16 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenVoice.OpenVoiceService", "avmembers changed error: " + i16, null);
            return;
        }
        o2 o2Var = y0Var.f90697a;
        if (o2Var.f90570n != n2.InRoom) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceService", "hy: not in room. do not notify", null);
            return;
        }
        b bVar = o2Var.D;
        if (bVar == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceService", "hy: mCurrentVideoMemberChangeCallback is null", null);
        } else {
            bVar.a(0, 0, "ok", o2Var.f90564f.a());
        }
    }
}
