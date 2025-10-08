package i74;

import android.util.Base64;
import com.tencent.mm.autogen.mmdata.rpt.TingAudioPushLogStruct;
import com.tencent.mm.plugin.ting.audiopush.TingAudioPushConfigLogic;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.cx;
import gf5.d1;
import gf5.e1;
import gf5.f1;
import java.io.IOException;
import java.util.LinkedList;
import oh5.f0;
import ph5.n0;
import vj.v9;

/* loaded from: classes9.dex */
public final class j implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ TingAudioPushConfigLogic f268106a;

    /* renamed from: b */
    public final /* synthetic */ boolean f268107b;

    public j(TingAudioPushConfigLogic tingAudioPushConfigLogic, boolean z16) {
        this.f268106a = tingAudioPushConfigLogic;
        this.f268107b = z16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        TingAudioPushConfigLogic tingAudioPushConfigLogic = this.f268106a;
        if (i16 == 0 && fVar.f66521b == 0) {
            cx from = new cx().parseFrom(((v9) fVar.f66523d).f383318d);
            d1 d1Var = from.f239098h[4] ? from.f239095e : new d1();
            kotlin.jvm.internal.o.f(d1Var, "getPushConfig(...)");
            tingAudioPushConfigLogic.I = d1Var;
            long j16 = d1Var.f239148d;
            String str = tingAudioPushConfigLogic.f164643a;
            if (j16 <= 0) {
                d1 d1Var2 = new d1();
                d1Var2.f239148d = 3600000L;
                d1Var2.f239150f[1] = true;
                m2.s(str, "saveAudioRootConfigs fail: interval_ms = " + d1Var.f239148d, null);
                d1Var = d1Var2;
            }
            try {
                y84.a.f432916a.j(tingAudioPushConfigLogic.f164646d, Base64.encodeToString(d1Var.toByteArray(), 0));
            } catch (IOException e16) {
                m2.e(str, "store in kv fail: %s", e16.getMessage());
            }
            LinkedList linkedList = from.f239096f;
            e1 e1Var = linkedList != null ? (e1) n0.X(linkedList) : null;
            boolean z16 = this.f268107b;
            if (e1Var == null) {
                m2.j(str, "tryShowPushTips fail, no need! audioPush null outdoor " + z16, null);
                TingAudioPushLogStruct tingAudioPushLogStruct = new TingAudioPushLogStruct();
                tingAudioPushLogStruct.f58380d = tingAudioPushConfigLogic.f164652j;
                tingAudioPushLogStruct.k();
            } else {
                int i17 = e1Var.f239469i;
                if (i17 == 1 || i17 == 2) {
                    wu0.f fVar2 = new wu0.f();
                    fVar2.f417281b = true;
                    fVar2.f417280a = true;
                    fVar2.f417299t = true;
                    wu0.g gVarA = fVar2.a();
                    vu0.a aVarB = vu0.a.b();
                    f1 f1Var = e1Var.f239471n[7] ? e1Var.f239470m : new f1();
                    aVarB.i(f1Var.f239796g[3] ? f1Var.f239795f : "", null, gVarA, new n(tingAudioPushConfigLogic, z16, e1Var));
                } else {
                    tingAudioPushConfigLogic.i(e1Var, tingAudioPushConfigLogic.f164653k);
                    m2.j(str, "tryShowPushTips fail! audioPush.contentType:" + e1Var.f239469i + ", not support! outdoor " + z16, null);
                }
            }
        } else {
            TingAudioPushLogStruct tingAudioPushLogStruct2 = new TingAudioPushLogStruct();
            tingAudioPushLogStruct2.f58380d = tingAudioPushConfigLogic.f164659q;
            tingAudioPushLogStruct2.k();
            m2.s(tingAudioPushConfigLogic.f164643a, "TingGetAudioConfigCGI fail, errType:" + fVar.f66520a + ", errCode:" + fVar.f66521b, null);
        }
        return f0.f319900a;
    }
}
