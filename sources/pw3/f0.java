package pw3;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class f0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f331457d;

    /* renamed from: e */
    public final /* synthetic */ mt3.o0 f331458e;

    /* renamed from: f */
    public final /* synthetic */ String f331459f;

    /* renamed from: g */
    public final /* synthetic */ int f331460g;

    /* renamed from: h */
    public final /* synthetic */ int f331461h;

    /* renamed from: i */
    public final /* synthetic */ String f331462i;

    /* renamed from: m */
    public final /* synthetic */ String f331463m;

    /* renamed from: n */
    public final /* synthetic */ Context f331464n;

    /* renamed from: o */
    public final /* synthetic */ Intent f331465o;

    /* renamed from: p */
    public final /* synthetic */ String f331466p;

    public f0(String str, mt3.o0 o0Var, String str2, int i16, int i17, String str3, String str4, Context context, Intent intent, String str5) {
        this.f331457d = str;
        this.f331458e = o0Var;
        this.f331459f = str2;
        this.f331460g = i16;
        this.f331461h = i17;
        this.f331462i = str3;
        this.f331463m = str4;
        this.f331464n = context;
        this.f331465o = intent;
        this.f331466p = str5;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.data.SnsAdUtil$1");
        String str = this.f331457d;
        mt3.o0 o0Var = this.f331458e;
        c cVar = new c(str, o0Var.f306769e, o0Var.f306770f, this.f331459f, o0Var.f306771g, o0Var.f306772h, o0Var.f306773i);
        if (this.f331460g == 1) {
            cVar.b(4);
        } else {
            cVar.b(1);
        }
        int i16 = o0Var.f306774j;
        if (i16 == 106) {
            cVar.c(i16);
        }
        if (o0Var.f306774j != 106) {
            nr3.z.k(cVar);
        }
        if (this.f331461h != 2) {
            b0.e(this.f331462i, this.f331463m, 0, 2, this.f331457d, this.f331459f, this.f331460g);
            nr3.z.j(cVar);
        }
        ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ka(this.f331464n, this.f331465o, this.f331466p, this.f331461h, new e0(this, cVar), null);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.data.SnsAdUtil$1");
    }
}
