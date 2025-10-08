package t32;

import java.util.Map;

/* loaded from: classes7.dex */
public final class d1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ r1 f360414d;

    /* renamed from: e */
    public final /* synthetic */ String f360415e;

    /* renamed from: f */
    public final /* synthetic */ Map f360416f;

    /* renamed from: g */
    public final /* synthetic */ com.tencent.mm.modelbase.p0 f360417g;

    public d1(r1 r1Var, String str, Map map, com.tencent.mm.modelbase.p0 p0Var) {
        this.f360414d = r1Var;
        this.f360415e = str;
        this.f360416f = map;
        this.f360417g = p0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f360414d.k(this.f360415e, this.f360416f, this.f360417g, "4");
    }
}
