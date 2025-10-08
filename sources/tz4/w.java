package tz4;

import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.viewitems.cq;
import com.tencent.mm.ui.chatting.viewitems.dq;

/* loaded from: classes7.dex */
public final class w extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i8 f368515d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f368516e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ nx4.c f368517f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(i8 i8Var, kotlin.jvm.internal.h0 h0Var, nx4.c cVar) {
        super(1);
        this.f368515d = i8Var;
        this.f368516e = h0Var;
        this.f368517f = cVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        cq it = (cq) obj;
        kotlin.jvm.internal.o.g(it, "it");
        dq.d(this.f368515d, (d3) this.f368516e.f292782d, it, this.f368517f);
        return oh5.f0.f319900a;
    }
}
