package j61;

import com.tencent.mm.plugin.appbrand.page.g3;
import com.tencent.mm.plugin.appbrand.page.i4;

/* loaded from: classes8.dex */
public class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f277512d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f277513e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f277514f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j0 f277515g;

    public i0(j0 j0Var, com.tencent.mm.plugin.appbrand.y yVar, String str, int i16) {
        this.f277515g = j0Var;
        this.f277512d = yVar;
        this.f277513e = str;
        this.f277514f = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.appbrand.y yVar = this.f277512d;
        g3 g3VarD0 = yVar.getRuntime().d0();
        g3VarD0.getClass();
        g3VarD0.d0(new i4(g3VarD0, this.f277513e, false));
        yVar.a(this.f277514f, this.f277515g.o("ok"));
    }
}
