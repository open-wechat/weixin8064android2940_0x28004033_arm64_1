package xw4;

import nt0.n8;

/* loaded from: classes7.dex */
public class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f428019d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e0 f428020e;

    public c0(e0 e0Var, String str) {
        this.f428020e = e0Var;
        this.f428019d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        e0 e0Var = this.f428020e;
        String str = e0Var.f428031f;
        String str2 = this.f428019d;
        if (str2.equals(str)) {
            n8.e().g(new cu0.e0(e0Var.f428029d, str2, 0, null));
        }
    }
}
