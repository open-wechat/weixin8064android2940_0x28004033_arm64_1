package t42;

import com.tencent.thumbplayer.api.ITPPlayer;
import java.lang.reflect.Proxy;
import pp2.ma;
import wq4.mv0;

/* loaded from: classes2.dex */
public final class w0 implements ma {

    /* renamed from: d */
    public final /* synthetic */ ma f361330d;

    /* renamed from: e */
    public final /* synthetic */ f1 f361331e;

    /* renamed from: f */
    public final /* synthetic */ c75.s0 f361332f;

    /* renamed from: g */
    public final /* synthetic */ mv0 f361333g;

    public w0(f1 f1Var, c75.s0 s0Var, mv0 mv0Var) throws IllegalArgumentException {
        this.f361331e = f1Var;
        this.f361332f = s0Var;
        this.f361333g = mv0Var;
        if (!ma.class.isInterface()) {
            throw new IllegalArgumentException("T must be an interface".toString());
        }
        Object objNewProxyInstance = Proxy.newProxyInstance(ma.class.getClassLoader(), new Class[]{ma.class}, ah0.v.f3297b);
        if (objNewProxyInstance == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.tencent.mm.plugin.findersdk.api.IFinderVideoViewCallback");
        }
        this.f361330d = (ma) objNewProxyInstance;
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void F(String str, String str2) {
        ah0.v.V(new v0(this.f361331e, this.f361332f, this.f361333g));
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void H5(String str, String str2, Boolean bool) {
        f1 f1Var = this.f361331e;
        f1Var.getClass();
        s65.a1.f(new c1(f1Var, this.f361332f));
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void J(String str, String str2, int i16, int i17) {
        this.f361330d.J(str, str2, i16, i17);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void M(String str, String str2, String str3, int i16, int i17) {
        this.f361330d.M(str, str2, str3, i16, i17);
    }

    @Override // pp2.ma
    public void b3(int i16, int i17) {
        this.f361330d.b3(i16, i17);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void g2(String str, String str2, boolean z16) {
        f1 f1Var = this.f361331e;
        f1Var.getClass();
        s65.a1.f(new q(f1Var));
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void h(String str, String str2) {
        f1 f1Var = this.f361331e;
        f1Var.getClass();
        s65.a1.f(new q(f1Var));
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void i2(String str, String str2) {
        this.f361330d.i2(str, str2);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void k(String str, String str2) {
        this.f361330d.k(str, str2);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void n(String str, String str2) {
        this.f361330d.n(str, str2);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void onSeekComplete(ITPPlayer iTPPlayer) {
        this.f361330d.onSeekComplete(iTPPlayer);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void r3(String str, String str2, int i16, int i17, int i18) {
        this.f361330d.r3(str, str2, i16, i17, i18);
    }
}
