package cj2;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import oe2.p4;
import wq4.q04;

/* loaded from: classes2.dex */
public final class f0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f24075d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f24076e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i1 f24077f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(BaseFinderFeed baseFinderFeed, i1 i1Var, Continuation continuation) {
        super(2, continuation);
        this.f24076e = baseFinderFeed;
        this.f24077f = i1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        f0 f0Var = new f0(this.f24076e, this.f24077f, continuation);
        f0Var.f24075d = obj;
        return f0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        f0 f0Var = (f0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        f0Var.invokeSuspend(f0Var2);
        return f0Var2;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        oh5.f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        i1 i1Var = this.f24077f;
        BaseFinderFeed baseFinderFeed = this.f24076e;
        if (baseFinderFeed != null) {
            q04 first = baseFinderFeed.getFeedObject().getMediaList().getFirst();
            ej2.h hVar = ej2.h.f221756a;
            long itemId = baseFinderFeed.getItemId();
            kotlin.jvm.internal.o.d(first);
            p4 p4VarC = hVar.c(itemId, first, true);
            FinderItem feedObject = baseFinderFeed.getFeedObject();
            String strM = p4VarC.m();
            a0 a0Var = i1.f24092w;
            i1Var.l(feedObject, strM, "unreadCache");
            m2.j(i1Var.f24096c, "checkPreloadUnreadFeedVideo: preload unread feed, feedid=".concat(ah0.v.t(baseFinderFeed.getItemId())), null);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.j(i1Var.f24096c, "checkPreloadUnreadFeedVideo: do not have unread cache feed", null);
        }
        return f0Var2;
    }
}
