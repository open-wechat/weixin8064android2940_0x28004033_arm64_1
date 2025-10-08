package g02;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.List;
import vz1.g4;
import vz1.y1;

/* loaded from: classes13.dex */
public class l0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f234631d;

    public l0(o0 o0Var) {
        this.f234631d = o0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        List<y1> listR2 = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Sa().R2();
        if (listR2 == null) {
            return;
        }
        m2.j("MicroMsg.Fav.FavEditService", "infos size %d", Integer.valueOf(listR2.size()));
        for (y1 y1Var : listR2) {
            String strB = o0.b(y1Var.field_localId, y1Var.field_type);
            o0 o0Var = this.f234631d;
            n0 n0Var = (n0) ((HashMap) o0Var.f234650d).get(strB);
            if (n0Var == null) {
                m2.j("MicroMsg.Fav.FavEditService", "not match key %s", strB);
                n0 n0Var2 = new n0(null);
                n0Var2.f234641a = y1Var;
                n0Var2.f234644d = 3;
                n0Var2.f234643c = SystemClock.elapsedRealtime();
                ((HashMap) o0Var.f234650d).put(strB, n0Var2);
                o0.a(o0Var, n0Var2, true);
            } else {
                m2.j("MicroMsg.Fav.FavEditService", "match key %s, check start", strB);
                o0.a(o0Var, n0Var, false);
            }
        }
    }

    public String toString() {
        return super.toString() + "|run";
    }
}
