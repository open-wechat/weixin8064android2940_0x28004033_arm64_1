package vj1;

import bv4.n0;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.pluginsdk.ui.p1;
import com.tencent.mm.pluginsdk.ui.s1;
import com.tencent.mm.pluginsdk.ui.u;
import rt.z;
import wk5.i0;

/* loaded from: classes9.dex */
public final class h implements s1 {

    /* renamed from: d, reason: collision with root package name */
    public g f383373d;

    @Override // com.tencent.mm.pluginsdk.ui.s1
    public p1 get(String str) {
        boolean z16 = false;
        if (str != null && i0.l(str, "@bizfansmsg", false)) {
            z16 = true;
        }
        if (!z16) {
            return null;
        }
        if (this.f383373d == null) {
            ((w) ((z) n0.c(z.class))).getClass();
            p1 p1VarC = u.c();
            if (p1VarC instanceof com.tencent.mm.pluginsdk.ui.w) {
                this.f383373d = new g(p1VarC);
            }
        }
        return this.f383373d;
    }
}
