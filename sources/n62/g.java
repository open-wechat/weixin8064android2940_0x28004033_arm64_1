package n62;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import di5.p;
import k92.i;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import md2.k4;
import oh5.f0;
import rj.k;
import vh5.l;
import wq4.l00;
import zd2.j0;
import zd2.l0;

/* loaded from: classes3.dex */
public final class g extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f309157d;

    /* renamed from: e, reason: collision with root package name */
    public Object f309158e;

    /* renamed from: f, reason: collision with root package name */
    public int f309159f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h f309160g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ j0 f309161h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, j0 j0Var, Continuation continuation) {
        super(2, continuation);
        this.f309160g = hVar;
        this.f309161h = j0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f309160g, this.f309161h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        l00 l00Var;
        String strA3;
        Object objA;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f309159f;
        f0 f0Var = f0.f319900a;
        h hVar = this.f309160g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            boolean zV0 = hVar.v0();
            j0 j0Var = this.f309161h;
            l00Var = zV0 ? (l00) j0Var.f443848a.getCustom(3) : (l00) j0Var.f443848a.getCustom(4);
            strA3 = ((l0) hVar.P0(l0.class)).A3(l00Var);
            if ((strA3 == null || strA3.length() == 0) || l00Var == null) {
                m2.e("FinderLiveCheerAnimationPlugin", "getPagPath error : " + strA3 + " resource: " + l00Var, null);
                return f0Var;
            }
            String strE = k.e(strA3);
            if (w6.k(strA3) && !o.b(l00Var.getString(1), strE)) {
                m2.j("FinderLiveCheerAnimationPlugin", "showCheerAnimation delete file, md5 not match, tempMd5: " + strE, null);
                w6.h(strA3);
            }
            k92.l lVar = k92.l.f287819a;
            String string = l00Var.getString(0);
            if (string == null) {
                string = "";
            }
            this.f309157d = l00Var;
            this.f309158e = strA3;
            this.f309159f = 1;
            objA = lVar.a(string, strA3, this);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 == 2) {
                    ResultKt.throwOnFailure(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            strA3 = (String) this.f309158e;
            l00Var = (l00) this.f309157d;
            ResultKt.throwOnFailure(obj);
            objA = obj;
        }
        String str = strA3;
        l00 l00Var2 = l00Var;
        i iVar = (i) objA;
        String strE2 = k.e(str);
        StringBuilder sb6 = new StringBuilder("showCheerAnimation load pag isAnchorLive: ");
        sb6.append(k4.f304092a.A1());
        sb6.append(" resource: ");
        o.g(l00Var2, "<this>");
        sb6.append("url: " + l00Var2.getString(0) + " duration: " + l00Var2.getLong(2) + " md5: " + l00Var2.getString(1));
        sb6.append(" md5: ");
        sb6.append(strE2);
        sb6.append(" result: ");
        sb6.append(iVar);
        sb6.append(" getVisible: ");
        sb6.append(hVar.u0());
        m2.j("FinderLiveCheerAnimationPlugin", sb6.toString(), null);
        o0 o0Var = p1.f293214a;
        f3 f3Var = b0.f293133a;
        f fVar = new f(iVar, l00Var2, strE2, this.f309160g, str, this.f309161h, null);
        this.f309157d = null;
        this.f309158e = null;
        this.f309159f = 2;
        return kotlinx.coroutines.l.g(f3Var, fVar, this) == aVar ? aVar : f0Var;
    }
}
