package rq0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.ASRSegmentationInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.n34;
import wq4.o34;

/* loaded from: classes6.dex */
public final class p9 implements ho0.y {

    /* renamed from: a, reason: collision with root package name */
    public final di5.l f348260a;

    public p9(di5.l resultBlock) {
        kotlin.jvm.internal.o.g(resultBlock, "resultBlock");
        this.f348260a = resultBlock;
    }

    @Override // ho0.y
    public void a() {
        this.f348260a.invoke(null);
    }

    @Override // ho0.y
    public void b() {
    }

    @Override // ho0.y
    public void c(List list) {
        ArrayList arrayList;
        if (list != null) {
            arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                LinkedList<n34> sentenceGroup = ((o34) it.next()).f406225e;
                kotlin.jvm.internal.o.f(sentenceGroup, "sentenceGroup");
                ArrayList arrayList2 = new ArrayList(ph5.d0.q(sentenceGroup, 10));
                for (n34 n34Var : sentenceGroup) {
                    arrayList2.add(new ASRSegmentationInfo(new MJTimeRange(MJTime.fromMilliseconds(n34Var.f405352m), MJTime.fromMilliseconds(n34Var.f405347e))));
                }
                ph5.h0.u(arrayList, arrayList2);
            }
        } else {
            arrayList = null;
        }
        this.f348260a.invoke(arrayList);
    }

    @Override // ho0.y
    public void onCancel() {
        this.f348260a.invoke(null);
    }

    @Override // ho0.y
    public void onProgress(float f16) {
    }
}
