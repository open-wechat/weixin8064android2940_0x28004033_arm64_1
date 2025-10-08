package bp1;

import android.content.Context;
import bv4.n0;
import bv4.w;
import com.tencent.mm.plugin.collect.model.voice.m;
import com.tencent.mm.plugin.collect.model.voice.t;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import ep1.l1;
import ep1.v;
import ep1.v1;
import lv0.b0;
import nt0.w1;
import r53.i3;
import rg0.j1;
import s53.h0;
import wq4.od4;

@cv4.b
/* loaded from: classes10.dex */
public class f extends w {

    /* renamed from: d */
    public boolean f17285d = false;

    public static f ga() {
        return (f) n0.c(f.class);
    }

    public void aa() {
        fa("in.caf");
        j1.u().d().x(y2.USERINFO_F2F_RING_TONE_STRING, "in.caf");
    }

    public void da() {
        fa("cash.caf");
        j1.u().d().x(y2.USERINFO_F2F_RING_TONE_STRING, "cash.caf");
    }

    public final void fa(String str) {
        j1.i();
        j1.n().f345592b.a(304, new e(this));
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        v1 v1Var = new v1(3, str);
        j1.i();
        j1.n().f345592b.g(v1Var);
    }

    public v ma() {
        j1.b().c();
        return v.INSTANCE;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        com.tencent.mm.protobuf.g gVar = l1.f222789q;
        m mVarD = m.d();
        if (mVarD.f90776h) {
            m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", "onNotifyChange()\uff1ais already init()", null);
            return;
        }
        ga().sa();
        m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", "onNotifyChange()", null);
        mVarD.k(true);
        mVarD.f90776h = true;
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        l1.o();
        m mVarD = m.d();
        mVarD.getClass();
        m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", "destroy()", null);
        try {
            t tVar = mVarD.f90770b;
            if (tVar != null) {
                tVar.a();
            }
        } catch (Exception e16) {
            m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", "destroy() synthesizer.destroy() Exception:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
        }
        IListener iListener = mVarD.f90774f;
        if (iListener != null) {
            iListener.dead();
        }
        IListener iListener2 = mVarD.f90775g;
        if (iListener2 != null) {
            iListener2.dead();
        }
        m.f90764i = false;
    }

    public boolean sa() {
        String str = (String) j1.u().d().m(y2.USERINFO_F2F_RING_TONE_STRING, "");
        long jK = w1.k();
        if (x8.K0(str) || str.equals("in.caf")) {
            return (jK & 32768) != 0;
        }
        m2.j("MicroMsg.SubCoreCollect", "old version switch is open, sync to new version", null);
        j1.u().d().w(147457, Long.valueOf(jK | 32768));
        od4 od4Var = new od4();
        od4Var.f406493d = 1;
        ((b0) ((u1) ((i3) j1.s(i3.class))).Ma()).f(new h0(209, od4Var));
        return true;
    }
}
