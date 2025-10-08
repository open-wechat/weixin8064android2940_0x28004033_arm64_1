package j52;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.wxmm.v2helper;
import dz0.na;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class g2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ m82.h f277008d;

    /* renamed from: e */
    public final /* synthetic */ s3 f277009e;

    /* renamed from: f */
    public final /* synthetic */ kotlinx.coroutines.x0 f277010f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(m82.h hVar, Continuation continuation, s3 s3Var, kotlinx.coroutines.x0 x0Var) {
        super(2, continuation);
        this.f277008d = hVar;
        this.f277009e = s3Var;
        this.f277010f = x0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g2(this.f277008d, continuation, this.f277009e, this.f277010f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        g2 g2Var = (g2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        g2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        oh5.f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        StringBuilder sb6 = new StringBuilder("createNotice: cgi success, username=");
        s3 s3Var = this.f277009e;
        sb6.append(np2.c.e(s3Var.getContext()));
        com.tencent.mm.sdk.platformtools.m2.j("AnchorMoreLiveNoticeOption", sb6.toString(), null);
        b32.s1 s1VarB = b32.h.f11556a.b(np2.c.e(s3Var.getContext()));
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (s1VarB != null) {
            FinderContact finderContactI = b32.d.i(s1VarB);
            bv4.m mVarC = bv4.n0.c(na.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            Activity context = s3Var.getContext();
            Intent intent = new Intent();
            intent.putExtra("KEY_FINDER_LIVE_NOTICE_IS_FROM_PROFILE", true);
            intent.putExtra("KEY_FINDER_LIVE_NOTICE_SELECT_UNSPECIFIC_NOTICE", true);
            intent.putExtra("KEY_FINDER_LIVE_NOTICE_CREATE_SESSION_ID", cc2.g2.f22261m);
            na.g4((na) mVarC, context, intent, finderContactI, 0, true, null, Boolean.FALSE, null, false, e2.f276977a, v2helper.EMethodEhanceHeadsetEC, null);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("AnchorMoreLiveNoticeOption", "createNotice: finder contact is null, username=" + np2.c.e(s3Var.getContext()), null);
        }
        return f0Var2;
    }
}
