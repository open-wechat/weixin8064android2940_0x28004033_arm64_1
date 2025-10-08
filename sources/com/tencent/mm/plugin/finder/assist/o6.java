package com.tencent.mm.plugin.finder.assist;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.ui.MMActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class o6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f96961d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b32.s1 f96962e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MMActivity f96963f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o6(b32.s1 s1Var, MMActivity mMActivity, Continuation continuation) {
        super(2, continuation);
        this.f96962e = s1Var;
        this.f96963f = mMActivity;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o6(this.f96962e, this.f96963f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f96961d;
        b32.s1 s1Var = this.f96962e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            s00.b1 b1Var = (s00.b1) bv4.n0.c(s00.b1.class);
            String strS = nt0.w1.s();
            kotlin.jvm.internal.o.f(strS, "getUsernameFromUserInfo(...)");
            String strO0 = s1Var.O0();
            this.f96961d = 1;
            obj = ((com.tencent.mm.feature.finder.live.j6) b1Var).ga(strS, 4, strO0, 0L, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        String str = (String) obj;
        MMActivity activity = this.f96963f;
        kotlin.jvm.internal.o.g(activity, "activity");
        int i17 = ((jz) d05.z.f207384a.a(activity).a(jz.class)).f126830m;
        rn0.q qVar = new rn0.q();
        pp2.h hVar = new pp2.h();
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
        kotlin.jvm.internal.o.g(str, "<set-?>");
        hVar.f329469i = str;
        kotlin.jvm.internal.o.g(activity, "activity");
        ((com.tencent.mm.plugin.finder.live.viewmodel.q9) ((pp2.s8) d05.z.f207384a.a(activity).c(pp2.s8.class))).D3(hVar.f329462b);
        qVar.f(hVar);
        qVar.f347435i = 50;
        qVar.f347423f = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.giz);
        qVar.f347439j = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f48243gj0);
        Intent intent = new Intent();
        intent.putExtra("Retr_Msg_Type", 20);
        intent.putExtra("Multi_Retr", true);
        intent.putExtra("Retr_Msg_content", rn0.q.t(qVar, null, null));
        intent.putExtra("Retr_go_to_chattingUI", false);
        intent.putExtra("Retr_show_success_tips", true);
        intent.putExtra("content_type_forward_to_wework", 8);
        oq4.l.w(activity, ".ui.transmit.MsgRetransmitUI", intent, 1003, new n6(s1Var, i17));
        return oh5.f0.f319900a;
    }
}
