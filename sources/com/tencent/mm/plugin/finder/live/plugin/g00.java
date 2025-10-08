package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.plugin.finder.view.notice.NoticeStatusView;

/* loaded from: classes3.dex */
public final class g00 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i00 f106689d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f106690e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ko2.e0 f106691f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ NoticeStatusView f106692g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g00(i00 i00Var, di5.a aVar, ko2.e0 e0Var, NoticeStatusView noticeStatusView) {
        super(0);
        this.f106689d = i00Var;
        this.f106690e = aVar;
        this.f106691f = e0Var;
        this.f106692g = noticeStatusView;
    }

    @Override // di5.a
    public Object invoke() {
        i00 i00Var = this.f106689d;
        kotlinx.coroutines.l.d(i00Var.f106928e.f363005i, null, null, new f00(this.f106690e, this.f106691f, this.f106692g, i00Var, null), 3, null);
        return oh5.f0.f319900a;
    }
}
