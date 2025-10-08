package g11;

import com.tencent.mm.plugin.appbrand.ui.wc;

/* loaded from: classes8.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f235060d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f235061e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ wc f235062f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q f235063g;

    public l(q qVar, boolean z16, String str, wc wcVar) {
        this.f235063g = qVar;
        this.f235060d = z16;
        this.f235061e = str;
        this.f235062f = wcVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f235063g.a(this.f235060d, this.f235061e, this.f235062f);
    }
}
