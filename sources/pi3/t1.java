package pi3;

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import vj.s7;

/* loaded from: classes3.dex */
public final class t1 implements s7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f327684a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q2 f327685b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f327686c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f327687d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f327688e;

    public t1(long j16, q2 q2Var, ArrayList arrayList, boolean z16, di5.l lVar) {
        this.f327684a = j16;
        this.f327685b = q2Var;
        this.f327686c = arrayList;
        this.f327687d = z16;
        this.f327688e = lVar;
    }

    @Override // vj.s7
    public void a(Exception e16) {
        kotlin.jvm.internal.o.g(e16, "e");
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImproveEditPhotoPreviewPlugin", "photoEditor onError: %s", e16);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(985L, 125L, 1L, false);
        boolean z16 = x8.f182599a;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(985L, 128L, SystemClock.elapsedRealtime() - this.f327684a, false);
        yi3.h.f437076a.h();
        this.f327685b.A = false;
    }

    @Override // vj.s7
    public void b(Bitmap bitmap, boolean z16) {
        StringBuilder sb6 = new StringBuilder("photoEditor onSuccess: ");
        sb6.append(bitmap);
        sb6.append(" isNever\uff1a");
        sb6.append(z16);
        sb6.append("  cost:");
        boolean z17 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j16 = this.f327684a;
        sb6.append(jElapsedRealtime - j16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoPreviewPlugin", sb6.toString(), null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(985L, 128L, SystemClock.elapsedRealtime() - j16, false);
        if (bitmap == null) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(985L, 126L, 1L, false);
        }
        if (bitmap != null) {
            kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, kotlinx.coroutines.p1.f293216c, null, new s1(bitmap, this.f327685b, this.f327684a, this.f327686c, this.f327687d, this.f327688e, null), 2, null);
        }
    }
}
