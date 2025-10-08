package v32;

import android.content.Intent;
import c75.s0;
import com.tencent.mm.plugin.finder.convert.xe;
import d15.v;
import kotlin.jvm.internal.q;
import oh5.f0;
import sf2.j5;

/* loaded from: classes2.dex */
public final class m extends q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f378018d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xe f378019e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s0 f378020f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Intent intent, xe xeVar, s0 s0Var) {
        super(3);
        this.f378018d = intent;
        this.f378019e = xeVar;
        this.f378020f = s0Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Intent it = (Intent) obj3;
        kotlin.jvm.internal.o.g((v) obj2, "<anonymous parameter 1>");
        kotlin.jvm.internal.o.g(it, "it");
        Intent intent = this.f378018d;
        intent.putExtras(it);
        s0 s0Var = this.f378020f;
        Object obj4 = s0Var.f20435i;
        kotlin.jvm.internal.o.f(obj4, "getAssociatedObject(...)");
        this.f378019e.J1((j5) obj4, s0Var, zBooleanValue, intent);
        return f0.f319900a;
    }
}
