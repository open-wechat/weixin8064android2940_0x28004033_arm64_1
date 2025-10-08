package gd0;

import bv4.n0;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z2;
import d05.u;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.r;
import kotlinx.coroutines.x0;
import oe2.d1;
import oe2.m1;
import oe2.p3;
import oe2.r4;
import oh5.f0;
import oh5.n;
import pp2.f5;
import vh5.l;
import wq4.q04;

/* loaded from: classes2.dex */
public final class g extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f237505d;

    /* renamed from: e, reason: collision with root package name */
    public int f237506e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f237507f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f237508g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f237509h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f237510i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(String str, String str2, String str3, String str4, Continuation continuation) {
        super(2, continuation);
        this.f237507f = str;
        this.f237508g = str2;
        this.f237509h = str3;
        this.f237510i = str4;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f237507f, this.f237508g, this.f237509h, this.f237510i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String strB;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f237506e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb6 = new StringBuilder("getImageFile(");
            String username = this.f237507f;
            sb6.append(username);
            sb6.append(", ");
            String str = this.f237508g;
            sb6.append(str);
            sb6.append(", ");
            String str2 = this.f237509h;
            sb6.append(str2);
            sb6.append(", ");
            String str3 = this.f237510i;
            sb6.append(str3);
            m2.j("MicroMsg.FinderDataSource", sb6.toString(), null);
            q04 q04Var = new q04();
            q04Var.set(9, z2.a(str));
            q04Var.set(0, str);
            q04Var.set(18, str2);
            q04Var.set(17, str3);
            q04Var.set(1, str);
            q04Var.set(19, str2);
            String string = q04Var.getString(1);
            if (string == null || (strB = z2.b(string.getBytes())) == null) {
                strB = "";
            }
            q04Var.set(46, strB);
            ((f5) n0.c(f5.class)).getClass();
            f40 f40Var = f40.f119621e;
            o.g(username, "username");
            d1 d1Var = new d1(q04Var, f40Var, username);
            this.f237505d = d1Var;
            this.f237506e = 1;
            r rVar = new r(uh5.f.b(this), 1);
            rVar.j();
            gj0.c cVarA = new m1((ij0.e) ((n) ((p3) ((r4) u.f207372a.e(f5.class).c(r4.class))).H).getValue()).a(d1Var);
            e eVar = new e(rVar);
            cVarA.getClass();
            cVarA.f247288g = eVar;
            cVarA.f247291j = new f(rVar);
            cVarA.d();
            obj = rVar.i();
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
