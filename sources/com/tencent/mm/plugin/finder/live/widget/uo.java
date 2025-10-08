package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.hu1;
import wq4.ny2;
import wq4.zw2;

/* loaded from: classes.dex */
public final class uo extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f113334d;

    /* renamed from: e, reason: collision with root package name */
    public int f113335e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ep f113336f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ zw2 f113337g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uo(ep epVar, zw2 zw2Var, Continuation continuation) {
        super(2, continuation);
        this.f113336f = epVar;
        this.f113337g = zw2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new uo(this.f113336f, this.f113337g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((uo) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objA;
        ep epVar;
        LinkedList list;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f113335e;
        ep epVar2 = this.f113336f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f113334d = epVar2;
            this.f113335e = 1;
            epVar2.getClass();
            th5.n nVar = new th5.n(uh5.f.b(this));
            StringBuilder sb6 = new StringBuilder("CgiFinderLiveGetUserGameConfig name=");
            zw2 zw2Var = this.f113337g;
            sb6.append(zw2Var.getString(1));
            com.tencent.mm.sdk.platformtools.m2.j(epVar2.H, sb6.toString(), null);
            String string = zw2Var.getString(0);
            if (string == null) {
                string = "";
            }
            i62.v vVar = new i62.v(string, 0, false, null, false, null, 60, null);
            Context context = epVar2.f111497e;
            vVar.q(context, context.getResources().getString(R.string.f9y), 0L);
            ma5.g gVarJ = vVar.j();
            gVarJ.m((MMActivity) context);
            gVarJ.K(new bp(epVar2, nVar, zw2Var));
            objA = nVar.a();
            if (objA == aVar) {
                return aVar;
            }
            epVar = epVar2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            epVar = (ep) this.f113334d;
            ResultKt.throwOnFailure(obj);
            objA = obj;
        }
        ny2 ny2Var = (ny2) objA;
        fi0.h hVar = fi0.s.f229505b;
        if (hVar != null) {
            epVar.getClass();
            di5.l lVar = hVar.f229455n;
            if (lVar != null) {
                lVar.invoke("FinderLivePostGameChoosePanel-notifyGameSelected");
            }
        }
        String str = epVar.H;
        if (ny2Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "#notifyGameSelected gameInfo is null. return", null);
        } else {
            StringBuilder sb7 = new StringBuilder("#notifyGameSelected name=");
            zw2 zw2Var2 = (zw2) ny2Var.getCustom(1);
            sb7.append(zw2Var2 != null ? zw2Var2.getString(1) : null);
            com.tencent.mm.sdk.platformtools.m2.j(str, sb7.toString(), null);
            StringBuilder sb8 = new StringBuilder("#notifyGameSelected support_live_type=");
            zw2 zw2Var3 = (zw2) ny2Var.getCustom(1);
            sb8.append((zw2Var3 == null || (list = zw2Var3.getList(19)) == null) ? null : ph5.n0.e0(list, ",", null, null, 0, null, null, 62, null));
            com.tencent.mm.sdk.platformtools.m2.j(str, sb8.toString(), null);
            zw2 zw2Var4 = (zw2) ny2Var.getCustom(1);
            String string2 = zw2Var4 != null ? zw2Var4.getString(0) : null;
            lf0.g gVar = new lf0.g();
            gVar.o("type", 13);
            gVar.h("game_id", string2);
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa qaVar = (pp2.qa) mVarC;
            yc2.a1 a1Var = yc2.a1.f433727e;
            pp2.qa.wf(qaVar, 47L, gVar.toString(), null, 4, null);
            hu1 hu1Var = new hu1();
            hu1Var.set(0, 3);
            qb2.nc ncVar = qb2.nc.f334681a;
            zd2.z0 z0Var = (zd2.z0) ncVar.i(zd2.z0.class);
            kotlinx.coroutines.flow.i2 i2Var = z0Var != null ? z0Var.f444362f : null;
            if (i2Var != null) {
                ((kotlinx.coroutines.flow.g3) i2Var).i(hu1Var);
            }
            zd2.g2 g2Var = (zd2.g2) ncVar.i(zd2.g2.class);
            if (g2Var != null) {
                g2Var.A3(ny2Var);
            }
            zd2.z0 z0Var2 = (zd2.z0) ncVar.i(zd2.z0.class);
            kotlinx.coroutines.flow.i2 i2Var2 = z0Var2 != null ? z0Var2.f444365i : null;
            if (i2Var2 != null) {
                ((kotlinx.coroutines.flow.g3) i2Var2).i(ny2Var);
            }
            zd2.l1 l1Var = (zd2.l1) ncVar.i(zd2.l1.class);
            if (l1Var != null) {
                l1Var.E3(hu1Var);
            }
        }
        d0.h(epVar2, false, 1, null);
        return oh5.f0.f319900a;
    }
}
