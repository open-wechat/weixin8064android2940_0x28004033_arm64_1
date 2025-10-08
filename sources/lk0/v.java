package lk0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Collection;
import java.util.Iterator;
import oh5.f0;
import ph5.n0;
import pk0.j0;
import pk0.k0;
import pk0.l0;

/* loaded from: classes8.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f298574d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(a0 a0Var) {
        super(0);
        this.f298574d = a0Var;
    }

    @Override // di5.a
    public Object invoke() {
        l0 l0Var;
        m2.j("MicroMsg.MagicSclBizFlutterPluginBase.SCL.MBFlutter", "onDestroy", null);
        a0 a0Var = this.f298574d;
        j0 j0VarN = a0Var.n();
        if (j0VarN != null && (l0Var = j0VarN.f327890m) != null) {
            Collection collectionValues = l0Var.f327920a.values();
            kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
            Iterator it = n0.Q0(collectionValues).iterator();
            while (it.hasNext()) {
                a0Var.j((k0) it.next());
            }
        }
        return f0.f319900a;
    }
}
