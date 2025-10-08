package gb2;

import android.graphics.Color;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import tw4.g4;
import tw4.h4;
import tw4.o4;
import wq4.th1;
import x52.nl;

/* loaded from: classes3.dex */
public final class g implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f237096d;

    public g(m mVar) {
        this.f237096d = mVar;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        th1 th1Var;
        g4Var.clear();
        m mVar = this.f237096d;
        if (mVar.A()) {
            ((h4) g4Var.i(2, mVar.getContext().getResources().getString(R.string.dxz), Color.parseColor("#B4B4B4"), R.raw.icons_outlined_mic_on, Color.parseColor("#B4B4B4"))).f367662r = true;
        } else if (mVar.f237102i.Y().C()) {
            g4Var.h(2, mVar.getContext().getResources().getString(R.string.dwx), oj.C() ? R.raw.icons_outlined_microphone_mute_on_dark : R.raw.icons_outlined_microphone_mute_on_light, 0);
        } else {
            g4Var.g(2, mVar.getContext().getResources().getString(R.string.dxy), R.raw.icons_outlined_mic_off);
        }
        if (mVar.y()) {
            if (mVar.f237104n == 1) {
                xd2.p bindLinkMicUser = mVar.getBindLinkMicUser();
                if (!((bindLinkMicUser == null || (th1Var = bindLinkMicUser.f422736r) == null || !xd2.o.a(th1Var)) ? false : true)) {
                    g4Var.g(7, mVar.getContext().getResources().getString(R.string.dyc), R.raw.icons_outlined_video_call);
                }
            } else {
                g4Var.g(6, mVar.getContext().getResources().getString(R.string.dya), R.raw.icons_outlined_call);
            }
        }
        if (mVar.B()) {
            g4Var.g(3, mVar.getContext().getResources().getString(R.string.f47507do1), R.raw.icons_outlined_camera_switch);
            if (((Number) ((o32.g) ((oh5.n) nl.K).getValue()).p()).intValue() == 1) {
                g4Var.g(5, mVar.getContext().getResources().getString(R.string.dun), R.raw.icons_outlined_screen_effect_regular);
            }
        }
        g4Var.g(4, mVar.getContext().getResources().getString(R.string.f47498dn1), R.raw.finder_live_unmic);
    }
}
