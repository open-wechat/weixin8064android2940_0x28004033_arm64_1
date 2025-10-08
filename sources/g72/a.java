package g72;

import android.view.ViewGroup;
import android.widget.SeekBar;
import bv4.n0;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.widget.d0;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.x0;
import md2.k4;
import org.json.JSONObject;
import pp2.qa;
import yc2.h0;
import yc2.i4;
import yc2.p0;
import yc2.q3;

/* loaded from: classes9.dex */
public final class a extends d72.b {

    /* renamed from: m */
    public w f236539m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    public final void N3(int i16, int i17) {
        bv4.m mVarC = n0.c(p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        p0 p0Var = (p0) mVarC;
        q3 q3Var = q3.E2;
        lf0.g gVar = new lf0.g();
        gVar.o("type", i16);
        gVar.o("pos", i17);
        p0.Ma(p0Var, q3Var, gVar.toString(), 0L, null, null, null, null, null, 252, null);
    }

    public final void O3(int i16) {
        w wVar = this.f236539m;
        if (wVar != null) {
            d0.J(wVar, null, false, 0, 7, null);
            tb2.e eVar = wVar.H;
            wVar.U = ((Number) ((g3) ((ae2.e) eVar.a(ae2.e.class)).f2601i).getValue()).intValue();
            wVar.S();
            MMSwitchBtn mMSwitchBtn = wVar.W;
            if (mMSwitchBtn == null) {
                kotlin.jvm.internal.o.o("originSwitch");
                throw null;
            }
            mMSwitchBtn.setCheck(((Boolean) ((g3) ((ae2.e) eVar.a(ae2.e.class)).f2598f).getValue()).booleanValue());
            mMSwitchBtn.setSwitchListener(new t(wVar));
            MMSwitchBtn mMSwitchBtn2 = wVar.Y;
            if (mMSwitchBtn2 == null) {
                kotlin.jvm.internal.o.o("intonationScoreSwitch");
                throw null;
            }
            mMSwitchBtn2.setCheck(((Boolean) ((g3) ((ae2.e) eVar.a(ae2.e.class)).f2602m).getValue()).booleanValue());
            mMSwitchBtn2.setSwitchListener(new u(wVar));
            MMSwitchBtn mMSwitchBtn3 = wVar.X;
            if (mMSwitchBtn3 == null) {
                kotlin.jvm.internal.o.o("earSwitch");
                throw null;
            }
            mMSwitchBtn3.setCheck(((Boolean) ((g3) ((ae2.e) eVar.a(ae2.e.class)).f2603n).getValue()).booleanValue());
            mMSwitchBtn3.setSwitchListener(new v(wVar));
            if (!(((Number) ((g3) ((ae2.e) eVar.a(ae2.e.class)).f2606q).getValue()).intValue() == 2)) {
                mMSwitchBtn3.setCheck(false);
                ((g3) ((ae2.e) eVar.a(ae2.e.class)).f2603n).i(Boolean.FALSE);
            }
            SeekBar seekBar = wVar.Z;
            if (seekBar == null) {
                kotlin.jvm.internal.o.o("voiceVolume");
                throw null;
            }
            seekBar.setProgress(((Number) ((g3) ((ae2.e) eVar.a(ae2.e.class)).f2599g).getValue()).intValue());
            SeekBar seekBar2 = wVar.f236576p0;
            if (seekBar2 == null) {
                kotlin.jvm.internal.o.o("accompanyVolume");
                throw null;
            }
            seekBar2.setProgress(((Number) ((g3) ((ae2.e) eVar.a(ae2.e.class)).f2600h).getValue()).intValue());
            for (b bVar : wVar.R()) {
                bVar.f236541b = bVar.f236540a.f2656d == ((ae2.k) ((g3) ((ae2.e) eVar.a(ae2.e.class)).f2605p).getValue()).f2656d;
            }
            ((l) ((oh5.n) wVar.N).getValue()).notifyDataSetChanged();
            MMSwitchBtn mMSwitchBtn4 = wVar.W;
            if (mMSwitchBtn4 == null) {
                kotlin.jvm.internal.o.o("originSwitch");
                throw null;
            }
            mMSwitchBtn4.setEnabled(true);
            MMSwitchBtn mMSwitchBtn5 = wVar.Y;
            if (mMSwitchBtn5 == null) {
                kotlin.jvm.internal.o.o("intonationScoreSwitch");
                throw null;
            }
            mMSwitchBtn5.setEnabled(true);
            ae2.q qVar = ((ae2.g) eVar.a(ae2.g.class)).f2614o;
            if (qVar != null) {
                if (!qVar.f2678b.f2668c) {
                    MMSwitchBtn mMSwitchBtn6 = wVar.Y;
                    if (mMSwitchBtn6 == null) {
                        kotlin.jvm.internal.o.o("intonationScoreSwitch");
                        throw null;
                    }
                    mMSwitchBtn6.setEnabled(false);
                }
                if (!qVar.f2679c.f2671a) {
                    MMSwitchBtn mMSwitchBtn7 = wVar.W;
                    if (mMSwitchBtn7 == null) {
                        kotlin.jvm.internal.o.o("originSwitch");
                        throw null;
                    }
                    mMSwitchBtn7.setEnabled(false);
                }
            }
            MMSwitchBtn mMSwitchBtn8 = wVar.X;
            if (mMSwitchBtn8 == null) {
                kotlin.jvm.internal.o.o("earSwitch");
                throw null;
            }
            mMSwitchBtn8.setEnabled(((Number) ((g3) ((ae2.e) eVar.a(ae2.e.class)).f2606q).getValue()).intValue() == 2);
            x0 x0Var = wVar.E;
            if (x0Var != null) {
                kotlinx.coroutines.l.d(x0Var, null, null, new f(wVar, null), 3, null);
            }
            int iC3 = ((ae2.j) eVar.a(ae2.j.class)).C3();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", 1);
            jSONObject.put("sdk_type", iC3);
            if (k4.f304092a.B1()) {
                bv4.m mVarC = n0.c(h0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                qa.L6((qa) mVarC, i4.U1, jSONObject.toString(), null, 4, null);
            } else {
                if (i16 != -1) {
                    jSONObject.put(oa.b.SOURCE, i16);
                }
                bv4.m mVarC2 = n0.c(p0.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                p0.Ma((p0) mVarC2, q3.f434362l2, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
            }
            wVar.L = i16;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        this.f236539m = new w(B3(), getStore().getLiveRoomData(), this);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        this.f236539m = null;
    }
}
