package av;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import com.tencent.mm.plugin.brandservice.ui.profile.BizContactInfoDialogFragment;
import vj.w6;
import yt.a3;

@cv4.b
/* loaded from: classes7.dex */
public class o extends bv4.w implements a3 {
    public DialogFragment aa(Context activityContext, Intent intent, w65.d dVar, int i16) {
        int i17 = BizContactInfoDialogFragment.f88630r;
        kotlin.jvm.internal.o.g(activityContext, "activityContext");
        kotlin.jvm.internal.o.g(intent, "intent");
        Bundle bundle = new Bundle();
        BizContactInfoDialogFragment bizContactInfoDialogFragment = new BizContactInfoDialogFragment(activityContext, intent);
        bizContactInfoDialogFragment.setArguments(bundle);
        bizContactInfoDialogFragment.f88639o = dVar;
        bizContactInfoDialogFragment.f88640p = i16;
        return bizContactInfoDialogFragment;
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        super.onCreate(context);
        rg0.j1.q(sj1.u.class, new rj1.f0());
        rg0.j1.q(sj1.f0.class, new rj1.c1());
        rg0.j1.q(sj1.y.class, new vk1.m());
        if (!com.tencent.mm.sdk.platformtools.a3.q()) {
            rg0.j1.q(w6.class, new nt0.b1());
            return;
        }
        ll1.c cVar = ll1.c.f298678a;
        ih4.z.f270133d.add(new ll1.a());
        rg0.j1.q(w6.class, nt0.a1.f314078d);
    }
}
