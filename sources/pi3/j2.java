package pi3;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import java.util.ArrayList;
import vj.q9;
import vj.y7;

/* loaded from: classes3.dex */
public final class j2 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q2 f327604d;

    public j2(q2 q2Var) {
        this.f327604d = q2Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        if (((qe0.o) obj).f335922b) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoPreviewPlugin", "goto finish", null);
            q2 q2Var = this.f327604d;
            q2Var.G();
            yi3.j jVar = yi3.j.f437087a;
            int[] iArr = new int[3];
            q9 q9Var = q2Var.f327658s;
            y7 y7VarB = q9Var != null ? q9Var.b() : null;
            kotlin.jvm.internal.o.d(y7VarB);
            iArr[0] = ((fs4.n) y7VarB).b();
            q9 q9Var2 = q2Var.f327658s;
            y7 y7VarB2 = q9Var2 != null ? q9Var2.b() : null;
            kotlin.jvm.internal.o.d(y7VarB2);
            iArr[1] = ((fs4.n) y7VarB2).e();
            iArr[2] = -1;
            jVar.h(iArr);
            jVar.j(1, 2L);
            q9 q9Var3 = q2Var.f327658s;
            y7 y7VarB3 = q9Var3 != null ? q9Var3.b() : null;
            kotlin.jvm.internal.o.d(y7VarB3);
            boolean zG = ((fs4.n) y7VarB3).g();
            yi3.h hVar = yi3.h.f437076a;
            hVar.n("KEY_PHOTO_IS_EDITED_BOOLEAN", Boolean.valueOf(zG));
            yi3.d.f437064c = zG;
            Object objB = hVar.l().b("KEY_EDIT_SESSION_ID", 0L);
            kotlin.jvm.internal.o.f(objB, "getReportValue(...)");
            yi3.d.f437065d = ((Number) objB).longValue();
            if (zG) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(985L, 118L, 1L, false);
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(985L, 127L, 1L, false);
            if (q2Var.A) {
                return;
            }
            Context context = q2Var.f327648f.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
            if (((Activity) context).isFinishing()) {
                return;
            }
            q2Var.A = true;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoPreviewPlugin", "dofinish time: " + jElapsedRealtime + ' ' + zG, null);
            ArrayList arrayList = new ArrayList();
            qq4.q qVar = q2Var.f327655p;
            if (qVar != null) {
                arrayList.addAll(((qq4.n) qVar).i());
            }
            StringBuilder sb6 = new StringBuilder("doFinish: currentSelectedEmojiList size=");
            qq4.q qVar2 = q2Var.f327655p;
            sb6.append(qVar2 != null ? Integer.valueOf(((ArrayList) ((qq4.n) qVar2).i()).size()) : null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoPreviewPlugin", sb6.toString(), null);
            q9 q9Var4 = q2Var.f327658s;
            if (q9Var4 != null) {
                q9Var4.g(new t1(jElapsedRealtime, q2Var, arrayList, zG, null), false);
            }
        }
    }
}
