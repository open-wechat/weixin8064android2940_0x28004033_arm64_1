package b51;

import android.content.Context;
import android.content.res.Resources;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.j9;
import com.tencent.mm.plugin.appbrand.k9;
import com.tencent.mm.plugin.report.service.g0;
import java.util.concurrent.atomic.AtomicBoolean;
import l90.e;
import m90.h;
import qi1.d;

/* loaded from: classes8.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ AtomicBoolean f12621d;

    /* renamed from: e */
    public final /* synthetic */ Context f12622e;

    /* renamed from: f */
    public final /* synthetic */ j9 f12623f;

    /* renamed from: g */
    public final /* synthetic */ int f12624g;

    /* renamed from: h */
    public final /* synthetic */ int f12625h;

    /* renamed from: i */
    public final /* synthetic */ int f12626i;

    /* renamed from: m */
    public final /* synthetic */ boolean f12627m;

    public b(c cVar, AtomicBoolean atomicBoolean, Context context, j9 j9Var, int i16, int i17, int i18, boolean z16) {
        this.f12621d = atomicBoolean;
        this.f12622e = context;
        this.f12623f = j9Var;
        this.f12624g = i16;
        this.f12625h = i17;
        this.f12626i = i18;
        this.f12627m = z16;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        int i16 = this.f12624g;
        Context context = this.f12622e;
        j9 j9Var = this.f12623f;
        boolean zA = k9.a(context, j9Var, i16, false);
        AtomicBoolean atomicBoolean = this.f12621d;
        atomicBoolean.set(zA);
        if (atomicBoolean.get()) {
            g0.INSTANCE.idkeyStat(443L, 1L, 1L, false);
        }
        if (context == null || !atomicBoolean.get()) {
            return;
        }
        h hVar = (h) n0.c(h.class);
        Context context2 = this.f12622e;
        int i17 = this.f12625h;
        int i18 = this.f12626i;
        boolean z16 = this.f12627m;
        String str = j9Var.f74066d;
        ((e) hVar).getClass();
        d.h(context2, i17, i18, z16, str, true);
    }
}
