package d62;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import ld2.t;
import oh5.f0;
import ph5.n0;
import wq4.kg1;
import zd2.e0;

/* loaded from: classes.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f208361d;

    /* renamed from: e */
    public final /* synthetic */ h f208362e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(ArrayList arrayList, h hVar, Continuation continuation) {
        super(2, continuation);
        this.f208361d = arrayList;
        this.f208362e = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f208361d, this.f208362e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        f fVar = (f) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        fVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        String str = (String) n0.g0(this.f208361d);
        kotlin.jvm.internal.o.d(str);
        h hVar = this.f208362e;
        kg1 kg1Var = (kg1) ((e0) hVar.P0(e0.class)).f443734m.getValue();
        if (kotlin.jvm.internal.o.b(kg1Var != null ? kg1Var.getString(1) : null, str)) {
            m2.j("Finder.FinderLiveBoxGroupHintPlugin", "share to same group, do nothing", null);
        } else {
            t tVar = t.f297797a;
            if (tVar.h(str) || tVar.i(str)) {
                m2.j("Finder.FinderLiveBoxGroupHintPlugin", "share to invalid group, do nothing", null);
            } else {
                o0 o0Var = p1.f293214a;
                kotlinx.coroutines.l.d(y0.a(b0.f293133a), null, null, new g(hVar, str, null), 3, null);
            }
        }
        return f0.f319900a;
    }
}
