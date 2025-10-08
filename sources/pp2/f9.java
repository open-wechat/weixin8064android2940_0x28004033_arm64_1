package pp2;

import android.app.Activity;
import com.tencent.mm.autogen.events.RedDotExposureEventEvent;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.HashMap;
import java.util.List;
import wq4.pk2;

/* loaded from: classes9.dex */
public interface f9 {
    static /* synthetic */ HashMap v(f9 f9Var, String str, List list, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: collectFindTabRedDot");
        }
        if ((i16 & 2) != 0) {
            list = null;
        }
        return f9Var.d(str, list);
    }

    void B0(boolean z16, com.tencent.mm.plugin.finder.extension.reddot.l2 l2Var);

    void K0(Activity activity);

    void M0(RedDotExposureEventEvent redDotExposureEventEvent);

    void W();

    void Z();

    HashMap d(String str, List list);

    a9 e0();

    void j();

    void k0();

    void n(int i16, boolean z16);

    void n0();

    void prepare();

    void q(pk2 pk2Var);

    void q0();

    void t(com.tencent.mm.plugin.finder.extension.reddot.i2 i2Var);

    void u(com.tencent.mm.plugin.finder.extension.reddot.i2 i2Var, com.tencent.mm.ui.base.preference.h0 h0Var);

    void w(com.tencent.mm.ui.base.preference.r rVar, Preference preference, com.tencent.mm.ui.base.preference.n0 n0Var);
}
