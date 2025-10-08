package rv2;

import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes9.dex */
public class x2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d3 f350019d;

    public x2(d3 d3Var) {
        this.f350019d = d3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        d3 d3Var = this.f350019d;
        if (d3Var.f349797j) {
            return;
        }
        int i16 = d3Var.f349795h + 1;
        d3Var.f349795h = i16;
        if (i16 <= d3.f349787p) {
            ((HashSet) d3Var.f349792e).clear();
            d3Var.f349792e.addAll(d3Var.f349794g);
            ((HashSet) d3Var.f349794g).clear();
            d3Var.e();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameUploadMediaEngine", "retry count bigger than 5", null);
        HashSet hashSet = (HashSet) d3Var.f349794g;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            w wVarAa = ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).aa();
            wVarAa.getClass();
            String str2 = String.format("update %s set %s=%d where %s=\"%s\"", "GameHaowanMedia", "uploadState", 1, gl.d4.COL_LOCALID, str);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameHaowanPublishStorage", "updateUploadSuccess, sql: " + str2, null);
            wVarAa.execSQL("GameHaowanMedia", str2);
        }
        hashSet.clear();
        c3 c3Var = d3Var.f349791d;
        if (c3Var != null) {
            ((y) c3Var).a(false);
        }
    }
}
