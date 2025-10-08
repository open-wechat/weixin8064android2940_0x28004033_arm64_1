package di1;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarViewV4;
import f74.k8;
import f74.u7;
import gf5.f20;
import gf5.fz;
import gf5.h20;
import gf5.vw;
import gf5.zw;
import java.util.LinkedList;
import tw4.t4;
import urgen.ur_0025.UR_5379;
import urgen.ur_0025.UR_BC1F;
import vj.h9;
import vj.i9;

/* loaded from: classes9.dex */
public final class w0 implements t4 {

    /* renamed from: d */
    public final /* synthetic */ AudioPanelTaskBarViewV4 f211687d;

    /* renamed from: e */
    public final /* synthetic */ boolean f211688e;

    public w0(AudioPanelTaskBarViewV4 audioPanelTaskBarViewV4, boolean z16) {
        this.f211687d = audioPanelTaskBarViewV4;
        this.f211688e = z16;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        AudioPanelTaskBarViewV4 audioPanelTaskBarViewV4 = this.f211687d;
        if (itemId == 0) {
            AudioPanelTaskBarViewV4.q(audioPanelTaskBarViewV4);
        }
        if (1 == menuItem.getItemId()) {
            b94.c cVarA = b94.e.f13456d.a();
            if (cVarA != null) {
                ((b94.e) cVarA).g0("clicfg_ting_radio_audio_square_one_channel", this.f211688e ? "0" : "1");
            }
            AudioPanelTaskBarViewV4.q(audioPanelTaskBarViewV4);
            int i17 = b94.s.f13496d;
            b94.q qVar = (b94.q) UR_BC1F.UR_1332();
            if (qVar != null) {
                UR_BC1F.UR_4456(((b94.s) qVar).getCppPointer(), true);
            }
        }
        if (2 == menuItem.getItemId()) {
            AudioPanelTaskBarViewV4.s();
            b94.c cVarA2 = b94.e.f13456d.a();
            if (cVarA2 != null) {
                ((b94.e) cVarA2).g0("clicfg_ting_radio_audio_topline_title", "2");
            }
            AudioPanelTaskBarViewV4.q(audioPanelTaskBarViewV4);
        }
        if (3 == menuItem.getItemId()) {
            AudioPanelTaskBarViewV4.s();
            b94.c cVarA3 = b94.e.f13456d.a();
            if (cVarA3 != null) {
                ((b94.e) cVarA3).g0("clicfg_ting_radio_audio_topline_title", "1");
            }
            AudioPanelTaskBarViewV4.q(audioPanelTaskBarViewV4);
        }
        if (4 == menuItem.getItemId()) {
            AudioPanelTaskBarViewV4.s();
            b94.c cVarA4 = b94.e.f13456d.a();
            if (cVarA4 != null) {
                ((b94.e) cVarA4).g0("clicfg_ting_radio_audio_topline_title", "3");
            }
            AudioPanelTaskBarViewV4.q(audioPanelTaskBarViewV4);
        }
        if (5 == menuItem.getItemId()) {
            AudioPanelTaskBarViewV4.r();
            b94.c cVarA5 = b94.e.f13456d.a();
            if (cVarA5 != null) {
                ((b94.e) cVarA5).g0("clicfg_ting_radio_square_sleep", "1");
            }
            AudioPanelTaskBarViewV4.q(audioPanelTaskBarViewV4);
        }
        if (6 == menuItem.getItemId()) {
            AudioPanelTaskBarViewV4.r();
            b94.c cVarA6 = b94.e.f13456d.a();
            if (cVarA6 != null) {
                ((b94.e) cVarA6).g0("clicfg_ting_radio_square_sleep", "2");
            }
            AudioPanelTaskBarViewV4.q(audioPanelTaskBarViewV4);
        }
        if (7 == menuItem.getItemId()) {
            AudioPanelTaskBarViewV4.r();
            b94.c cVarA7 = b94.e.f13456d.a();
            if (cVarA7 != null) {
                ((b94.e) cVarA7).g0("clicfg_ting_radio_square_sleep", "3");
            }
            AudioPanelTaskBarViewV4.q(audioPanelTaskBarViewV4);
        }
        if (8 == menuItem.getItemId()) {
            b94.c cVarA8 = b94.e.f13456d.a();
            if (cVarA8 != null) {
                ((b94.e) cVarA8).g0("clicfg_ting_radio_audio_square", "0");
            }
            AudioPanelTaskBarViewV4.q(audioPanelTaskBarViewV4);
        }
        if (9 == menuItem.getItemId()) {
            b94.c cVarA9 = b94.e.f13456d.a();
            if (cVarA9 != null) {
                UR_5379.UR_AB2E(((b94.e) cVarA9).getCppPointer());
            }
            AudioPanelTaskBarViewV4.q(audioPanelTaskBarViewV4);
        }
        if (10 == menuItem.getItemId()) {
            h20 h20Var = new h20();
            f20 f20Var = new f20();
            vw vwVar = new vw();
            LinkedList linkedList = vwVar.f245620g;
            zw zwVar = new zw();
            fz fzVar = new fz();
            fzVar.s("http://wx.qlogo.cn/finderhead/OwqIpF0eSc5X1ibkMZg1Z4qg4vZVkRN3cZXRwCcKUI7I/0");
            fzVar.z("Finder\u5f3a\u63d2\u6d4b\u8bd5");
            zwVar.f246789f = fzVar;
            zwVar.f246792i[3] = true;
            linkedList.add(zwVar);
            f20Var.f239813m = vwVar;
            f20Var.f239815o[8] = true;
            h20Var.f240512e = f20Var;
            h20Var.f240517m[2] = true;
            h9 h9VarKa = ((k8) ((i9) bv4.n0.c(i9.class))).Ka();
            Context context = audioPanelTaskBarViewV4.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            byte[] byteArray = h20Var.toByteArray();
            kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
            ((u7) h9VarKa).x(context, byteArray, null, null);
        }
        if (11 == menuItem.getItemId()) {
            bv4.m mVarC = bv4.n0.c(o00.e.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            Context context2 = audioPanelTaskBarViewV4.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            o00.e.jf((o00.e) mVarC, context2, null, null, 6, null);
        }
        if (12 == menuItem.getItemId()) {
            ((mp2.g) ((o00.e) bv4.n0.c(o00.e.class))).ma();
        }
    }
}
