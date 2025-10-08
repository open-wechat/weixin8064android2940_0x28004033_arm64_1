package oq0;

import android.graphics.Bitmap;
import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.j0;
import com.tencent.maas.moviecomposing.k0;
import com.tencent.maas.moviecomposing.l0;
import com.tencent.maas.moviecomposing.layout.OffsetRange;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes12.dex */
public final class m implements j0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f321395a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f321396b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MJID f321397c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OffsetRange f321398d;

    public m(n nVar, r rVar, MJID mjid, OffsetRange offsetRange) {
        this.f321395a = nVar;
        this.f321396b = rVar;
        this.f321397c = mjid;
        this.f321398d = offsetRange;
    }

    @Override // com.tencent.maas.moviecomposing.j0
    public final void a(k0 task, int i16, l0 l0Var) {
        Bitmap bitmap;
        Bitmap bitmap2;
        MJTimeRange mJTimeRange;
        kotlin.jvm.internal.o.g(task, "task");
        n nVar = this.f321395a;
        ConcurrentHashMap concurrentHashMap = nVar.f321407i;
        r rVar = this.f321396b;
        boolean zContainsKey = concurrentHashMap.containsKey(rVar);
        ConcurrentHashMap concurrentHashMap2 = nVar.f321407i;
        if (zContainsKey) {
            if ((l0Var != null ? l0Var.f29953a : null) != null) {
                q qVar = (q) concurrentHashMap2.get(rVar);
                if (qVar != null) {
                    qVar.f321411a = task;
                }
                Bitmap bitmap3 = l0Var.f29953a;
                kotlin.jvm.internal.o.f(bitmap3, "bitmap");
                Bitmap bitmapB = o.b(bitmap3, nVar.b());
                q qVar2 = (q) concurrentHashMap2.get(rVar);
                if (qVar2 != null) {
                    qVar2.f321413c = new p(bitmapB, l0Var.f29955c);
                }
                q qVar3 = (q) concurrentHashMap2.get(rVar);
                if (qVar3 != null) {
                    qVar3.f321414d = l0Var.f29954b;
                }
                OffsetRange offsetRange = this.f321398d;
                kotlin.jvm.internal.o.f(offsetRange, "$offsetRange");
                qr0.j jVar = (qr0.j) nVar.f321399a;
                jVar.getClass();
                MJID segmentID = this.f321397c;
                kotlin.jvm.internal.o.g(segmentID, "segmentID");
                jVar.f339200a.f(segmentID, offsetRange);
            }
        }
        task.toString();
        q qVar4 = (q) concurrentHashMap2.get(rVar);
        if (qVar4 != null && (mJTimeRange = qVar4.f321412b) != null) {
            o.c(mJTimeRange);
        }
        if (l0Var != null && (bitmap2 = l0Var.f29953a) != null) {
            bitmap2.getWidth();
        }
        if (l0Var == null || (bitmap = l0Var.f29953a) == null) {
            return;
        }
        bitmap.getHeight();
    }
}
