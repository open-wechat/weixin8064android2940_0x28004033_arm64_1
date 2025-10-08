package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.d51;

/* loaded from: classes2.dex */
public final class wl extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f128205d;

    /* renamed from: e, reason: collision with root package name */
    public int f128206e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ cm f128207f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ sf2.q6 f128208g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wl(cm cmVar, sf2.q6 q6Var, Continuation continuation) {
        super(2, continuation);
        this.f128207f = cmVar;
        this.f128208g = q6Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new wl(this.f128207f, this.f128208g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((wl) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objB3;
        Object obj2;
        Throwable thM314exceptionOrNullimpl;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f128206e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            com.tencent.mm.sdk.platformtools.m2.j("FinderHorizontalCollectionUIC", "loadCollection request CgiFinderGetTopicFeed", null);
            cm cmVar = this.f128207f;
            sf2.q6 q6Var = this.f128208g;
            this.f128206e = 1;
            objB3 = cm.B3(cmVar, q6Var, this);
            if (objB3 == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj2 = this.f128205d;
                ResultKt.throwOnFailure(obj);
                objB3 = obj2;
                thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objB3);
                if (thM314exceptionOrNullimpl != null && (thM314exceptionOrNullimpl instanceof ch0.j)) {
                    StringBuilder sb6 = new StringBuilder("loadCollection request CgiFinderGetTopicFeed fail, errType=");
                    ch0.j jVar = (ch0.j) thM314exceptionOrNullimpl;
                    sb6.append(jVar.f23797e);
                    sb6.append(" errCode=");
                    sb6.append(jVar.f23798f);
                    sb6.append(" fail:");
                    sb6.append(jVar.f23799g);
                    com.tencent.mm.sdk.platformtools.m2.e("FinderHorizontalCollectionUIC", sb6.toString(), null);
                }
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
            objB3 = ((Result) obj).getValue();
        }
        cm cmVar2 = this.f128207f;
        sf2.q6 q6Var2 = this.f128208g;
        if (Result.m318isSuccessimpl(objB3)) {
            d51 d51Var = (d51) objB3;
            cmVar2.f125995h = d51Var.getByteString(2);
            int i17 = 0;
            cmVar2.I3(d51Var.getInteger(11) == 1);
            cmVar2.J3(d51Var.getInteger(10) == 1);
            com.tencent.mm.sdk.platformtools.m2.j("FinderHorizontalCollectionUIC", "loadCollection request CgiFinderGetTopicFeed success, data: " + d51Var.getList(1).size() + "lastBuffer: " + cmVar2.f125995h + ", downContinue: " + cmVar2.f125997m + ", upContinue: " + cmVar2.f125996i, null);
            LinkedList list = d51Var.getList(1);
            kotlin.jvm.internal.o.f(list, "getObject(...)");
            for (Object obj3 : list) {
                int i18 = i17 + 1;
                if (i17 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                FinderObject finderObject = (FinderObject) obj3;
                com.tencent.mm.plugin.finder.storage.o30 o30Var = FinderItem.Companion;
                kotlin.jvm.internal.o.d(finderObject);
                FinderItem finderItemA = o30Var.a(finderObject, 64);
                ArrayList arrayList = cmVar2.f125993f.f115399a;
                com.tencent.mm.plugin.finder.playlist.a2 a2Var = new com.tencent.mm.plugin.finder.playlist.a2(finderItemA);
                a2Var.f115354f = q6Var2.f355546d;
                a2Var.f115353e = cmVar2.E3().getItemId();
                if (a2Var.getItemId() == cmVar2.E3().getItemId()) {
                    cmVar2.f126000p = a2Var;
                    a2Var.f115352d = true;
                }
                arrayList.add(a2Var);
                i17 = i18;
            }
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            vl vlVar = new vl(cmVar2, null);
            this.f128205d = objB3;
            this.f128206e = 2;
            if (kotlinx.coroutines.l.g(f3Var, vlVar, this) == aVar) {
                return aVar;
            }
            obj2 = objB3;
            objB3 = obj2;
        }
        thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objB3);
        if (thM314exceptionOrNullimpl != null) {
            StringBuilder sb62 = new StringBuilder("loadCollection request CgiFinderGetTopicFeed fail, errType=");
            ch0.j jVar2 = (ch0.j) thM314exceptionOrNullimpl;
            sb62.append(jVar2.f23797e);
            sb62.append(" errCode=");
            sb62.append(jVar2.f23798f);
            sb62.append(" fail:");
            sb62.append(jVar2.f23799g);
            com.tencent.mm.sdk.platformtools.m2.e("FinderHorizontalCollectionUIC", sb62.toString(), null);
        }
        return oh5.f0.f319900a;
    }
}
