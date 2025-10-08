package di1;

import android.view.MenuItem;
import b94.l3;
import b94.n3;
import com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarBaseView;
import com.tencent.mm.sdk.platformtools.r4;
import f74.k8;
import f74.w7;
import tw4.t4;
import urgen.ur_0025.UR_5769;
import vj.i9;

/* loaded from: classes9.dex */
public final class j implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AudioPanelTaskBarBaseView f211651d;

    public j(AudioPanelTaskBarBaseView audioPanelTaskBarBaseView) {
        this.f211651d = audioPanelTaskBarBaseView;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 0) {
            l3 l3VarIa = ((k8) ((i9) bv4.n0.c(i9.class))).Ia();
            if (l3VarIa != null) {
                UR_5769.UR_1818(((n3) l3VarIa).getCppPointer());
            }
            x74.l.f421335e = null;
            AudioPanelTaskBarBaseView audioPanelTaskBarBaseView = this.f211651d;
            audioPanelTaskBarBaseView.f87572d = true;
            bi1.s0 s0Var = bi1.s0.f16295a;
            bi1.s0.f16297c = true;
            r4 r4Var = bi1.s0.f16296b;
            if (r4Var != null) {
                r4Var.putBoolean("key_clear_data_flag", true);
            }
            wt.a0.r0(bi1.a.f16232b, 0, null, 3, null);
            audioPanelTaskBarBaseView.a();
            ((k8) ((i9) bv4.n0.c(i9.class))).getClass();
            ah0.v.V(w7.f227080d);
            AudioPanelTaskBarBaseView.f87571o.a(i.f211648d);
        }
    }
}
