package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Intent;
import com.tencent.mm.autogen.events.FinderPostRefFeedCommentEvent;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.wz0;

/* loaded from: classes2.dex */
public final class uf extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ m82.h f128016d;

    /* renamed from: e */
    public final /* synthetic */ FinderPostRefFeedCommentEvent f128017e;

    /* renamed from: f */
    public final /* synthetic */ ag f128018f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uf(m82.h hVar, Continuation continuation, FinderPostRefFeedCommentEvent finderPostRefFeedCommentEvent, ag agVar) {
        super(2, continuation);
        this.f128016d = hVar;
        this.f128017e = finderPostRefFeedCommentEvent;
        this.f128018f = agVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new uf(this.f128016d, continuation, this.f128017e, this.f128018f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        uf ufVar = (uf) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        ufVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        FinderObject finderObject = (FinderObject) ((wz0) ((m82.i) this.f128016d).f303345b).getCustom(2);
        if (finderObject != null) {
            FinderItem finderItemA = FinderItem.Companion.a(finderObject, 32);
            cl2.k kVar = cl2.k.f24702a;
            cl2.j jVar = cl2.j.f24690b;
            kVar.n(finderItemA, cl2.j.f24700l);
            Intent intent = new Intent();
            intent.putExtra("feed_object_id", finderObject.getId());
            intent.putExtra("KEY_COMMENT_ID", this.f128017e.f51660g.f214153c);
            intent.putExtra("from_pat", true);
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Jd(this.f128018f.getActivity(), intent);
        }
        return oh5.f0.f319900a;
    }
}
