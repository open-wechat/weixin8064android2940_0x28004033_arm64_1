package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.res.Resources;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.widget.TextView;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u00105\u001a\u000204\u0012\n\b\u0002\u00107\u001a\u0004\u0018\u000106\u0012\b\b\u0002\u00108\u001a\u00020\u000f\u00a2\u0006\u0004\b9\u0010:R*\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR*\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\u0005\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\tR\"\u0010\u0016\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u001e\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\"\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b \u0010\u001b\"\u0004\b!\u0010\u001dR\"\u0010&\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b#\u0010\u0019\u001a\u0004\b$\u0010\u001b\"\u0004\b%\u0010\u001dR*\u0010+\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u000f8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b(\u0010\u0011\u001a\u0004\b)\u0010\u0013\"\u0004\b*\u0010\u0015R*\u00103\u001a\u00020,2\u0006\u0010'\u001a\u00020,8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102\u00a8\u0006;"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderCountDownTextView;", "Landroid/widget/TextView;", "Lkotlin/Function0;", "Loh5/f0;", "d", "Ldi5/a;", "getCountDownFinishCallback", "()Ldi5/a;", "setCountDownFinishCallback", "(Ldi5/a;)V", "countDownFinishCallback", "e", "getCountDownPreloadCallback", "setCountDownPreloadCallback", "countDownPreloadCallback", "", "f", "I", "getWordingResId", "()I", "setWordingResId", "(I)V", "wordingResId", "", "g", "J", "getRemainTimeMs", "()J", "setRemainTimeMs", "(J)V", "remainTimeMs", "h", "getPreloadRemainMs", "setPreloadRemainMs", "preloadRemainMs", "i", "getTotalCountDownMs", "setTotalCountDownMs", "totalCountDownMs", "value", "m", "getFinishWordingResId", "setFinishWordingResId", "finishWordingResId", "", "n", "Z", "getKeepFinish", "()Z", "setKeepFinish", "(Z)V", "keepFinish", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderCountDownTextView extends TextView {

    /* renamed from: d, reason: from kotlin metadata */
    public di5.a countDownFinishCallback;

    /* renamed from: e, reason: from kotlin metadata */
    public di5.a countDownPreloadCallback;

    /* renamed from: f, reason: from kotlin metadata */
    public int wordingResId;

    /* renamed from: g, reason: from kotlin metadata */
    public long remainTimeMs;

    /* renamed from: h, reason: from kotlin metadata */
    public long preloadRemainMs;

    /* renamed from: i, reason: from kotlin metadata */
    public long totalCountDownMs;

    /* renamed from: m, reason: from kotlin metadata */
    public int finishWordingResId;

    /* renamed from: n, reason: from kotlin metadata */
    public boolean keepFinish;

    /* renamed from: o */
    public CountDownTimer f123197o;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinderCountDownTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }

    public final void a() throws Resources.NotFoundException {
        CountDownTimer countDownTimer = this.f123197o;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.f123197o = null;
        this.remainTimeMs = -1L;
        c();
        this.totalCountDownMs = 0L;
        this.countDownFinishCallback = null;
    }

    public final void b() throws Resources.NotFoundException {
        long j16 = this.totalCountDownMs;
        if (j16 == 0) {
            return;
        }
        long j17 = this.remainTimeMs;
        if (j17 != -1 && j17 != 0) {
            j16 = j17;
        }
        CountDownTimer countDownTimer = this.f123197o;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.f123197o = null;
        p7 p7Var = new p7(j16, this);
        this.f123197o = p7Var;
        p7Var.start();
        c();
    }

    public final void c() throws Resources.NotFoundException {
        if (this.keepFinish) {
            setText(this.finishWordingResId > 0 ? getResources().getString(this.finishWordingResId) : null);
            return;
        }
        if (this.wordingResId != 0) {
            long j16 = this.remainTimeMs;
            if (j16 != -1) {
                long j17 = 1000;
                if (j16 / j17 != 0) {
                    string = getResources().getString(this.wordingResId, Long.valueOf(this.remainTimeMs / j17));
                } else if (this.finishWordingResId > 0) {
                    string = getResources().getString(this.finishWordingResId);
                }
            } else if (this.totalCountDownMs != 0) {
                string = getResources().getString(this.wordingResId, Long.valueOf(this.totalCountDownMs / 1000));
            }
            setText(string);
        }
    }

    public final di5.a getCountDownFinishCallback() {
        return this.countDownFinishCallback;
    }

    public final di5.a getCountDownPreloadCallback() {
        return this.countDownPreloadCallback;
    }

    public final int getFinishWordingResId() {
        return this.finishWordingResId;
    }

    public final boolean getKeepFinish() {
        return this.keepFinish;
    }

    public final long getPreloadRemainMs() {
        return this.preloadRemainMs;
    }

    public final long getRemainTimeMs() {
        return this.remainTimeMs;
    }

    public final long getTotalCountDownMs() {
        return this.totalCountDownMs;
    }

    public final int getWordingResId() {
        return this.wordingResId;
    }

    public final void setCountDownFinishCallback(di5.a aVar) {
        this.countDownFinishCallback = aVar;
    }

    public final void setCountDownPreloadCallback(di5.a aVar) {
        this.countDownPreloadCallback = aVar;
    }

    public final void setFinishWordingResId(int i16) throws Resources.NotFoundException {
        this.finishWordingResId = i16;
        c();
    }

    public final void setKeepFinish(boolean z16) throws Resources.NotFoundException {
        this.keepFinish = z16;
        c();
    }

    public final void setPreloadRemainMs(long j16) {
        this.preloadRemainMs = j16;
    }

    public final void setRemainTimeMs(long j16) {
        this.remainTimeMs = j16;
    }

    public final void setTotalCountDownMs(long j16) {
        this.totalCountDownMs = j16;
    }

    public final void setWordingResId(int i16) {
        this.wordingResId = i16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderCountDownTextView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.remainTimeMs = -1L;
        this.finishWordingResId = -1;
    }
}
