package com.tencent.mm.plugin.ringtone.uic;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.rtmp.TXLiveConstants;
import f74.k8;
import gf5.fz;
import gf5.kb0;
import gf5.l20;
import gf5.sy;
import gf5.vc0;
import java.util.UUID;
import vj.h9;
import vj.i9;

/* loaded from: classes9.dex */
public final /* synthetic */ class m extends kotlin.jvm.internal.m implements di5.p {
    public m(Object obj) {
        super(2, obj, v.class, "onClickListen", "onClickListen(ILcom/tencent/mm/plugin/ringtone/data/RingtoneConvertData;)V", 0);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        com.tencent.mm.protobuf.g gVar;
        kb0 kb0Var;
        int iIntValue = ((Number) obj).intValue();
        vl3.g p16 = (vl3.g) obj2;
        kotlin.jvm.internal.o.g(p16, "p1");
        v vVar = (v) this.receiver;
        vVar.getClass();
        yq4.o0 o0Var = p16.f384325d.f438791n;
        if (o0Var != null && (gVar = o0Var.f438794d) != null) {
            l20 from = new l20().parseFrom(gVar.f181696a);
            kotlin.jvm.internal.o.d(from);
            String listenId = from.getListenId();
            if (listenId == null || listenId.length() == 0) {
                kb0Var = null;
            } else {
                fz fzVar = new fz();
                fzVar.w(true);
                fzVar.A(from.f241836e);
                fzVar.x(from.getListenId());
                boolean[] zArr = from.f241846r;
                fzVar.z(zArr[3] ? from.f241837f : "");
                fzVar.t(from.f241840i);
                fzVar.r(zArr[4] ? from.f241838g : "");
                fzVar.s(from.b());
                String strC = from.c();
                if (!(strC == null || strC.length() == 0)) {
                    String strD = from.d();
                    if (!(strD == null || strD.length() == 0)) {
                        sy syVar = new sy();
                        syVar.g(from.c());
                        syVar.f(from.d());
                        fzVar.u(syVar);
                    }
                }
                kb0Var = new kb0();
                kb0Var.j(fzVar);
                kb0Var.g(UUID.randomUUID().toString());
            }
            kb0 kb0Var2 = kb0Var;
            h9 h9VarKa = ((k8) ((i9) bv4.n0.c(i9.class))).Ka();
            Activity context = vVar.getContext();
            vc0 vc0Var = vc0.TingScene_UnDefined;
            h9.d(h9VarKa, context, true, kb0Var2, new x74.e(null, 0, TXLiveConstants.PLAY_EVT_PLAY_LOADING, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388595, null), null, null, null, null, 240, null);
            AppCompatActivity activity = vVar.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            Object objA = d05.z.f207384a.a(activity).a(b3.class);
            kotlin.jvm.internal.o.f(objA, "get(...)");
            q80.z0.M0((q80.z0) objA, 12L, iIntValue, p16, 0L, 8, null);
        }
        return oh5.f0.f319900a;
    }
}
