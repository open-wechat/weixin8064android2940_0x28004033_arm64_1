package r44;

import ht4.o0;

/* loaded from: classes9.dex */
public final class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f342031d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f342032e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f342033f;

    public x(o0 o0Var, String str, String str2) {
        this.f342031d = o0Var;
        this.f342032e = str;
        this.f342033f = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o0 o0Var = this.f342031d;
        h54.b bVar = o0Var instanceof h54.b ? (h54.b) o0Var : null;
        if (bVar != null) {
            String str = this.f342032e;
            if (str == null) {
                str = "";
            }
            bVar.H3(str, -1, this.f342033f);
        }
    }
}
