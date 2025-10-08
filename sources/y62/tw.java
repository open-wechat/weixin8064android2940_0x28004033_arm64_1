package y62;

import android.content.Context;
import android.view.ViewGroup;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.NativeInfo;
import org.json.JSONException;
import wq4.f14;
import wq4.iy3;
import wq4.jy4;

/* loaded from: classes3.dex */
public final class tw extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ gx f431866d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tw(gx gxVar) {
        super(1);
        this.f431866d = gxVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        yj yjVar;
        ViewGroup viewGroupRootView;
        Context context;
        com.tencent.mm.plugin.finder.live.view.kc kcVar;
        aj0.c liveStatus;
        NativeInfo native_info;
        NativeInfo native_info2;
        jy4 data = (jy4) obj;
        kotlin.jvm.internal.o.g(data, "data");
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC;
        yc2.u3 u3Var = yc2.u3.Y;
        lf0.g gVar = new lf0.g();
        gVar.h("extra_report_json", data.getString(5));
        yc2.p0.Zb(p0Var, u3Var, null, null, null, null, null, 0, 0L, gVar, null, null, null, false, null, 16126, null);
        FinderJumpInfo finderJumpInfo = (FinderJumpInfo) data.getCustom(2);
        if (finderJumpInfo != null && (yjVar = (yj) this.f431866d.controller(yj.class)) != null) {
            f14 f14Var = new f14();
            f14Var.set(1, finderJumpInfo);
            FinderJumpInfo finderJumpInfo2 = (FinderJumpInfo) f14Var.getCustom(1);
            if ((finderJumpInfo2 == null || (native_info2 = finderJumpInfo2.getNative_info()) == null || native_info2.getNative_type() != 57) ? false : true) {
                FinderJumpInfo finderJumpInfo3 = (FinderJumpInfo) f14Var.getCustom(1);
                com.tencent.mm.protobuf.g necessary_params_bytes = (finderJumpInfo3 == null || (native_info = finderJumpInfo3.getNative_info()) == null) ? null : native_info.getNecessary_params_bytes();
                if (necessary_params_bytes == null || necessary_params_bytes.f181696a.length == 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLiveJumpPlugin", "no necessary_params_bytes", null);
                } else {
                    iy3 iy3Var = new iy3();
                    try {
                        iy3Var.parseFrom(necessary_params_bytes.g());
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                    }
                    if (iy3Var.getInteger(0) == 13 && (kcVar = yjVar.f208501e) != null && (liveStatus = kcVar.getLiveStatus()) != null) {
                        aj0.c.e(liveStatus, aj0.b.Z1, null, 2, null);
                    }
                }
            }
            com.tencent.mm.plugin.finder.live.view.kc kcVar2 = yjVar.f208501e;
            if (kcVar2 != null && (viewGroupRootView = kcVar2.rootView()) != null && (context = viewGroupRootView.getContext()) != null) {
                ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).fa(context, f14Var, null, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
