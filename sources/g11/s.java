package g11;

import com.tencent.mm.plugin.appbrand.fc;
import com.tencent.mm.plugin.appbrand.jsapi.m5;

/* loaded from: classes8.dex */
public class s implements fc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m5 f235079a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f235080b;

    public s(r rVar, m5 m5Var) {
        this.f235080b = rVar;
        this.f235079a = m5Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.fc
    public void a(com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var, oh5.l lVar, String str) {
        if (c0Var == null) {
            return;
        }
        this.f235079a.p(this.f235080b).n(c0Var);
    }
}
