package wd2;

import com.tencent.mm.plugin.finder.assist.q9;

/* loaded from: classes2.dex */
public final class b6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d6 f390807d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f390808e;

    public b6(d6 d6Var, String str) {
        this.f390807d = d6Var;
        this.f390808e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((q9) ((oh5.n) this.f390807d.f390841m).getValue()).a(this.f390808e);
    }
}
