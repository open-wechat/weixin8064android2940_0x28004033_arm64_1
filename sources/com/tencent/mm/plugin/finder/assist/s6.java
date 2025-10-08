package com.tencent.mm.plugin.finder.assist;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.ui.MMActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class s6 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ b32.s1 f97063d;

    /* renamed from: e */
    public final /* synthetic */ MMActivity f97064e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s6(b32.s1 s1Var, MMActivity mMActivity, Continuation continuation) {
        super(2, continuation);
        this.f97063d = s1Var;
        this.f97064e = mMActivity;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s6(this.f97063d, this.f97064e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        s6 s6Var = (s6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        s6Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        rn0.q qVar = new rn0.q();
        pp2.h hVar = new pp2.h();
        b32.s1 s1Var = this.f97063d;
        hVar.m(s1Var.O0());
        String strJ0 = s1Var.J0();
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        hVar.l(strJ0);
        hVar.j(s1Var.I0());
        FinderAuthInfo finderAuthInfo = s1Var.field_authInfo;
        hVar.h(finderAuthInfo != null ? finderAuthInfo.getAuthIconType() : 0);
        FinderAuthInfo finderAuthInfo2 = s1Var.field_authInfo;
        String authProfession = finderAuthInfo2 != null ? finderAuthInfo2.getAuthProfession() : null;
        if (authProfession == null) {
            authProfession = "";
        }
        hVar.i(authProfession);
        FinderAuthInfo finderAuthInfo3 = s1Var.field_authInfo;
        String authIconUrl = finderAuthInfo3 != null ? finderAuthInfo3.getAuthIconUrl() : null;
        hVar.f329468h = authIconUrl != null ? authIconUrl : "";
        hVar.k(1);
        qVar.f(hVar);
        qVar.f347435i = 105;
        qVar.f347423f = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.giz);
        qVar.f347439j = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.gj0);
        Intent intent = new Intent();
        intent.putExtra("Retr_Msg_Type", 35);
        intent.putExtra("Multi_Retr", true);
        intent.putExtra("Retr_Msg_content", rn0.q.t(qVar, null, null));
        intent.putExtra("Retr_go_to_chattingUI", false);
        intent.putExtra("Retr_show_success_tips", true);
        intent.putExtra("content_type_forward_to_wework", 8);
        oq4.l.w(this.f97064e, ".ui.transmit.MsgRetransmitUI", intent, 1018, new r6(s1Var));
        return oh5.f0.f319900a;
    }
}
