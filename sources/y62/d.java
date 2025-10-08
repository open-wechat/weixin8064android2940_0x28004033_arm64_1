package y62;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.wxmm.v2helper;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class d extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ m82.h f430426d;

    /* renamed from: e */
    public final /* synthetic */ g f430427e;

    /* renamed from: f */
    public final /* synthetic */ kotlinx.coroutines.x0 f430428f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(m82.h hVar, Continuation continuation, g gVar, kotlinx.coroutines.x0 x0Var) {
        super(2, continuation);
        this.f430426d = hVar;
        this.f430427e = gVar;
        this.f430428f = x0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f430426d, continuation, this.f430427e, this.f430428f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d dVar = (d) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        dVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        oh5.f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        b32.g gVar = b32.h.f11556a;
        g gVar2 = this.f430427e;
        b32.s1 s1VarB = gVar.b(((zd2.v0) gVar2.getStore().business(zd2.v0.class)).f444185n);
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (s1VarB != null) {
            FinderContact finderContactI = b32.d.i(s1VarB);
            String strValueOf = String.valueOf(nt0.kc.c());
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
            yc2.h4 h4Var = yc2.h0.f433913i;
            yc2.i1 i1Var = yc2.i1.f433980m;
            h4Var.getClass();
            h4Var.f433948e0 = i1Var;
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).mc(yc2.t2.f434534f, "", "", strValueOf);
            bv4.m mVarC = bv4.n0.c(dz0.na.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            Activity activity = (Activity) gVar2.B3();
            Intent intent = new Intent();
            intent.putExtra("KEY_FINDER_LIVE_NOTICE_IS_FROM_LIVE", true);
            intent.putExtra("KEY_FINDER_LIVE_NOTICE_SELECT_UNSPECIFIC_NOTICE", true);
            intent.putExtra("KEY_FINDER_LIVE_NOTICE_CREATE_SESSION_ID", strValueOf);
            dz0.na.g4((dz0.na) mVarC, activity, intent, finderContactI, 1012, true, null, Boolean.TRUE, null, false, null, v2helper.EMethodAudioRecordAction, null);
            gVar2.Y3("ClickBtn", false);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("CreateNextNoticeGuide", "showBubble: finder contact is null, username=" + ((zd2.v0) gVar2.getStore().business(zd2.v0.class)).f444185n, null);
        }
        return f0Var2;
    }
}
