package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.autogen.events.FinderPostRefFeedCommentEvent;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.al2;

/* loaded from: classes2.dex */
public final class vf extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f128107d;

    /* renamed from: e, reason: collision with root package name */
    public int f128108e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ag f128109f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderItem f128110g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ FinderPostRefFeedCommentEvent f128111h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vf(ag agVar, FinderItem finderItem, FinderPostRefFeedCommentEvent finderPostRefFeedCommentEvent, Continuation continuation) {
        super(2, continuation);
        this.f128109f = agVar;
        this.f128110g = finderItem;
        this.f128111h = finderPostRefFeedCommentEvent;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new vf(this.f128109f, this.f128110g, this.f128111h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((vf) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objC;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f128108e;
        ag agVar = this.f128109f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            al2 al2VarD = np2.c.d(agVar.getActivity());
            FinderItem finderItem = this.f128110g;
            g32.w3 w3Var = new g32.w3(finderItem.getId(), finderItem.getObjectNonceId(), al2VarD != null ? al2VarD.getInteger(5) : 0, 2, "", true, null, null, 0L, null, false, false, null, al2VarD, 0, null, false, null, null, null, null, null, 0, 0, null, null, 67100608, null);
            this.f128108e = 1;
            objC = m82.g.c(w3Var, null, this, 1, null);
            if (objC == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
            objC = obj;
        }
        m82.h hVar = (m82.h) objC;
        if (hVar instanceof m82.i) {
            th5.l context = hVar.f303344a;
            if (context == null) {
                context = getContext();
            }
            uf ufVar = new uf(hVar, null, this.f128111h, agVar);
            this.f128107d = hVar;
            this.f128108e = 2;
            if (kotlinx.coroutines.l.g(context, ufVar, this) == aVar) {
                return aVar;
            }
        }
        return oh5.f0.f319900a;
    }
}
