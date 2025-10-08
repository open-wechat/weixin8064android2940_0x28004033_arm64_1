package mf2;

import com.tencent.mm.plugin.finder.member.ui.FinderMemberSearchUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import wq4.am2;

/* loaded from: classes9.dex */
public final class i0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f304788d;

    /* renamed from: e, reason: collision with root package name */
    public int f304789e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderMemberSearchUI f304790f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f304791g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f304792h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(FinderMemberSearchUI finderMemberSearchUI, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f304790f = finderMemberSearchUI;
        this.f304791g = str;
        this.f304792h = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i0(this.f304790f, this.f304791g, this.f304792h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objT6;
        Object obj2;
        Throwable thM314exceptionOrNullimpl;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f304789e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            FinderMemberSearchUI finderMemberSearchUI = this.f304790f;
            String str = this.f304791g;
            this.f304789e = 1;
            objT6 = FinderMemberSearchUI.T6(finderMemberSearchUI, str, this);
            if (objT6 == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj2 = this.f304788d;
                ResultKt.throwOnFailure(obj);
                objT6 = obj2;
                thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objT6);
                if (thM314exceptionOrNullimpl != null && (thM314exceptionOrNullimpl instanceof ch0.j)) {
                    StringBuilder sb6 = new StringBuilder("request CgiGetFinderSearchMemberZone fail, errType=");
                    ch0.j jVar = (ch0.j) thM314exceptionOrNullimpl;
                    sb6.append(jVar.f23797e);
                    sb6.append(" errCode=");
                    sb6.append(jVar.f23798f);
                    sb6.append(" fail:");
                    sb6.append(jVar.f23799g);
                    m2.e("Finder.FinderMemberSearchUI", sb6.toString(), null);
                }
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
            objT6 = ((Result) obj).getValue();
        }
        String str2 = this.f304792h;
        FinderMemberSearchUI finderMemberSearchUI2 = this.f304790f;
        String str3 = this.f304791g;
        if (Result.m318isSuccessimpl(objT6)) {
            am2 am2Var = (am2) objT6;
            if (kotlin.jvm.internal.o.b(str2, finderMemberSearchUI2.B)) {
                finderMemberSearchUI2.C = am2Var.f394898e;
                int i17 = am2Var.f394899f;
                finderMemberSearchUI2.D = i17;
                m2.j("Finder.FinderMemberSearchUI", "set continueFlag " + i17, null);
                m2.j("Finder.FinderMemberSearchUI", "request CgiGetFinderSearchMemberZone success, data: " + am2Var.f394897d.size() + ", lastBuffer: " + finderMemberSearchUI2.C + ", continueFlag: " + finderMemberSearchUI2.D, null);
                List listU6 = FinderMemberSearchUI.U6(finderMemberSearchUI2, am2Var);
                kotlinx.coroutines.o0 o0Var = p1.f293214a;
                f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
                h0 h0Var = new h0(finderMemberSearchUI2, listU6, null);
                this.f304788d = objT6;
                this.f304789e = 2;
                if (kotlinx.coroutines.l.g(f3Var, h0Var, this) == aVar) {
                    return aVar;
                }
                obj2 = objT6;
                objT6 = obj2;
            } else {
                m2.j("Finder.FinderMemberSearchUI", "refresh query not match query " + str3 + " curQuery " + finderMemberSearchUI2.A, null);
            }
        }
        thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objT6);
        if (thM314exceptionOrNullimpl != null) {
            StringBuilder sb62 = new StringBuilder("request CgiGetFinderSearchMemberZone fail, errType=");
            ch0.j jVar2 = (ch0.j) thM314exceptionOrNullimpl;
            sb62.append(jVar2.f23797e);
            sb62.append(" errCode=");
            sb62.append(jVar2.f23798f);
            sb62.append(" fail:");
            sb62.append(jVar2.f23799g);
            m2.e("Finder.FinderMemberSearchUI", sb62.toString(), null);
        }
        return oh5.f0.f319900a;
    }
}
