package tz4;

import android.content.res.Resources;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.viewitems.cq;

/* loaded from: classes7.dex */
public final class o extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i8 f368491d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ nx4.c f368492e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(i8 i8Var, nx4.c cVar) {
        super(1);
        this.f368491d = i8Var;
        this.f368492e = cVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        cq it = (cq) obj;
        kotlin.jvm.internal.o.g(it, "it");
        cq.b(this.f368491d, it, this.f368492e, Boolean.TRUE);
        return oh5.f0.f319900a;
    }
}
