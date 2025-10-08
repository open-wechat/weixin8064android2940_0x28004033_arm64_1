package q23;

import com.tencent.mm.sdk.platformtools.a3;
import tw4.u7;

/* loaded from: classes.dex */
public final class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f332614d;

    public l(String str) {
        this.f332614d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u7.makeText(a3.f181960a, "frame capture succeed", 1).show();
        com.tencent.mm.sdk.platformtools.b0.e("cpu profile path: " + this.f332614d);
    }
}
