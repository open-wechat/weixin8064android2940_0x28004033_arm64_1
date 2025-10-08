package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.plugin.finder.view.notice.NoticeStatusView;
import wq4.al2;
import wq4.rv1;

/* loaded from: classes2.dex */
public final class h9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rv1 f124305d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f124306e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ al2 f124307f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderFeedLiveNoticeView f124308g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f124309h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f124310i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Long f124311m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ NoticeStatusView f124312n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h9(rv1 rv1Var, int i16, al2 al2Var, FinderFeedLiveNoticeView finderFeedLiveNoticeView, String str, Context context, Long l16, NoticeStatusView noticeStatusView) {
        super(0);
        this.f124305d = rv1Var;
        this.f124306e = i16;
        this.f124307f = al2Var;
        this.f124308g = finderFeedLiveNoticeView;
        this.f124309h = str;
        this.f124310i = context;
        this.f124311m = l16;
        this.f124312n = noticeStatusView;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        l9.d(this.f124305d, this.f124306e, this.f124307f, this.f124308g, this.f124309h, this.f124310i, this.f124311m, this.f124312n);
        return oh5.f0.f319900a;
    }
}
