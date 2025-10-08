package qi2;

import com.tencent.mm.plugin.finder.playlist.a2;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.p1;
import sf2.q6;
import wq4.d51;

/* loaded from: classes2.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f337324d;

    /* renamed from: e, reason: collision with root package name */
    public int f337325e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f337326f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q6 f337327g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ FinderRefreshLayout f337328h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(l lVar, q6 q6Var, FinderRefreshLayout finderRefreshLayout, Continuation continuation) {
        super(2, continuation);
        this.f337326f = lVar;
        this.f337327g = q6Var;
        this.f337328h = finderRefreshLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f337326f, this.f337327g, this.f337328h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objB3;
        Object obj2;
        Throwable thM314exceptionOrNullimpl;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f337325e;
        l lVar = this.f337326f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f337325e = 1;
            objB3 = l.B3(lVar, this.f337327g, this);
            if (objB3 == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj2 = this.f337324d;
                ResultKt.throwOnFailure(obj);
                objB3 = obj2;
                thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objB3);
                if (thM314exceptionOrNullimpl != null && (thM314exceptionOrNullimpl instanceof ch0.j)) {
                    StringBuilder sb6 = new StringBuilder("request CgiFinderGetTopicFeed fail, errType=");
                    ch0.j jVar = (ch0.j) thM314exceptionOrNullimpl;
                    sb6.append(jVar.f23797e);
                    sb6.append(" errCode=");
                    sb6.append(jVar.f23798f);
                    sb6.append(" fail:");
                    sb6.append(jVar.f23799g);
                    m2.e("Finder.FinderCoursePreviewItemUIC", sb6.toString(), null);
                }
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
            objB3 = ((Result) obj).getValue();
        }
        if (Result.m318isSuccessimpl(objB3)) {
            d51 d51Var = (d51) objB3;
            lVar.f337384n = d51Var.getByteString(2);
            lVar.f337380g = d51Var.getInteger(11) == 1;
            m2.j("Finder.FinderCoursePreviewItemUIC", "request CgiFinderGetCollectionList success, data: " + d51Var.getList(1).size() + ", lastBuffer: " + lVar.f337384n + ", continueFlage: " + lVar.f337380g, null);
            LinkedList<FinderObject> list = d51Var.getList(1);
            kotlin.jvm.internal.o.f(list, "getObject(...)");
            ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
            for (FinderObject finderObject : list) {
                o30 o30Var = FinderItem.Companion;
                kotlin.jvm.internal.o.d(finderObject);
                arrayList.add(new a2(o30Var.a(finderObject, 64)));
            }
            lVar.f337378e.addAll(arrayList);
            kotlinx.coroutines.o0 o0Var = p1.f293214a;
            f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            g gVar = new g(lVar, this.f337328h, null);
            this.f337324d = objB3;
            this.f337325e = 2;
            if (kotlinx.coroutines.l.g(f3Var, gVar, this) == aVar) {
                return aVar;
            }
            obj2 = objB3;
            objB3 = obj2;
        }
        thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objB3);
        if (thM314exceptionOrNullimpl != null) {
            StringBuilder sb62 = new StringBuilder("request CgiFinderGetTopicFeed fail, errType=");
            ch0.j jVar2 = (ch0.j) thM314exceptionOrNullimpl;
            sb62.append(jVar2.f23797e);
            sb62.append(" errCode=");
            sb62.append(jVar2.f23798f);
            sb62.append(" fail:");
            sb62.append(jVar2.f23799g);
            m2.e("Finder.FinderCoursePreviewItemUIC", sb62.toString(), null);
        }
        return oh5.f0.f319900a;
    }
}
