package ko1;

import android.content.Intent;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanCacheUI;
import java.util.Iterator;
import java.util.List;
import tw4.u7;

/* loaded from: classes.dex */
public final class e2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f291965d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f291966e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ byte[] f291967f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f291968g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ CleanCacheUI f291969h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f291970i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f291971m;

    public e2(com.tencent.mm.ui.widget.dialog.r3 r3Var, f0 f0Var, byte[] bArr, kotlin.jvm.internal.h0 h0Var, CleanCacheUI cleanCacheUI, long j16, boolean z16) {
        this.f291965d = r3Var;
        this.f291966e = f0Var;
        this.f291967f = bArr;
        this.f291968g = h0Var;
        this.f291969h = cleanCacheUI;
        this.f291970i = j16;
        this.f291971m = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j16;
        this.f291965d.dismiss();
        this.f291966e.d(false);
        byte[] bArr = this.f291967f;
        CleanCacheUI cleanCacheUI = this.f291969h;
        int length = bArr.length;
        int i16 = 0;
        int i17 = 0;
        while (true) {
            j16 = 0;
            if (i16 >= length) {
                break;
            }
            int i18 = i17 + 1;
            if (bArr[i16] != 127) {
                cleanCacheUI.f90300i[i17] = 0;
            }
            i16++;
            i17 = i18;
        }
        Object obj = this.f291968g.f292782d;
        if (obj != null) {
            long[] jArr = this.f291969h.f90300i;
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                j16 += ((j) it.next()).f292068c;
            }
            jArr[6] = j16;
            this.f291966e.g(3, (List) this.f291968g.f292782d);
        }
        this.f291966e.h(this.f291969h.f90300i);
        this.f291969h.f90301m.invoke();
        CleanCacheUI cleanCacheUI2 = this.f291969h;
        Intent intent = new Intent();
        intent.putExtra("tagsResult", this.f291969h.f90300i);
        cleanCacheUI2.setResult(-1, intent);
        ho1.j0 j0Var = ho1.k0.f263672p;
        String string = this.f291969h.getString(R.string.b8q, ho1.l0.b(this.f291970i));
        kotlin.jvm.internal.o.f(string, "getString(...)");
        if (!this.f291971m) {
            u7.h(this.f291969h, string);
            return;
        }
        CleanCacheUI cleanCacheUI3 = this.f291969h;
        cleanCacheUI3.getClass();
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(cleanCacheUI3);
        r1Var.g(string + '\n' + cleanCacheUI3.getString(R.string.b7s, 5));
        r1Var.a(false);
        r1Var.m(R.string.b7r);
        r1Var.e(new x1(cleanCacheUI3));
        r1Var.o();
        com.tencent.mm.ui.widget.dialog.g0 g0Var = r1Var.f198589c;
        y1 y1Var = new y1(g0Var, (TextView) g0Var.getContentView().findViewById(R.id.jlg), string, cleanCacheUI3);
        rd5.t0 t0Var = (rd5.t0) rd5.t0.f344539d;
        t0Var.getClass();
        t0Var.z(y1Var, 1000L, false);
    }
}
