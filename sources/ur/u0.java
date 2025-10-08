package ur;

import com.tencent.mm.R;
import com.tencent.mm.ui.LauncherUI;
import com.tencent.mm.ui.v1;
import vr.a2;

@cv4.b
/* loaded from: classes9.dex */
public final class u0 extends bv4.w implements a2 {

    /* renamed from: d, reason: collision with root package name */
    public final String f375230d = "LauncherUIFeatureService";

    /* renamed from: e, reason: collision with root package name */
    public int f375231e;

    public final int aa() {
        LauncherUI launcherUI = LauncherUI.getInstance();
        Object objFindViewById = launcherUI != null ? launcherUI.findViewById(R.id.huj) : null;
        v1 v1Var = objFindViewById instanceof v1 ? (v1) objFindViewById : null;
        if (v1Var == null) {
            return 0;
        }
        if (v1Var.getFriendTabUnread() > 0) {
            return 2;
        }
        return v1Var.getShowFriendPoint() ? 1 : 0;
    }
}
