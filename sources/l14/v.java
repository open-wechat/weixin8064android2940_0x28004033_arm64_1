package l14;

import android.app.Activity;
import android.content.Context;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sport.model.b0;
import com.tencent.mm.plugin.sport.model.c0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.dialog.v3;
import nt0.w1;
import tw4.d5;

/* loaded from: classes10.dex */
public class v implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Activity f295134d;

    /* renamed from: e */
    public final /* synthetic */ String f295135e;

    public v(w wVar, Activity activity, String str) {
        this.f295134d = activity;
        this.f295135e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        d5 d5Var = c0.f161885a;
        if ((d5Var == null || !d5Var.isShowing()) && com.tencent.mm.plugin.sport.model.z.f161938a.a("KEY_SHOW_NOT_SUPPORT_DEVICE_STEP_TIPS", 1L) != 0 && w1.s().equals(this.f295135e)) {
            m14.e eVar = (m14.e) n0.c(m14.e.class);
            Context context = a3.f181960a;
            ((w) eVar).getClass();
            if (c0.a(context)) {
                return;
            }
            Activity activity = this.f295134d;
            c0.f161885a = v3.a(activity, 1, R.raw.icons_filled_info, activity.getResources().getColor(R.color.ac), a3.f181960a.getString(R.string.jji), R.raw.icons_outlined_close, null, null, new b0());
        }
    }
}
