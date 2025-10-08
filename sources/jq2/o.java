package jq2;

import android.os.SystemClock;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import rg0.j1;

/* loaded from: classes13.dex */
public final class o implements oz1.r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f282163a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f282164b;

    public o(q qVar, l lVar) {
        this.f282163a = qVar;
        this.f282164b = lVar;
    }

    @Override // oz1.r
    public final void a(String str) {
        q qVar = this.f282163a;
        q.a(qVar);
        StringBuilder sb6 = new StringBuilder("video record done. using: ");
        long j16 = qVar.f282172c;
        boolean z16 = x8.f182599a;
        sb6.append(SystemClock.elapsedRealtime() - j16);
        sb6.append(" ms. file path: ");
        sb6.append(str);
        m2.j("MicroMsg.FaceFlashRecordManagerForPay", sb6.toString(), null);
        if (x8.K0(str) || !w6.k(str)) {
            q.a(qVar);
            m2.e("MicroMsg.FaceFlashRecordManagerForPay", "cdn upload filePath is empty", null);
            oz1.s.e().d();
            return;
        }
        int iOrdinal = this.f282164b.ordinal();
        if (iOrdinal == 0) {
            oz1.s.e().d();
            return;
        }
        if (iOrdinal == 1) {
            LifecycleScope lifecycleScope = j1.b().f345549g.f345451e;
            if (lifecycleScope != null) {
                us4.i.d(lifecycleScope, null, new n(str, qVar, null), 1, null);
                return;
            }
            return;
        }
        if (iOrdinal != 2) {
            q.a(qVar);
            m2.e("MicroMsg.FaceFlashRecordManagerForPay", "invalid cdnUploadType", null);
            oz1.s.e().d();
        } else {
            di5.l lVar = qVar.f282171b;
            if (lVar != null) {
                kotlin.jvm.internal.o.d(str);
                lVar.invoke(str);
            }
        }
    }
}
