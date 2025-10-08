package tz4;

import android.os.Bundle;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.viewitems.cq;
import com.tencent.mm.ui.chatting.viewitems.kq;

/* loaded from: classes7.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ m0 f368434d;

    /* renamed from: e */
    public final /* synthetic */ i8 f368435e;

    /* renamed from: f */
    public final /* synthetic */ Bundle f368436f;

    /* renamed from: g */
    public final /* synthetic */ kotlin.jvm.internal.h0 f368437g;

    /* renamed from: h */
    public final /* synthetic */ kotlin.jvm.internal.h0 f368438h;

    /* renamed from: i */
    public final /* synthetic */ nx4.c f368439i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(m0 m0Var, i8 i8Var, Bundle bundle, kotlin.jvm.internal.h0 h0Var, kotlin.jvm.internal.h0 h0Var2, nx4.c cVar) {
        super(1);
        this.f368434d = m0Var;
        this.f368435e = i8Var;
        this.f368436f = bundle;
        this.f368437g = h0Var;
        this.f368438h = h0Var2;
        this.f368439i = cVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Exception {
        cq it = (cq) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f368434d.b0(it, this.f368435e, this.f368436f, (String) this.f368437g.f292782d, (kq) this.f368438h.f292782d);
        m0 m0Var = this.f368434d;
        i8 i8Var = this.f368435e;
        nx4.c cVar = this.f368439i;
        m0Var.R(it, i8Var, cVar.r(), cVar.B(), this.f368439i, this.f368434d);
        return oh5.f0.f319900a;
    }
}
