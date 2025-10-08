package ju2;

import com.tencent.mm.pluginsdk.ui.r1;
import com.tencent.mm.pluginsdk.ui.t1;

/* loaded from: classes9.dex */
public class f implements r1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f284306a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t1 f284307b;

    public f(g gVar, String str, t1 t1Var) {
        this.f284306a = str;
        this.f284307b = t1Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.r1
    public boolean U(String str) {
        if (!this.f284306a.equals(str)) {
            return true;
        }
        t1 t1Var = this.f284307b;
        t1.f180879q.d(t1Var.f180889p);
        t1Var.f180888o = null;
        return true;
    }
}
