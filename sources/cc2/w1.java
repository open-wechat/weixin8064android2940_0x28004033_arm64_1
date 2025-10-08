package cc2;

import android.content.Intent;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.MMActivity;
import com.tencent.wxmm.v2helper;
import dz0.na;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.nv1;
import wq4.sv1;

/* loaded from: classes.dex */
public final class w1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f22734d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f22735e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MMActivity f22736f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.x0 f22737g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f22738h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ sv1 f22739i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ nv1 f22740m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(m82.h hVar, Continuation continuation, String str, MMActivity mMActivity, kotlinx.coroutines.x0 x0Var, boolean z16, sv1 sv1Var, nv1 nv1Var) {
        super(2, continuation);
        this.f22734d = hVar;
        this.f22735e = str;
        this.f22736f = mMActivity;
        this.f22737g = x0Var;
        this.f22738h = z16;
        this.f22739i = sv1Var;
        this.f22740m = nv1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w1(this.f22734d, continuation, this.f22735e, this.f22736f, this.f22737g, this.f22738h, this.f22739i, this.f22740m);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        w1 w1Var = (w1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        w1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        oh5.f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        StringBuilder sb6 = new StringBuilder("createNotice: cgi success, source=");
        String str = this.f22735e;
        sb6.append(str);
        sb6.append(", username=");
        MMActivity mMActivity = this.f22736f;
        sb6.append(np2.c.e(mMActivity));
        com.tencent.mm.sdk.platformtools.m2.j("AnchorMoreLiveNoticeOption", sb6.toString(), null);
        b32.s1 s1VarB = b32.h.f11556a.b(np2.c.e(mMActivity));
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (s1VarB != null) {
            FinderContact finderContactI = b32.d.i(s1VarB);
            bv4.m mVarC = bv4.n0.c(na.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            na naVar = (na) mVarC;
            MMActivity mMActivity2 = this.f22736f;
            Intent intent = new Intent();
            intent.putExtra("KEY_FINDER_LIVE_NOTICE_IS_FROM_LIVE", true);
            intent.putExtra("KEY_FINDER_LIVE_NOTICE_SELECT_UNSPECIFIC_NOTICE", true);
            intent.putExtra("KEY_FINDER_LIVE_NOTICE_CREATE_SESSION_ID", g2.f22261m);
            boolean z16 = this.f22738h;
            na.g4(naVar, mMActivity2, intent, finderContactI, 0, true, null, Boolean.valueOf(z16), null, false, new u1(mMActivity, this.f22739i, this.f22740m, z16), v2helper.EMethodEhanceHeadsetEC, null);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("AnchorMoreLiveNoticeOption", "createNotice: finder contact is null, source=" + str + ", username=" + np2.c.e(mMActivity), null);
        }
        return f0Var2;
    }
}
