package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class re0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f108090d;

    /* renamed from: e */
    public final /* synthetic */ ef0 f108091e;

    /* renamed from: f */
    public final /* synthetic */ pe0 f108092f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public re0(ef0 ef0Var, pe0 pe0Var, Continuation continuation) {
        super(2, continuation);
        this.f108091e = ef0Var;
        this.f108092f = pe0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new re0(this.f108091e, this.f108092f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((re0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object] */
    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        gl.i4 next;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f108090d;
        ef0 ef0Var = this.f108091e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293216c;
            qe0 qe0Var = new qe0(ef0Var, null);
            this.f108090d = 1;
            obj = kotlinx.coroutines.l.g(o0Var, qe0Var, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        oh5.l lVar = (oh5.l) obj;
        boolean zBooleanValue = ((Boolean) lVar.f319907d).booleanValue();
        boolean zBooleanValue2 = ((Boolean) lVar.f319908e).booleanValue();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveVisitorFansClubPanelPlugin", "haveJoinFansClub success:" + zBooleanValue + ", needPurcase:" + zBooleanValue2, null);
        if (zBooleanValue) {
            zd2.f2 f2Var = (zd2.f2) ef0Var.P0(zd2.f2.class);
            gl.i4 i4Var = ((zd2.f2) ef0Var.P0(zd2.f2.class)).f443770m;
            if (i4Var == null) {
                qb2.w6 w6Var = qb2.w6.f335063a;
                Iterator it = qb2.w6.f335066d.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = 0;
                        break;
                    }
                    next = it.next();
                    if (ah0.v.y(((z52.h) next).field_flag, 4)) {
                        break;
                    }
                }
                i4Var = next;
            }
            f2Var.D3(i4Var);
            boolean zV0 = ef0Var.v0();
            StringBuilder sb6 = new StringBuilder("showInvitePanel isLand:");
            sb6.append(zV0);
            sb6.append(",needPurcase:");
            sb6.append(zBooleanValue2);
            sb6.append(",fromScene:");
            pe0 pe0Var = this.f108092f;
            sb6.append(pe0Var);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveVisitorFansClubPanelPlugin", sb6.toString(), null);
            if (zV0) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("JOIN_FANS_CLUB_NEED_PURCHASE", zBooleanValue2);
                bundle.putInt("JOIN_FANS_CLUB_FROM_SCENE", pe0Var.f107842d);
                ef0Var.n1("PORTRAIT_ACTION_JOIN_FANS_CLUB", bundle);
            } else {
                ef0Var.v1();
                com.tencent.mm.plugin.finder.live.widget.n0 n0Var = ef0Var.f106507q;
                if (n0Var != null) {
                    n0Var.e(ef0Var.S0(), zBooleanValue2, pe0Var);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
