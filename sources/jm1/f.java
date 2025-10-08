package jm1;

import com.tencent.mm.storage.y2;
import oh5.f0;
import rg0.j1;
import wq4.f93;

/* loaded from: classes4.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f93 f281036d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(f93 f93Var) {
        super(0);
        this.f281036d = f93Var;
    }

    @Override // di5.a
    public Object invoke() {
        byte[] byteArray = this.f281036d.toByteArray();
        kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
        j1.u().d().x(y2.USERINFO_CARD_MEMBER_CARD_HISTORY_STRING_SYNC, new String(byteArray, wk5.c.f393262c));
        return f0.f319900a;
    }
}
