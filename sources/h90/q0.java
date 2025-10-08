package h90;

import android.app.Activity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.setting.model.ShowMuteModeToastEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* loaded from: classes8.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final q0 f260097d = new q0();

    public q0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Activity activity;
        WeakReference weakReferenceK = com.tencent.mm.app.x.k();
        if (weakReferenceK == null || (activity = (Activity) weakReferenceK.get()) == null) {
            WeakReference weakReferenceJ = com.tencent.mm.app.x.INSTANCE.j();
            activity = weakReferenceJ != null ? (Activity) weakReferenceJ.get() : null;
        }
        if (activity != null) {
            int i16 = c4.f198366n;
            b4 b4Var = new b4(activity);
            b4Var.f198353c = a3.f181960a.getString(R.string.lxa);
            b4Var.b(R.raw.icons_outlined_volume_mute);
            b4Var.c();
        } else {
            ((yr.e) bv4.n0.c(yr.e.class)).C6(new ShowMuteModeToastEvent(1));
        }
        HashMap map = new HashMap();
        map.put("care_mode_recover_quite_state_source", 2);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("care_mode_recover_quite_state", map, 29254);
        return oh5.f0.f319900a;
    }
}
