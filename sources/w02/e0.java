package w02;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import vz1.s3;
import wq4.il0;
import wq4.vl0;
import wq4.zk0;

/* loaded from: classes7.dex */
public class e0 extends c {
    @Override // w02.c
    public Integer c(zk0 zk0Var) {
        return Integer.valueOf(R.raw.fav_type_note);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x02ea A[PHI: r14
  0x02ea: PHI (r14v14 int) = (r14v13 int), (r14v15 int) binds: [B:104:0x02e8, B:96:0x02d1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02d7  */
    @Override // w02.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View d(android.view.View r51, android.view.ViewGroup r52, final vz1.d2 r53) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 3207
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: w02.e0.d(android.view.View, android.view.ViewGroup, vz1.d2):android.view.View");
    }

    @Override // w02.c
    public void e(View view, vl0 vl0Var) {
        d0 d0Var = (d0) view.getTag();
        Context context = view.getContext();
        ((b12.i) ((s3) bv4.n0.c(s3.class))).aa(context, d0Var.f388165a, vl0Var);
    }

    public final String l(il0 il0Var) {
        if (il0Var != null) {
            return il0Var.f401695o;
        }
        m2.j("MicroMsg.Fav.FavNoteListItem", "getPoiname but locItem is null", null);
        return "";
    }
}
