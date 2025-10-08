package lx4;

import bv4.n0;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.storage.o3;
import di5.p;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import mx0.a0;
import mx0.b0;
import nt0.n8;
import oh5.f0;
import ox0.i2;
import vh5.l;
import x25.l0;
import x25.m;

/* loaded from: classes.dex */
public final class g extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f301301d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f301302e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l0 f301303f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i iVar, m mVar, l0 l0Var, Continuation continuation) {
        super(2, continuation);
        this.f301301d = iVar;
        this.f301302e = mVar;
        this.f301303f = l0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f301301d, this.f301302e, this.f301303f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        g gVar = (g) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        gVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        if (((LinkedList) ((o3) n8.b().r()).Q()).size() > 0) {
            String strMa = ((i2) ((b0) n0.c(b0.class))).ma("3552365301", "openim_acct_type_title", a0.TYPE_WORDING);
            LifecycleScope lifecycleScopeB3 = this.f301301d.B3();
            if (lifecycleScopeB3 != null) {
                o0 o0Var = p1.f293214a;
                kotlinx.coroutines.l.d(lifecycleScopeB3, kotlinx.coroutines.internal.b0.f293133a, null, new f(this.f301301d, this.f301302e, strMa, this.f301303f, null), 2, null);
            }
        }
        return f0.f319900a;
    }
}
