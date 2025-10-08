package b31;

import com.tencent.mm.plugin.appbrand.jsruntime.d0;
import com.tencent.mm.plugin.appbrand.report.j0;
import com.tencent.mm.plugin.appbrand.task.v0;

/* loaded from: classes8.dex */
public class c implements d0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f11504a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f11505b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f11506c;

    public c(a aVar, boolean z16, String str) {
        this.f11506c = aVar;
        this.f11504a = z16;
        this.f11505b = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.d0
    public void a() {
        com.tencent.mm.plugin.appbrand.report.quality.c.f83077a.l(this.f11504a ? v0.WAGAME : null, this.f11505b, this.f11506c.R, j0.MMV8);
    }
}
