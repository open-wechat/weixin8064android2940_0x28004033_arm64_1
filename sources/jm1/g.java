package jm1;

import com.tencent.mm.storage.y2;
import oh5.f0;
import rg0.j1;
import wq4.h93;

/* loaded from: classes4.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h93 f281037d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h93 h93Var) {
        super(0);
        this.f281037d = h93Var;
    }

    @Override // di5.a
    public Object invoke() {
        byte[] byteArray = this.f281037d.toByteArray();
        kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
        j1.u().d().x(y2.USERINFO_CARD_VIPCARD_LIST_STRING_SYNC, new String(byteArray, wk5.c.f393262c));
        return f0.f319900a;
    }
}
