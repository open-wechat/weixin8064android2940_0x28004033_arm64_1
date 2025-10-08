package wk4;

import com.tencent.mm.pluginsdk.model.app.s4;
import nt0.n8;

/* loaded from: classes7.dex */
public class o0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f393235d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.pluginsdk.model.app.d f393236e;

    public o0(q0 q0Var, String str, com.tencent.mm.pluginsdk.model.app.d dVar) {
        this.f393235d = str;
        this.f393236e = dVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        n8.e().g(new s4(this.f393235d, this.f393236e));
    }
}
