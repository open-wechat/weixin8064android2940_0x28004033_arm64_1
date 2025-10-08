package ii3;

import android.app.Activity;
import java.util.LinkedList;

/* loaded from: classes12.dex */
public final class i0 implements r0 {

    /* renamed from: a */
    public final /* synthetic */ j0 f270366a;

    public i0(j0 j0Var) {
        this.f270366a = j0Var;
    }

    @Override // ii3.r0
    public void a(LinkedList bgmList, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(bgmList, "bgmList");
        j0 j0Var = this.f270366a;
        j0Var.f270340x = false;
        r0 r0Var = j0Var.f270374z;
        if (r0Var != null) {
            r0Var.a(bgmList, z16, z17);
        }
    }

    @Override // ii3.r0
    public Activity getActivity() {
        r0 r0Var = this.f270366a.f270374z;
        if (r0Var != null) {
            return r0Var.getActivity();
        }
        return null;
    }
}
