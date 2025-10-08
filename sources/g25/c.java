package g25;

import b45.u5;
import nt0.u6;
import p53.s1;
import rd5.t0;

/* loaded from: classes3.dex */
public final class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String[] f235311d;

    /* renamed from: e */
    public final /* synthetic */ f f235312e;

    /* renamed from: f */
    public final /* synthetic */ l43.k f235313f;

    /* renamed from: g */
    public final /* synthetic */ String f235314g;

    /* renamed from: h */
    public final /* synthetic */ Runnable f235315h;

    public c(String[] strArr, f fVar, l43.k kVar, String str, Runnable runnable) {
        this.f235311d = strArr;
        this.f235312e = fVar;
        this.f235313f = kVar;
        this.f235314g = str;
        this.f235315h = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (String str : this.f235311d) {
            ((u5) s1.a()).ya(this.f235312e.getActivity(), str, this.f235313f.f(), 0, "", "", new u6());
            ((u5) s1.a()).ma(this.f235314g, str);
        }
        ((t0) t0.f344539d).B(new b(this.f235315h, this.f235312e));
    }
}
