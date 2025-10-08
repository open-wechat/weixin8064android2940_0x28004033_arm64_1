package rg0;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.File;

/* loaded from: classes6.dex */
public class g1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f345493d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f345494e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f345495f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f345496g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h1 f345497h;

    public g1(h1 h1Var, int i16, String str, String str2, String str3) {
        this.f345497h = h1Var;
        this.f345493d = i16;
        this.f345494e = str;
        this.f345495f = str2;
        this.f345496g = str3;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            m2.e("MicroMsg.FindOutDataDisappeared", "Found private data disappeared! (%s)", Integer.valueOf(this.f345493d));
            m2.e("MicroMsg.FindOutDataDisappeared", "Current private storage usage: %s", this.f345494e);
            m2.e("MicroMsg.FindOutDataDisappeared", "Previous private storage usage: %s", this.f345495f);
            h1 h1Var = this.f345497h;
            String str = this.f345496g;
            h1Var.getClass();
            h1Var.a(new File(vj0.b.Y()));
            h1Var.a(new File(vj0.b.e()));
            h1Var.a(new File(vj0.b.e(), str));
            d1.a();
        } catch (Throwable th6) {
            m2.n("MicroMsg.FindOutDataDisappeared", th6, "", new Object[0]);
        }
    }
}
