package ii3;

import android.app.Activity;
import java.util.LinkedList;

/* loaded from: classes12.dex */
public final class c0 implements r0 {

    /* renamed from: a */
    public final /* synthetic */ d0 f270309a;

    public c0(d0 d0Var) {
        this.f270309a = d0Var;
    }

    @Override // ii3.r0
    public void a(LinkedList bgmList, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(bgmList, "bgmList");
        d0 d0Var = this.f270309a;
        d0Var.f270340x = false;
        r0 r0Var = d0Var.A;
        if (r0Var != null) {
            r0Var.a(bgmList, z16, z17);
        }
    }

    @Override // ii3.r0
    public Activity getActivity() {
        r0 r0Var = this.f270309a.A;
        if (r0Var != null) {
            return r0Var.getActivity();
        }
        return null;
    }
}
