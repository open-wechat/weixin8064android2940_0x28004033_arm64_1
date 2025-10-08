package qb2;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.permission.RequestFloatWindowPermissionDialog;

/* loaded from: classes3.dex */
public final class ab extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f334166d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f334167e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ab(boolean z16, Context context) {
        super(0);
        this.f334166d = z16;
        this.f334167e = context;
    }

    @Override // di5.a
    public Object invoke() {
        zd2.v0 v0Var;
        vh0.p pVar;
        vh0.p pVar2;
        StringBuilder sb6 = new StringBuilder("controlLiveMiniWindowVisibility, visible:");
        boolean z16 = this.f334166d;
        sb6.append(z16);
        sb6.append(", isLiveStarted:");
        nc ncVar = nc.f334681a;
        zd2.v0 v0Var2 = (zd2.v0) ncVar.i(zd2.v0.class);
        sb6.append(v0Var2 != null ? Boolean.valueOf(v0Var2.W4()) : null);
        sb6.append(", isLiveFinish:");
        zd2.v0 v0Var3 = (zd2.v0) ncVar.i(zd2.v0.class);
        sb6.append(v0Var3 != null ? Boolean.valueOf(v0Var3.Q4()) : null);
        sb6.append(", isNormalMode:");
        ei0.v0 v0Var4 = nc.f334685c;
        sb6.append((v0Var4 == null || (pVar2 = v0Var4.D) == null) ? null : Boolean.valueOf(pVar2.i()));
        sb6.append(", isRequestPermission:");
        zd2.v0 v0Var5 = (zd2.v0) ncVar.i(zd2.v0.class);
        boolean z17 = false;
        sb6.append(ah0.v.y(v0Var5 != null ? v0Var5.W1 : 0, 2048));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", sb6.toString(), null);
        if (z16) {
            zd2.v0 v0Var6 = (zd2.v0) ncVar.i(zd2.v0.class);
            if (v0Var6 != null && v0Var6.W4()) {
                zd2.v0 v0Var7 = (zd2.v0) ncVar.i(zd2.v0.class);
                if ((v0Var7 == null || v0Var7.Q4()) ? false : true) {
                    ei0.v0 v0Var8 = nc.f334685c;
                    if ((v0Var8 == null || (pVar = v0Var8.D) == null || !pVar.i()) ? false : true) {
                        zd2.v0 v0Var9 = (zd2.v0) ncVar.i(zd2.v0.class);
                        if (!ah0.v.y(v0Var9 != null ? v0Var9.W1 : 0, 2048)) {
                            zd2.v0 v0Var10 = (zd2.v0) ncVar.i(zd2.v0.class);
                            if ((v0Var10 != null && v0Var10.O4) && (v0Var = (zd2.v0) ncVar.i(zd2.v0.class)) != null) {
                                v0Var.K4 = 0;
                            }
                            Context context = this.f334167e;
                            if (context == null) {
                                context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                            }
                            kotlin.jvm.internal.o.d(context);
                            if (((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(context)) {
                                Bundle bundle = new Bundle();
                                zd2.v0 v0Var11 = (zd2.v0) ncVar.i(zd2.v0.class);
                                if (v0Var11 != null && v0Var11.F1) {
                                    z17 = true;
                                }
                                bundle.putBoolean("PARAM_FINDER_LIVE_FORCE_TASK", z17);
                                bundle.putInt("PARAM_LIVE_MINI_WINDOW_GENERATE_TYPE", 3);
                                bundle.putInt("PARAM_LIVE_MINI_WINDOW_OP_TYPE", 13);
                                ncVar.h0(bundle, context);
                            } else {
                                com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderLiveService", "showVideoTalking, permission denied", null);
                                tb2.e eVar = nc.E;
                                if (eVar != null) {
                                    ncVar.l0(eVar, ncVar.e() != null, aj0.b.D, null, ((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0));
                                }
                                h70.i iVar = (h70.i) bv4.n0.c(h70.i.class);
                                String strA = po4.a.a();
                                ((g70.f) iVar).getClass();
                                RequestFloatWindowPermissionDialog.I6(context, 21, context.getString(R.string.gff), new jc(context), !(context instanceof Activity), false, strA);
                            }
                        }
                    }
                }
            }
        } else {
            ei0.v0 v0Var12 = nc.f334685c;
            if (v0Var12 != null) {
                v0Var12.m0();
            }
        }
        return oh5.f0.f319900a;
    }
}
