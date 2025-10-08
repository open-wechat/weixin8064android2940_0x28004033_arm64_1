package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.finder.feed.ui.OccupyFinderUI29;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class c6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97495d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d6 f97496e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(c75.s0 s0Var, d6 d6Var) {
        super(1);
        this.f97495d = s0Var;
        this.f97496e = d6Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_COMMENT_HINT_SHOW_TIME_INT_SYNC, -1);
        Intent intent = new Intent();
        c75.s0 s0Var = this.f97495d;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        String strE = np2.c.e(context);
        q12.b bVarT = k12.a.T(k12.b.f285577e, strE, false, 2, null);
        intent.putExtra("key_input_interact", bVarT != null ? Integer.valueOf(bVarT.D0().getInteger(48)) : null);
        Context context2 = s0Var.f20431e;
        intent.setClass(context2, OccupyFinderUI29.class);
        kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        oq4.l.w((MMActivity) context2, OccupyFinderUI29.class.getName(), intent, 11, new b6(strE, this.f97496e, s0Var));
        return oh5.f0.f319900a;
    }
}
