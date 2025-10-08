package tz4;

import android.content.res.Resources;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.viewitems.cq;

/* loaded from: classes7.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i8 f368451d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ nx4.c f368452e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(i8 i8Var, nx4.c cVar) {
        super(1);
        this.f368451d = i8Var;
        this.f368452e = cVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        cq it = (cq) obj;
        kotlin.jvm.internal.o.g(it, "it");
        cq.b(this.f368451d, it, this.f368452e, Boolean.FALSE);
        return oh5.f0.f319900a;
    }
}
