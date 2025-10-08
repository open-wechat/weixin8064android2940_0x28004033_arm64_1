package com.tencent.mm.plugin.multitalk.ilinkservice;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes13.dex */
public class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f141064d;

    public z(a0 a0Var) {
        this.f141064d = a0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = true;
        if (i4.INSTANCE.f140832n != 1) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Multitalk.ILinkMemberMgr", "hy: not in room, ignore speaker change", null);
            return;
        }
        ArrayList arrayList = new ArrayList(5);
        Iterator it = this.f141064d.f140704d.f140716a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            w wVar = (w) it.next();
            i4.INSTANCE.getClass();
            if (g0.f140784c.GetVoiceActivity(wVar.f141039a) > 0) {
                arrayList.add(wVar);
            }
        }
        Collections.sort(arrayList, new y(this));
        c0 c0Var = this.f141064d.f140704d;
        if (c0Var.f140725j != null) {
            if (arrayList.size() != c0Var.f140725j.size()) {
                z16 = false;
                break;
            }
            for (int i16 = 0; i16 < arrayList.size(); i16++) {
                if (((w) arrayList.get(i16)).f141039a != ((w) c0Var.f140725j.get(i16)).f141039a) {
                    z16 = false;
                    break;
                }
            }
        }
        if (!z16) {
            synchronized (this.f141064d.f140704d.f140726k) {
                Iterator it5 = this.f141064d.f140704d.f140726k.iterator();
                while (it5.hasNext()) {
                    j2 j2Var = (j2) ((b0) it5.next());
                    j2Var.getClass();
                    j2Var.f140862a.H(new i2(j2Var, arrayList));
                }
            }
        }
        this.f141064d.f140704d.f140725j = arrayList;
    }
}
