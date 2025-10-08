package com.tencent.mm.modelavatar;

import android.content.Context;
import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import nt0.w1;
import rg0.j1;

/* loaded from: classes8.dex */
public class a1 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f66318d;

    public a1(b1 b1Var) {
        this.f66318d = b1Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        if (!j1.b().m() || b1.da() == null) {
            m2.s("MicroMsg.SubCoreAvatar", "upAssetsHandler onTimerExpired acc:%b astg:%s ", Boolean.valueOf(j1.b().m()), b1.da());
            return false;
        }
        if (((Boolean) j1.u().d().l(90113, Boolean.FALSE)).booleanValue()) {
            b1 b1Var = this.f66318d;
            b1Var.getClass();
            try {
                Context context = a3.f181960a;
                for (String str : ((ConcurrentHashMap) y.f66466c).keySet()) {
                    Map map = y.f66466c;
                    int iIntValue = ((ConcurrentHashMap) map).containsKey(str) ? ((Integer) ((ConcurrentHashMap) map).get(str)).intValue() : 0;
                    if (iIntValue != 0) {
                        b1.da().q(str, ao.b.decodeResource(context.getResources(), iIntValue, null));
                    }
                }
            } catch (Exception e16) {
                boolean z16 = x8.f182599a;
                m2.e("MicroMsg.SubCoreAvatar", "exception:%s", c4.c(e16));
            }
            b1Var.getClass();
            if (!x8.m1((Boolean) j1.u().d().l(59, null), false)) {
                String strS = w1.s();
                if (!x8.K0(strS) && !b1.da().l(strS, false)) {
                    Bitmap bitmapA = x.a(py2.a.a() + "user_" + rj.k.g(strS.getBytes()) + ".png", strS);
                    if (bitmapA != null && !bitmapA.isRecycled()) {
                        b1.da().q(strS, bitmapA);
                    }
                }
            }
            j1.u().d().w(90113, Boolean.FALSE);
        }
        return false;
    }

    public String toString() {
        return super.toString() + "|upAssetsHandler";
    }
}
