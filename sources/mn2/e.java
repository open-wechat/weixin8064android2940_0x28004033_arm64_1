package mn2;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.g0;
import oh5.f0;
import ph5.h0;

/* loaded from: classes10.dex */
public final /* synthetic */ class e extends kotlin.jvm.internal.m implements di5.p {
    public e(Object obj) {
        super(2, obj, j.class, "onFrameGenerated", "onFrameGenerated(Landroid/graphics/Bitmap;J)V", 0);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        Bitmap p06 = (Bitmap) obj;
        long jLongValue = ((Number) obj2).longValue();
        kotlin.jvm.internal.o.g(p06, "p0");
        j jVar = (j) this.receiver;
        m2.j(jVar.f305969c, "onFrameGenerated, " + p06 + ", " + jLongValue, null);
        g0 g0Var = new g0();
        g0Var.f292780d = -1L;
        synchronized (jVar.f305971e) {
            h0.A(jVar.f305971e, new i(jLongValue, g0Var, p06, jVar));
        }
        m2.j(jVar.f305969c, "get " + jVar.hashCode() + ": " + g0Var.f292780d + '\uff0c' + jLongValue, null);
        jVar.f305972f = false;
        jVar.c();
        if (g0Var.f292780d >= 0) {
            j.f305966j.put(jVar.f305968b + '-' + g0Var.f292780d, p06);
        }
        return f0.f319900a;
    }
}
