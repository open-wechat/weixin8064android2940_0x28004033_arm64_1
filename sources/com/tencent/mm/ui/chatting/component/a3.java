package com.tencent.mm.ui.chatting.component;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderObject;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class a3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ kotlin.jvm.internal.g0 f186967d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.h0 f186968e;

    /* renamed from: f */
    public final /* synthetic */ kotlin.jvm.internal.h0 f186969f;

    /* renamed from: g */
    public final /* synthetic */ j3 f186970g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3(kotlin.jvm.internal.g0 g0Var, kotlin.jvm.internal.h0 h0Var, kotlin.jvm.internal.h0 h0Var2, j3 j3Var) {
        super(0);
        this.f186967d = g0Var;
        this.f186968e = h0Var;
        this.f186969f = h0Var2;
        this.f186970g = j3Var;
    }

    @Override // di5.a
    public Object invoke() {
        String string;
        StringBuilder sb6 = new StringBuilder("onFirstFrameRendStart: liveId=");
        kotlin.jvm.internal.g0 g0Var = this.f186967d;
        sb6.append(g0Var.f292780d);
        sb6.append(", feedId=");
        kotlin.jvm.internal.h0 h0Var = this.f186968e;
        sb6.append(ah0.v.t(((FinderObject) h0Var.f292782d).getId()));
        com.tencent.mm.sdk.platformtools.m2.j("ChattingFinderLiveNotifyComponent", sb6.toString(), null);
        ((View) this.f186969f.f292782d).setTag(R.id.rus, Boolean.TRUE);
        bv4.m mVarC = bv4.n0.c(pp2.i9.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.i9 i9Var = (pp2.i9) mVarC;
        long id6 = ((FinderObject) h0Var.f292782d).getId();
        long j16 = g0Var.f292780d;
        String username = ((FinderObject) h0Var.f292782d).getUsername();
        String nickname = ((FinderObject) h0Var.f292782d).getNickname();
        String str = nickname == null ? "" : nickname;
        ((n40.n) ((o40.j) bv4.n0.c(o40.j.class))).getClass();
        yc2.m1 m1Var = yc2.m1.f434097d;
        JSONObject jSONObject = this.f186970g.f187566m;
        pp2.i9.uh(i9Var, id6, j16, username, str, 14L, "temp_7", 0, (jSONObject == null || (string = jSONObject.toString()) == null) ? "" : wk5.i0.r(string, ",", ";", false), null, 256, null);
        return oh5.f0.f319900a;
    }
}
