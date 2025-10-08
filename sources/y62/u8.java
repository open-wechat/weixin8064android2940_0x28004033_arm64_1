package y62;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.NativeInfo;
import java.util.ArrayList;
import wq4.iy3;
import wq4.j91;
import wq4.su1;

/* loaded from: classes3.dex */
public final class u8 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b9 f431897d;

    public u8(b9 b9Var) {
        this.f431897d = b9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        e1 e1Var;
        FinderJumpInfo finderJumpInfo;
        NativeInfo native_info;
        com.tencent.mm.protobuf.g necessary_params_bytes;
        FinderJumpInfo finderJumpInfo2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/LiveAnchorAiAssistantBannerController$onViewMount$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b9 b9Var = this.f431897d;
        b9.S3(b9Var, false, null, 2, null);
        j91 j91Var = b9Var.f430284n;
        if (j91Var != null && j91Var.getInteger(7) == 2) {
            j91 j91Var2 = b9Var.f430284n;
            if (j91Var2 != null && (finderJumpInfo2 = (FinderJumpInfo) j91Var2.getCustom(3)) != null) {
                ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                Context contextB3 = b9Var.B3();
                y42.t2 t2Var = y42.t2.f429717a;
                y42.l0 l0Var = new y42.l0(finderJumpInfo2);
                l0Var.f429624n = 0;
                y42.t2.g(t2Var, contextB3, l0Var, 0, null, 8, null);
            }
        } else {
            j91 j91Var3 = b9Var.f430284n;
            if (j91Var3 != null && j91Var3.getInteger(7) == 3) {
                iy3 iy3Var = new iy3();
                j91 j91Var4 = b9Var.f430284n;
                byte[] bArrG = (j91Var4 == null || (finderJumpInfo = (FinderJumpInfo) j91Var4.getCustom(3)) == null || (native_info = finderJumpInfo.getNative_info()) == null || (necessary_params_bytes = native_info.getNecessary_params_bytes()) == null) ? null : necessary_params_bytes.g();
                if (bArrG != null) {
                    try {
                        iy3Var.parseFrom(bArrG);
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                    }
                }
                int integer = iy3Var.getInteger(0);
                if (integer == 1) {
                    d72.b.M3(b9Var, aj0.b.f3759g2, null, 2, null);
                    su1 su1Var = new su1();
                    com.tencent.mm.protobuf.g byteString = iy3Var.getByteString(1);
                    byte[] bArrG2 = byteString != null ? byteString.g() : null;
                    if (bArrG2 != null) {
                        try {
                            su1Var.parseFrom(bArrG2);
                        } catch (Exception e17) {
                            com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e17);
                        }
                    }
                    if (((zd2.v0) b9Var.business(zd2.v0.class)).N3().b(qb2.q.e(su1Var)).f319907d == null) {
                        ld2.u.d(b9Var, null, null, new p8(b9Var, su1Var, null), 3, null);
                    }
                } else if (integer == 2) {
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("PARAM_LIVE_AI_ASSISTANT_INFO", iy3Var.toByteArray());
                    b9Var.L3(aj0.b.f3827v4, bundle);
                } else if (integer == 3) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt("PARAM_FINDER_LIVE_SHOW_APPLY_LIST_INDEX", 1);
                    j91 j91Var5 = b9Var.f430284n;
                    bundle2.putString("PARAM_FINDER_LIVE_AI_ASSISTANT_ID", j91Var5 != null ? j91Var5.getString(0) : null);
                    com.tencent.mm.protobuf.g byteString2 = iy3Var.getByteString(2);
                    bundle2.putByteArray("PARAM_FINDER_LIVE_AI_ASSISTANT_JUMP_INFO_BUFFER", byteString2 != null ? byteString2.g() : null);
                    b9Var.L3(aj0.b.f3811s3, bundle2);
                } else if (integer == 4 && (e1Var = (e1) b9Var.controller(e1.class)) != null) {
                    e1Var.R3();
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/LiveAnchorAiAssistantBannerController$onViewMount$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
