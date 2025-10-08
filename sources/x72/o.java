package x72;

import android.content.Context;
import com.tencent.mm.plugin.finder.live.view.k0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.nk;
import h21.a2;
import h21.z1;
import j11.w0;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;
import qb2.d4;
import wq4.kp0;
import x52.nl;
import zd2.v0;

/* loaded from: classes3.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f421232d;

    /* renamed from: e */
    public final /* synthetic */ tb2.e f421233e;

    /* renamed from: f */
    public final /* synthetic */ Context f421234f;

    /* renamed from: g */
    public final /* synthetic */ k0 f421235g;

    /* renamed from: h */
    public final /* synthetic */ kp0 f421236h;

    /* renamed from: i */
    public final /* synthetic */ String f421237i;

    /* renamed from: m */
    public final /* synthetic */ String f421238m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(tb2.e eVar, Context context, k0 k0Var, kp0 kp0Var, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f421233e = eVar;
        this.f421234f = context;
        this.f421235g = k0Var;
        this.f421236h = kp0Var;
        this.f421237i = str;
        this.f421238m = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o(this.f421233e, this.f421234f, this.f421235g, this.f421236h, this.f421237i, this.f421238m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f421232d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            boolean zY3 = ((v0) this.f421233e.a(v0.class)).Y3();
            o0 o0Var = p1.f293216c;
            n nVar = new n(zY3, this.f421235g, null);
            this.f421232d = 1;
            obj = kotlinx.coroutines.l.g(o0Var, nVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        String str = (String) obj;
        w0 w0Var = new w0();
        kp0 kp0Var = this.f421236h;
        String str2 = this.f421237i;
        String str3 = this.f421238m;
        tb2.e eVar = this.f421233e;
        String string = kp0Var.getString(0);
        String string2 = kp0Var.getString(1);
        w0Var.f275952b = string;
        w0Var.f275960f = string2;
        w0Var.f275967k = 1205;
        com.tencent.mm.plugin.appbrand.config.k kVar = new com.tencent.mm.plugin.appbrand.config.k();
        float f16 = nk.b(a3.f181960a).y;
        if (a3.f181964e.getConfiguration().orientation == 2) {
            f16 = nk.b(a3.f181960a).x;
        }
        kVar.f73099b = (int) ((nl.f420402a.n() / 100.0f) * f16);
        kVar.f73103f = z1.f258424d;
        kVar.f73111n = false;
        kVar.f73108k = a2.f258102f;
        w0Var.G = kVar.a();
        w0Var.f275965i = new m(str2, str3, eVar, str);
        d4.f334257a.o(this.f421234f, this.f421233e, w0Var, this.f421235g);
        return f0.f319900a;
    }
}
