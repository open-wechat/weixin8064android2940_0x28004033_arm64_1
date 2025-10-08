package dd2;

import com.tencent.mm.sdk.platformtools.m2;
import ht4.y0;
import oh5.f0;

/* loaded from: classes7.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f210264d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0 f210265e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(String str, y0 y0Var) {
        super(0);
        this.f210264d = str;
        this.f210265e = y0Var;
    }

    @Override // di5.a
    public Object invoke() {
        n nVar = v.f210266e;
        StringBuilder sb6 = new StringBuilder("notifyConversationChanged ");
        String str = this.f210264d;
        sb6.append(str);
        m2.j("Finder.FinderLiveTipsBarStorage", sb6.toString(), null);
        y0 y0Var = this.f210265e;
        y0Var.b(3, y0Var, str);
        return f0.f319900a;
    }
}
