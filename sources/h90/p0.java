package h90;

import android.app.Activity;
import android.media.AudioManager;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.MuteModePlayChangeEvent;
import com.tencent.mm.feature.setting.MuteModeService$VolumeBroadcastReceiver;
import com.tencent.mm.plugin.setting.model.ShowMuteModeToastEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes9.dex */
public final class p0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MuteModeService$VolumeBroadcastReceiver f260095d;

    public p0(MuteModeService$VolumeBroadcastReceiver muteModeService$VolumeBroadcastReceiver) {
        this.f260095d = muteModeService$VolumeBroadcastReceiver;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Activity activity;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/setting/MuteModeService$VolumeBroadcastReceiver$initPushBanner$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Activity activity2 = null;
        m2.j("MuteModeService", "open Temporary Play!!", null);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("care_mode_temp_voice_hint_play", "view_clk", new HashMap(), 29254);
        js4.d.m(true);
        a55.n nVar = this.f260095d.f63857a;
        if (nVar != null) {
            nVar.a(false);
        }
        ((t0) ((i90.q0) bv4.n0.c(i90.q0.class))).da(false);
        t0 t0Var = (t0) ((i90.q0) bv4.n0.c(i90.q0.class));
        if (t0Var.f260103e == null) {
            t0Var.f260103e = (AudioManager) a3.f181960a.getSystemService("audio");
        }
        if (t0Var.f260103e != null) {
            sn.a.c(t0Var.f260103e, 3, (int) (r3.getStreamMaxVolume(3) * 0.2d), 1);
        }
        ((t0) ((i90.q0) bv4.n0.c(i90.q0.class))).getClass();
        MuteModePlayChangeEvent muteModePlayChangeEvent = new MuteModePlayChangeEvent();
        muteModePlayChangeEvent.f51859g.f213420a = true;
        muteModePlayChangeEvent.e();
        WeakReference weakReferenceK = com.tencent.mm.app.x.k();
        if (weakReferenceK == null || (activity = (Activity) weakReferenceK.get()) == null) {
            WeakReference weakReferenceJ = com.tencent.mm.app.x.INSTANCE.j();
            if (weakReferenceJ != null) {
                activity2 = (Activity) weakReferenceJ.get();
            }
        } else {
            activity2 = activity;
        }
        if (activity2 != null) {
            int i16 = c4.f198366n;
            b4 b4Var = new b4(activity2);
            b4Var.f198353c = a3.f181960a.getString(R.string.f48425lx2);
            b4Var.b(R.raw.check_mark_regular);
            b4Var.c();
        } else {
            ((yr.e) bv4.n0.c(yr.e.class)).C6(new ShowMuteModeToastEvent(2));
        }
        ie0.a.h(this, "com/tencent/mm/feature/setting/MuteModeService$VolumeBroadcastReceiver$initPushBanner$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
