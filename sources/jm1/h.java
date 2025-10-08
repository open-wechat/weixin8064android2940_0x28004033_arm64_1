package jm1;

import com.tencent.mm.storage.y2;
import oh5.f0;
import rg0.j1;
import wq4.yr;

/* loaded from: classes4.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yr f281038d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(yr yrVar) {
        super(0);
        this.f281038d = yrVar;
    }

    @Override // di5.a
    public Object invoke() {
        byte[] byteArray = this.f281038d.toByteArray();
        kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
        j1.u().d().x(y2.USERINFO_CARD_VIPCARD_SORTINFO_STRING_SYNC, new String(byteArray, wk5.c.f393262c));
        return f0.f319900a;
    }
}
