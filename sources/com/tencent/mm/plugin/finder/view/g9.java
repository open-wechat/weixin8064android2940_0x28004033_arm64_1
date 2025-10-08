package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.R;
import wq4.rv1;
import wq4.xu4;

/* loaded from: classes2.dex */
public final class g9 implements e10.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderFeedLiveNoticeView f124239a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f124240b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ rv1 f124241c;

    public g9(FinderFeedLiveNoticeView finderFeedLiveNoticeView, boolean z16, rv1 rv1Var) {
        this.f124239a = finderFeedLiveNoticeView;
        this.f124240b = z16;
        this.f124241c = rv1Var;
    }

    @Override // e10.n
    public void a(boolean z16) {
        xu4 xu4Var = (xu4) this.f124241c.getCustom(10);
        boolean z17 = false;
        if (xu4Var != null && xu4Var.getBoolean(0)) {
            z17 = true;
        }
        int i16 = FinderFeedLiveNoticeView.f123297q;
        FinderFeedLiveNoticeView finderFeedLiveNoticeView = this.f124239a;
        if (this.f124240b) {
            tw4.u7.m(finderFeedLiveNoticeView.getContext(), finderFeedLiveNoticeView.getContext().getString(R.string.e0o));
            return;
        }
        String string = z17 ? finderFeedLiveNoticeView.getContext().getString(R.string.e0k) : finderFeedLiveNoticeView.getContext().getString(R.string.e0j);
        kotlin.jvm.internal.o.d(string);
        tw4.u7.m(finderFeedLiveNoticeView.getContext(), string);
    }
}
