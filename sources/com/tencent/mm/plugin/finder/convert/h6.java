package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import com.tencent.mm.protocal.protobuf.FinderContact;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class h6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ sf2.y0 f97927d;

    /* renamed from: e */
    public final /* synthetic */ a7 f97928e;

    /* renamed from: f */
    public final /* synthetic */ c75.s0 f97929f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h6(sf2.y0 y0Var, a7 a7Var, c75.s0 s0Var) {
        super(1);
        this.f97927d = y0Var;
        this.f97928e = a7Var;
        this.f97929f = s0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        String username = (String) obj;
        kotlin.jvm.internal.o.g(username, "username");
        sf2.y0 y0Var = this.f97927d;
        FinderContact reply_contact = y0Var.f355659d.D0().getReply_contact();
        oh5.f0 f0Var = null;
        wq4.mj mjVarA = reply_contact != null ? b32.d.a(b32.d.h(reply_contact, null, false, 3, null), false) : null;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        c75.s0 s0Var = this.f97929f;
        if (mjVarA != null) {
            sf2.y0 y0Var2 = this.f97927d;
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            String string = mjVarA.getString(0);
            String str = string == null ? "" : string;
            a7 a7Var = this.f97928e;
            sf2.g0.b(y0Var2, context, str, a7Var.f97350e.getCommentScene(), a7Var.f97350e.i0(), "");
            f0Var = f0Var2;
        }
        if (f0Var == null) {
            Context context2 = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            sf2.g0.d(y0Var, username, context2, "");
        }
        return f0Var2;
    }
}
