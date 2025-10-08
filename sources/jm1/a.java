package jm1;

import com.tencent.mm.storage.y2;
import oh5.f0;
import rg0.j1;
import wq4.r43;

/* loaded from: classes4.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ r43 f281031d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(r43 r43Var) {
        super(0);
        this.f281031d = r43Var;
    }

    @Override // di5.a
    public Object invoke() {
        byte[] byteArray = this.f281031d.toByteArray();
        kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
        j1.u().d().x(y2.USERINFO_CARD_COUPON_GIFT_LIST_STRING_SYNC, new String(byteArray, wk5.c.f393262c));
        return f0.f319900a;
    }
}
