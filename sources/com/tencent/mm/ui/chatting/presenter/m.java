package com.tencent.mm.ui.chatting.presenter;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public class m implements d4 {

    /* renamed from: d */
    public final /* synthetic */ n f189956d;

    public m(n nVar) {
        this.f189956d = nVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        Object[] objArr = new Object[2];
        n nVar = this.f189956d;
        objArr[0] = Boolean.valueOf(nVar.f189964f.f190001m == null);
        objArr[1] = Boolean.valueOf(x8.K0(nVar.f189962d));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseHistoryListPresenter", "[onTimerExpired]  mDataListCache is null?:%s mSearchText is null?:%s", objArr);
        if (x8.K0(nVar.f189962d)) {
            s sVar = nVar.f189964f;
            sVar.f189998g.f186798e = nVar.f189962d;
            ArrayList arrayList = sVar.f190001m;
            if (arrayList == null) {
                sVar.a(true);
            } else {
                sVar.f190000i = arrayList;
                x3.h(new k(this));
            }
            return false;
        }
        s sVar2 = nVar.f189964f;
        sVar2.f190000i = sVar2.f190001m;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = nVar.f189964f.f190000i;
        if (arrayList3 != null) {
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                com.tencent.mm.ui.chatting.adapter.f0 f0Var = (com.tencent.mm.ui.chatting.adapter.f0) it.next();
                if (f0Var.d(nVar.f189962d)) {
                    arrayList2.add(f0Var);
                }
            }
        }
        s sVar3 = nVar.f189964f;
        sVar3.f190000i = arrayList2;
        sVar3.f189998g.f186798e = nVar.f189962d;
        x3.h(new l(this));
        return false;
    }
}
