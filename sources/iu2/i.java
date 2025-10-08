package iu2;

import bv4.n0;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.pluginsdk.ui.p1;
import com.tencent.mm.pluginsdk.ui.s1;
import com.tencent.mm.pluginsdk.ui.u;
import rt.z;

/* loaded from: classes9.dex */
public class i implements s1 {

    /* renamed from: d, reason: collision with root package name */
    public ju2.g f272540d;

    @Override // com.tencent.mm.pluginsdk.ui.s1
    public p1 get(String str) {
        if (!str.endsWith("@gamelifechatroom")) {
            return null;
        }
        if (this.f272540d == null) {
            ((w) ((z) n0.c(z.class))).getClass();
            p1 p1VarC = u.c();
            if (p1VarC instanceof com.tencent.mm.pluginsdk.ui.w) {
                this.f272540d = new ju2.g(((com.tencent.mm.pluginsdk.ui.w) p1VarC).f181570d);
            }
        }
        return this.f272540d;
    }
}
