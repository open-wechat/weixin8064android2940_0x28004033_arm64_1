package uc1;

import com.tencent.mm.modelbase.c3;
import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.sdk.platformtools.m2;
import di5.s;
import java.lang.ref.WeakReference;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.r;
import wq4.g07;
import wq4.h07;

/* loaded from: classes4.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public static final j f372054a = new j();

    public static Object a(j jVar, String str, int i16, int i17, Continuation continuation, int i18, Object obj) {
        if ((i18 & 2) != 0) {
            i16 = Integer.MAX_VALUE;
        }
        if ((i18 & 4) != 0) {
            i17 = 32;
        }
        jVar.getClass();
        m2.j("MicroMsg.CgiWxaAppGetPrivacyUseRecord", "doFetch, appUsername: " + str + ", updateTime: " + i16 + ", maxFetchCount: " + i17, null);
        r rVar = new r(uh5.f.b(continuation), 1);
        rVar.j();
        WeakReference weakReference = new WeakReference(rVar);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxaapp_getwxauseuserinforecordlist";
        lVar.f66577d = 2690;
        g07 g07Var = new g07();
        g07Var.f399554d = str;
        g07Var.f399555e = i16;
        g07Var.f399556f = i17;
        lVar.f66574a = g07Var;
        lVar.f66575b = new h07();
        o oVarA = lVar.a();
        final h hVar = new h(weakReference);
        rVar.l(new g(c3.e(oVarA, new h3(hVar) { // from class: uc1.i

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ s f372053d;

            {
                kotlin.jvm.internal.o.g(hVar, "function");
                this.f372053d = hVar;
            }

            @Override // com.tencent.mm.modelbase.h3
            public final /* synthetic */ int callback(int i19, int i26, String str2, o oVar, n1 n1Var) {
                return ((Number) this.f372053d.v(Integer.valueOf(i19), Integer.valueOf(i26), str2, oVar, n1Var)).intValue();
            }
        }, false, null)));
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }
}
