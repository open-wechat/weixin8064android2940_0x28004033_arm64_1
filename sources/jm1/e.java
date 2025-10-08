package jm1;

import com.tencent.mm.storage.y2;
import oh5.f0;
import rg0.j1;
import wq4.n93;

/* loaded from: classes4.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n93 f281035d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(n93 n93Var) {
        super(0);
        this.f281035d = n93Var;
    }

    @Override // di5.a
    public Object invoke() {
        byte[] byteArray = this.f281035d.toByteArray();
        kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
        j1.u().d().x(y2.USERINFO_CARD_HOME_PAGE_V3_STRING_SYNC, new String(byteArray, wk5.c.f393262c));
        return f0.f319900a;
    }
}
