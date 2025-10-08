package qi1;

import android.content.Context;
import android.content.res.Resources;
import android.util.Pair;
import com.tencent.mm.sdk.platformtools.m2;
import tf3.a0;

/* loaded from: classes7.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f337257d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f337258e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Pair f337259f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f337260g;

    public i(p pVar, Context context, Pair pair, boolean z16) {
        this.f337257d = pVar;
        this.f337258e = context;
        this.f337259f = pair;
        this.f337260g = z16;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        try {
            a0 a0Var = ((tf3.m) this.f337257d).f364275a;
            c.c(a0Var.f364243d, a0Var.f364244e.h1(), true);
            Context context = this.f337258e;
            Pair pair = this.f337259f;
            d.h(context, ((Integer) pair.first).intValue(), ((Integer) pair.second).intValue(), this.f337260g, null, false);
        } catch (IllegalStateException e16) {
            m2.s("MicroMsg.ShortcutUtil", e16.toString(), null);
        }
    }
}
