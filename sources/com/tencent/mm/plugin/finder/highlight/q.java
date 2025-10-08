package com.tencent.mm.plugin.finder.highlight;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.ListIterator;
import xm2.p9;

/* loaded from: classes9.dex */
public final class q implements p9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f105626d;

    public q(s sVar) {
        this.f105626d = sVar;
    }

    @Override // xm2.p9
    public void onVideoPause() {
    }

    @Override // xm2.p9
    public void onVideoPlay() {
    }

    @Override // xm2.p9
    public void x2(long j16, long j17) {
        Object obj;
        Object objPrevious;
        long j18 = j16 / 1000;
        n nVar = this.f105626d.f105630f;
        ArrayList arrayList = nVar.f105616c;
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            obj = null;
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            d dVar = (d) objPrevious;
            if (j18 >= ((long) dVar.f105592d.getInteger(0)) && j18 < ((long) dVar.f105592d.getInteger(1))) {
                break;
            }
        }
        d dVar2 = (d) objPrevious;
        if (dVar2 == null) {
            ListIterator listIterator2 = arrayList.listIterator(arrayList.size());
            while (true) {
                if (!listIterator2.hasPrevious()) {
                    break;
                }
                Object objPrevious2 = listIterator2.previous();
                if (j18 >= ((long) ((d) objPrevious2).f105592d.getInteger(0))) {
                    obj = objPrevious2;
                    break;
                }
            }
            nVar.b((d) obj);
            return;
        }
        if (!kotlin.jvm.internal.o.b(nVar.f105619f, dVar2)) {
            nVar.f105619f = dVar2;
            WxRecyclerAdapter wxRecyclerAdapter = nVar.f105618e;
            if (wxRecyclerAdapter == null) {
                kotlin.jvm.internal.o.o("adapter");
                throw null;
            }
            wxRecyclerAdapter.notifyDataSetChanged();
            nVar.b(dVar2);
        }
        nVar.f105621h = -1;
    }
}
