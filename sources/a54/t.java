package a54;

import bv4.n0;
import com.tencent.mm.pluginsdk.ui.p1;
import com.tencent.mm.pluginsdk.ui.s1;
import com.tencent.mm.storage.z2;

/* loaded from: classes9.dex */
public class t implements s1 {

    /* renamed from: d, reason: collision with root package name */
    public final String[] f1289d;

    /* renamed from: e, reason: collision with root package name */
    public s f1290e;

    public t() {
        String str = z2.f184811a;
        this.f1289d = new String[]{"@status"};
    }

    @Override // com.tencent.mm.pluginsdk.ui.s1
    public p1 get(String str) {
        for (String str2 : this.f1289d) {
            if (str.endsWith(str2)) {
                if (this.f1290e == null) {
                    ((com.tencent.mm.feature.avatar.w) ((rt.z) n0.c(rt.z.class))).getClass();
                    p1 p1VarC = com.tencent.mm.pluginsdk.ui.u.c();
                    if (p1VarC instanceof com.tencent.mm.pluginsdk.ui.w) {
                        this.f1290e = new s(p1VarC);
                    }
                }
                return this.f1290e;
            }
        }
        return null;
    }
}
