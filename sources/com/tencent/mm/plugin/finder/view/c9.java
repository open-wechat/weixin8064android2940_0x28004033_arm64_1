package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.plugin.finder.view.notice.NoticeStatusView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.rv1;
import wq4.xu4;

/* loaded from: classes2.dex */
public final class c9 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f123917d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f123918e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ko2.e0 f123919f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ NoticeStatusView f123920g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ FinderFeedLiveNoticeView f123921h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c9(di5.a aVar, ko2.e0 e0Var, NoticeStatusView noticeStatusView, FinderFeedLiveNoticeView finderFeedLiveNoticeView, Continuation continuation) {
        super(2, continuation);
        this.f123918e = aVar;
        this.f123919f = e0Var;
        this.f123920g = noticeStatusView;
        this.f123921h = finderFeedLiveNoticeView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c9(this.f123918e, this.f123919f, this.f123920g, this.f123921h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f123917d;
        ko2.e0 e0Var = this.f123919f;
        di5.a aVar2 = this.f123918e;
        NoticeStatusView noticeStatusView = this.f123920g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            xu4 xu4Var = (xu4) ((rv1) aVar2.invoke()).getCustom(10);
            boolean z16 = false;
            if (xu4Var != null && xu4Var.getBoolean(0)) {
                z16 = true;
            }
            if (z16) {
                e0Var.a();
                this.f123917d = 1;
                if (noticeStatusView.a(1, this) == aVar) {
                    return aVar;
                }
                FinderFeedLiveNoticeView.a(this.f123921h);
            } else {
                this.f123917d = 2;
                if (noticeStatusView.a(1, this) == aVar) {
                    return aVar;
                }
                e0Var.w(noticeStatusView.getUsername(), (rv1) aVar2.invoke(), null);
            }
        } else if (i16 == 1) {
            ResultKt.throwOnFailure(obj);
            FinderFeedLiveNoticeView.a(this.f123921h);
        } else {
            if (i16 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            e0Var.w(noticeStatusView.getUsername(), (rv1) aVar2.invoke(), null);
        }
        return oh5.f0.f319900a;
    }
}
