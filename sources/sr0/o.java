package sr0;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import com.tencent.maas.base.MJID;
import java.util.Iterator;

/* loaded from: classes12.dex */
public final class o implements tr0.c, tr0.b {

    /* renamed from: a */
    public final RectF f358151a;

    /* renamed from: b */
    public final Path f358152b;

    /* renamed from: c */
    public final /* synthetic */ x f358153c;

    public o(x xVar, Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f358153c = xVar;
        this.f358151a = new RectF();
        this.f358152b = new Path();
    }

    @Override // tr0.c
    public void c(Canvas canvas, z2 context) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        kotlin.jvm.internal.o.g(context, "context");
        pq0.a0 a0Var = context.f358283b;
        Iterator it = a0Var.f329777g.f329860h.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            pq0.b bVar = (pq0.b) it.next();
            MJID mjid = bVar.f329848b;
            pq0.r rVarN = a0Var.n();
            if (!kotlin.jvm.internal.o.b(mjid, rVarN != null ? rVarN.f329848b : null)) {
                f(canvas, context, bVar, false);
            }
        }
        pq0.r rVarN2 = a0Var.n();
        pq0.b bVar2 = rVarN2 instanceof pq0.b ? (pq0.b) rVarN2 : null;
        if (bVar2 != null) {
            f(canvas, context, bVar2, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0188  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(android.graphics.Canvas r22, sr0.z2 r23, pq0.b r24, boolean r25) {
        /*
            Method dump skipped, instructions count: 534
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sr0.o.f(android.graphics.Canvas, sr0.z2, pq0.b, boolean):void");
    }
}
