package vj1;

import com.tencent.mm.pluginsdk.ui.r1;
import com.tencent.mm.pluginsdk.ui.t1;

/* loaded from: classes9.dex */
public final class f implements r1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f383369a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t1 f383370b;

    public f(String str, t1 t1Var) {
        this.f383369a = str;
        this.f383370b = t1Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.r1
    public final boolean U(String str) {
        if (!kotlin.jvm.internal.o.b(this.f383369a, str)) {
            return true;
        }
        t1 t1Var = this.f383370b;
        t1.f180879q.d(t1Var.f180889p);
        t1Var.f180888o = null;
        return true;
    }
}
