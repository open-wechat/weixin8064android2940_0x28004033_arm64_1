package da1;

import com.tencent.mm.pointers.PBool;
import wd1.a2;
import wd1.g1;

/* loaded from: classes8.dex */
public class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PBool f209404d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zc1.e0 f209405e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ zc1.e0 f209406f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f0 f209407g;

    public u(f0 f0Var, PBool pBool, zc1.e0 e0Var, zc1.e0 e0Var2) {
        this.f209407g = f0Var;
        this.f209404d = pBool;
        this.f209405e = e0Var;
        this.f209406f = e0Var2;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f209404d.value) {
            return;
        }
        k kVar = new k();
        s sVar = new s(this);
        kVar.f209394g = sVar;
        a2 a2Var = kVar.f209393f;
        if (a2Var != null) {
            ((g1) a2Var).setOnCancelListener(sVar);
        }
        kVar.f209391d = new t(this);
        kVar.b(this.f209407g.f209383f);
        this.f209406f.f443487a = kVar;
    }
}
