package hw2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import nt0.y7;
import ph5.n0;

/* loaded from: classes7.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f265403d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f265404e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f265405f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y7 f265406g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(Map map, String str, kotlin.jvm.internal.h0 h0Var, y7 y7Var) {
        super(0);
        this.f265403d = map;
        this.f265404e = str;
        this.f265405f = h0Var;
        this.f265406g = y7Var;
    }

    @Override // di5.a
    public Object invoke() {
        dw2.u uVar = (dw2.u) n0.W(this.f265403d.values());
        boolean z16 = uVar != null ? ((m) uVar).B : false;
        StringBuilder sb6 = new StringBuilder("[getContact] callback! succ=");
        sb6.append(z16);
        sb6.append(", username=");
        String str = this.f265404e;
        sb6.append(str);
        sb6.append(" talker=");
        sb6.append((String) this.f265405f.f292782d);
        m2.j("GameLife.GetContactInterceptor", sb6.toString(), null);
        y7 y7Var = this.f265406g;
        if (y7Var != null) {
            y7Var.a(str, z16);
        }
        return oh5.f0.f319900a;
    }
}
