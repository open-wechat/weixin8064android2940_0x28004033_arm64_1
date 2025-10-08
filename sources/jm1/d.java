package jm1;

import com.tencent.mm.storage.y2;
import oh5.f0;
import rg0.j1;
import wq4.yr;

/* loaded from: classes4.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ yr f281034d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(yr yrVar) {
        super(0);
        this.f281034d = yrVar;
    }

    @Override // di5.a
    public Object invoke() {
        byte[] byteArray = this.f281034d.toByteArray();
        kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
        j1.u().d().x(y2.USERINFO_CARD_COUPON_LIST_SORTINFO_STRING_SYNC, new String(byteArray, wk5.c.f393262c));
        return f0.f319900a;
    }
}
