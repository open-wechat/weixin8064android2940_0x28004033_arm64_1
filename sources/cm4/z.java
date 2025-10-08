package cm4;

import com.tencent.mm.plugin.wepkg.event.LiteInfoUpdateCompleteNotify;
import kotlin.jvm.internal.h0;
import rd5.t0;

/* loaded from: classes6.dex */
public final class z implements com.tencent.mm.plugin.wepkg.event.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f25369a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h0 f25370b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f25371c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f25372d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f25373e;

    public z(String str, h0 h0Var, kotlin.jvm.internal.c0 c0Var, j jVar, String str2) {
        this.f25369a = str;
        this.f25370b = h0Var;
        this.f25371c = c0Var;
        this.f25372d = jVar;
        this.f25373e = str2;
    }

    @Override // com.tencent.mm.plugin.wepkg.event.c
    public final void a(Object obj) {
        if ((obj instanceof LiteInfoUpdateCompleteNotify) && kotlin.jvm.internal.o.b(this.f25369a, ((LiteInfoUpdateCompleteNotify) obj).f178114d)) {
            com.tencent.mm.plugin.wepkg.event.h.b((com.tencent.mm.plugin.wepkg.event.c) this.f25370b.f292782d);
            d0 d0Var = d0.f25321a;
            Object obj2 = d0.f25322b;
            kotlin.jvm.internal.c0 c0Var = this.f25371c;
            j jVar = this.f25372d;
            String str = this.f25373e;
            synchronized (obj2) {
                if (!c0Var.f292771d) {
                    c0Var.f292771d = true;
                    jVar.onSuccess(str);
                }
            }
            ((t0) t0.f344539d).A("MicroMsg.WePkgUpdateManager");
        }
    }
}
