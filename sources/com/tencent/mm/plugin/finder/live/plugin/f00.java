package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.plugin.finder.view.notice.NoticeStatusView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.rv1;
import wq4.xu4;

/* loaded from: classes3.dex */
public final class f00 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f106581d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f106582e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ko2.e0 f106583f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ NoticeStatusView f106584g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ i00 f106585h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f00(di5.a aVar, ko2.e0 e0Var, NoticeStatusView noticeStatusView, i00 i00Var, Continuation continuation) {
        super(2, continuation);
        this.f106582e = aVar;
        this.f106583f = e0Var;
        this.f106584g = noticeStatusView;
        this.f106585h = i00Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f00(this.f106582e, this.f106583f, this.f106584g, this.f106585h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f00) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f106581d;
        ko2.e0 e0Var = this.f106583f;
        di5.a aVar2 = this.f106582e;
        NoticeStatusView noticeStatusView = this.f106584g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            xu4 xu4Var = (xu4) ((rv1) aVar2.invoke()).getCustom(10);
            boolean z16 = false;
            if (xu4Var != null && xu4Var.getBoolean(0)) {
                z16 = true;
            }
            if (z16) {
                e0Var.a();
                this.f106581d = 1;
                if (noticeStatusView.a(1, this) == aVar) {
                    return aVar;
                }
                i00.a(this.f106585h, noticeStatusView);
            } else {
                this.f106581d = 2;
                if (noticeStatusView.a(1, this) == aVar) {
                    return aVar;
                }
                e0Var.w(noticeStatusView.getUsername(), (rv1) aVar2.invoke(), null);
            }
        } else if (i16 == 1) {
            ResultKt.throwOnFailure(obj);
            i00.a(this.f106585h, noticeStatusView);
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
