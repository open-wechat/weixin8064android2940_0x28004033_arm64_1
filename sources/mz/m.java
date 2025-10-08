package mz;

import android.text.TextUtils;
import bv4.w;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import rg0.j1;

@cv4.b
/* loaded from: classes3.dex */
public class m extends w implements nz.r, nz.q {
    public String aa() {
        return ex1.a.f224471n;
    }

    public void da(String str) {
        try {
            if (j1.a() && !TextUtils.isEmpty(str)) {
                m2.j("HABBYGE-MALI.HellhoundUtil", "setFinderContextId USERINFO_FINDER_CONTEXT_ID_STRING:" + str, null);
                j1.u().d().x(y2.USERINFO_FINDER_CONTEXT_ID_STRING, str);
            }
        } catch (Exception unused) {
        }
    }

    public void fa(String str) {
        try {
            if (j1.a() && !TextUtils.isEmpty(str)) {
                j1.u().d().x(y2.USERINFO_FINDER_ALL_CLICK_TAB_CONTEXT_ID_STRING, str);
            }
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.HellhoundUtil", e16, "setFinderCurTabContextId crash: %s", e16.getMessage());
        }
    }
}
