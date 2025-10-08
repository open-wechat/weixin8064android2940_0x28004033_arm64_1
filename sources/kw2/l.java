package kw2;

import bv4.n0;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.pluginsdk.ui.p1;
import com.tencent.mm.pluginsdk.ui.s1;
import com.tencent.mm.pluginsdk.ui.u;
import rt.z;

/* loaded from: classes9.dex */
public class l implements s1 {

    /* renamed from: d, reason: collision with root package name */
    public final String[] f294380d = {"@gamelife", "@gamelifesess"};

    /* renamed from: e, reason: collision with root package name */
    public k f294381e;

    @Override // com.tencent.mm.pluginsdk.ui.s1
    public p1 get(String str) {
        for (String str2 : this.f294380d) {
            if (str.endsWith(str2)) {
                if (this.f294381e == null) {
                    ((w) ((z) n0.c(z.class))).getClass();
                    p1 p1VarC = u.c();
                    if (p1VarC instanceof com.tencent.mm.pluginsdk.ui.w) {
                        this.f294381e = new k(p1VarC);
                    }
                }
                return this.f294381e;
            }
        }
        return null;
    }
}
