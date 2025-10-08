package com.tencent.mm.ui.chatting.presenter;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f189853d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f189854e;

    public a(b bVar, LinkedList linkedList) {
        this.f189854e = bVar;
        this.f189853d = linkedList;
    }

    @Override // java.lang.Runnable
    public void run() {
        LinkedList linkedList = this.f189853d;
        boolean zL0 = x8.L0(linkedList);
        b bVar = this.f189854e;
        if (!zL0) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                zc1.i iVar = (zc1.i) it.next();
                if (iVar != null) {
                    bVar.f189863b.f190000i.add(new g(bVar.f189863b, iVar.f443492a, iVar.f443493b, iVar.f443494c, iVar.f443495d, iVar.f443496e, iVar.f443497f, iVar.f443498g, iVar.f443499h, iVar.f443500i, iVar.f443501j, iVar.f443502k, iVar.f443503l, iVar.f443504m, iVar.f443505n));
                    it = it;
                }
            }
        }
        i iVar2 = bVar.f189863b;
        ArrayList arrayList = iVar2.f190000i;
        iVar2.f190001m = arrayList;
        ox4.f fVar = iVar2.f189997f;
        if (fVar != null) {
            fVar.A(bVar.f189862a, arrayList.size());
        }
    }
}
