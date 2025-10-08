package sc1;

import com.tencent.mm.modelbase.c3;
import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import kotlin.coroutines.Continuation;
import wq4.e07;
import wq4.f07;

/* loaded from: classes4.dex */
public final class t {

    /* renamed from: a */
    public static final t f354729a = new t();

    public static Object a(t tVar, int i16, int i17, Continuation continuation, int i18, Object obj) {
        if ((i18 & 1) != 0) {
            i16 = Integer.MAX_VALUE;
        }
        if ((i18 & 2) != 0) {
            i17 = 32;
        }
        tVar.getClass();
        m2.j("MicroMsg.CgiWxaAppGetUserAuthorizeScopeList", "doFetch, updateTime: " + i16 + ", maxFetchCount: " + i17, null);
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        WeakReference weakReference = new WeakReference(rVar);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxaapp_getuserauthorizescopelist";
        lVar.f66577d = 5046;
        e07 e07Var = new e07();
        e07Var.f397825d = i16;
        e07Var.f397826e = i17;
        lVar.f66574a = e07Var;
        lVar.f66575b = new f07();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        final r rVar2 = new r(weakReference);
        rVar.l(new q(c3.e(oVarA, new h3(rVar2) { // from class: sc1.s

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ di5.s f354728d;

            {
                kotlin.jvm.internal.o.g(rVar2, "function");
                this.f354728d = rVar2;
            }

            @Override // com.tencent.mm.modelbase.h3
            public final /* synthetic */ int callback(int i19, int i26, String str, com.tencent.mm.modelbase.o oVar, n1 n1Var) {
                return ((Number) this.f354728d.v(Integer.valueOf(i19), Integer.valueOf(i26), str, oVar, n1Var)).intValue();
            }
        }, false, null)));
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }
}
