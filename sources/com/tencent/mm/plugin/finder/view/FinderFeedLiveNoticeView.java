package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import kotlin.Metadata;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f\u00a2\u0006\u0004\b!\u0010\"B%\b\u0016\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\u0006\u0010$\u001a\u00020#\u00a2\u0006\u0004\b!\u0010%R0\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR*\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0016\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u001b\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019\u00a8\u0006&"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderFeedLiveNoticeView;", "Landroid/widget/LinearLayout;", "Lkotlin/Function1;", "", "Loh5/f0;", "h", "Ldi5/l;", "getClickBtnCall", "()Ldi5/l;", "setClickBtnCall", "(Ldi5/l;)V", "clickBtnCall", "Lkotlin/Function0;", "i", "Ldi5/a;", "getOnNoticeDoNotShowClicked", "()Ldi5/a;", "setOnNoticeDoNotShowClicked", "(Ldi5/a;)V", "onNoticeDoNotShowClicked", "m", "Z", "isNeedShowNoticeNotShowBtn", "()Z", "setNeedShowNoticeNotShowBtn", "(Z)V", "n", "isAutoCloseAfterSubscribe", "setAutoCloseAfterSubscribe", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderFeedLiveNoticeView extends LinearLayout {

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f123297q = 0;

    /* renamed from: d, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f123298d;

    /* renamed from: e, reason: collision with root package name */
    public kotlinx.coroutines.q2 f123299e;

    /* renamed from: f, reason: collision with root package name */
    public final String f123300f;

    /* renamed from: g, reason: collision with root package name */
    public final View f123301g;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public di5.l clickBtnCall;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public di5.a onNoticeDoNotShowClicked;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public boolean isNeedShowNoticeNotShowBtn;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public boolean isAutoCloseAfterSubscribe;

    /* renamed from: o, reason: collision with root package name */
    public long f123306o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f123307p;

    public FinderFeedLiveNoticeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f123298d = kotlinx.coroutines.y0.b();
        this.f123300f = "Finder.FinderFeedLiveNoticeView";
        setOrientation(0);
        View viewInflate = com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.ahy, this);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f123301g = viewInflate;
        viewInflate.setOnClickListener(new t8(this));
        x52.nl nlVar = x52.nl.f420402a;
        this.f123307p = ((Number) ((o32.g) ((oh5.n) x52.nl.V0).getValue()).p()).intValue() == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(com.tencent.mm.plugin.finder.view.FinderFeedLiveNoticeView r40) {
        /*
            Method dump skipped, instructions count: 682
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.FinderFeedLiveNoticeView.a(com.tencent.mm.plugin.finder.view.FinderFeedLiveNoticeView):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01cf A[PHI: r11
  0x01cf: PHI (r11v25 int) = (r11v9 int), (r11v21 int), (r11v22 int) binds: [B:26:0x01cd, B:39:0x01ee, B:30:0x01d7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0307  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(android.content.Context r34, wq4.rv1 r35, java.lang.String r36, boolean r37, java.lang.Long r38) {
        /*
            Method dump skipped, instructions count: 1049
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.FinderFeedLiveNoticeView.b(android.content.Context, wq4.rv1, java.lang.String, boolean, java.lang.Long):void");
    }

    public final di5.l getClickBtnCall() {
        return this.clickBtnCall;
    }

    public final di5.a getOnNoticeDoNotShowClicked() {
        return this.onNoticeDoNotShowClicked;
    }

    public final void setAutoCloseAfterSubscribe(boolean z16) {
        this.isAutoCloseAfterSubscribe = z16;
    }

    public final void setClickBtnCall(di5.l lVar) {
        this.clickBtnCall = lVar;
    }

    public final void setNeedShowNoticeNotShowBtn(boolean z16) {
        this.isNeedShowNoticeNotShowBtn = z16;
    }

    public final void setOnNoticeDoNotShowClicked(di5.a aVar) {
        this.onNoticeDoNotShowClicked = aVar;
    }

    public FinderFeedLiveNoticeView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f123298d = kotlinx.coroutines.y0.b();
        this.f123300f = "Finder.FinderFeedLiveNoticeView";
        setOrientation(0);
        View viewInflate = com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.ahy, this);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f123301g = viewInflate;
        viewInflate.setOnClickListener(new t8(this));
        x52.nl nlVar = x52.nl.f420402a;
        this.f123307p = ((Number) ((o32.g) ((oh5.n) x52.nl.V0).getValue()).p()).intValue() == 1;
    }
}
