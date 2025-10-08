package hg5;

import android.text.TextUtils;
import gg5.m0;
import gg5.o0;

/* loaded from: classes6.dex */
public class a extends m0 {

    /* renamed from: e, reason: collision with root package name */
    public final String f261517e;

    public a(String str) {
        this.f261517e = str;
        this.f247003a = str + "Scheduler";
    }

    @Override // gg5.m0
    public String j(boolean z16) {
        if (z16) {
            String strG = com.tencent.xweb.c.z().g("UPDATE_FORWARD_SPEED_CONFIG", "tools");
            return TextUtils.isEmpty(strG) ? com.tencent.xweb.b.m().g("UPDATE_FORWARD_SPEED_CONFIG", "tools") : strG;
        }
        String strG2 = com.tencent.xweb.c.z().g("UPDATE_SPEED_CONFIG", "tools");
        return TextUtils.isEmpty(strG2) ? com.tencent.xweb.b.m().g("UPDATE_SPEED_CONFIG", "tools") : strG2;
    }

    @Override // gg5.m0
    public String k() {
        String strG = com.tencent.xweb.c.z().g("UPDATE_SCHEDULE_TIME_RANGE_BIND", "tools");
        return TextUtils.isEmpty(strG) ? super.k() : strG;
    }

    @Override // gg5.m0
    public String m() {
        return com.tencent.xweb.c.z().g("FREE_FETCH_CONFIG_TIME_ZONE", "tools");
    }

    @Override // gg5.m0
    public int n() {
        return 15;
    }

    @Override // gg5.m0
    public String p() {
        return this.f261517e;
    }

    @Override // gg5.m0
    public boolean z(o0 o0Var, o0 o0Var2) {
        if (o0Var.f247045l == o0Var2.f247045l && A(o0Var.f247046m.f247029w, o0Var2.f247046m.f247029w)) {
            return super.z(o0Var, o0Var2);
        }
        return false;
    }
}
