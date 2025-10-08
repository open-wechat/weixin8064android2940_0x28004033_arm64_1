package ii3;

import android.app.Activity;
import java.util.LinkedList;

/* loaded from: classes12.dex */
public final class m0 implements r0 {

    /* renamed from: a */
    public final /* synthetic */ n0 f270381a;

    public m0(n0 n0Var) {
        this.f270381a = n0Var;
    }

    @Override // ii3.r0
    public void a(LinkedList bgmList, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(bgmList, "bgmList");
        n0 n0Var = this.f270381a;
        n0Var.f270340x = false;
        r0 r0Var = n0Var.F;
        if (r0Var != null) {
            r0Var.a(bgmList, z16, z17);
        }
    }

    @Override // ii3.r0
    public Activity getActivity() {
        r0 r0Var = this.f270381a.F;
        if (r0Var != null) {
            return r0Var.getActivity();
        }
        return null;
    }
}
