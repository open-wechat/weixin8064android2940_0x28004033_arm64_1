package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.util.AttributeSet;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.emoji.view.EmojiStatusView;
import kotlin.Metadata;
import org.chromium.base.BaseSwitches;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\b\u0010\"\u001a\u0004\u0018\u00010!\u0012\u0006\u0010#\u001a\u00020\u0002\u00a2\u0006\u0004\b$\u0010%B\u001b\b\u0016\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\b\u0010\"\u001a\u0004\u0018\u00010!\u00a2\u0006\u0004\b$\u0010&R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\r\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\n\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\bR6\u0010\u0018\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001e\u001a\u00020\u00198\u0016X\u0096\u0004\u00a2\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\u00a8\u0006'"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/FinderLiveEmojiView;", "Lcom/tencent/mm/emoji/view/EmojiStatusView;", "", "s", "I", "getEmojiMaxSize", "()I", "setEmojiMaxSize", "(I)V", "emojiMaxSize", "t", "getEmojiMinSize", "setEmojiMinSize", "emojiMinSize", "Lkotlin/Function2;", "", "", "Loh5/f0;", "u", "Ldi5/p;", "getDownloadListener", "()Ldi5/p;", "setDownloadListener", "(Ldi5/p;)V", "downloadListener", "Lmq/a;", BaseSwitches.V, "Lmq/a;", "getDelegate", "()Lmq/a;", "delegate", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class FinderLiveEmojiView extends EmojiStatusView {

    /* renamed from: r, reason: collision with root package name */
    public final String f109499r;

    /* renamed from: s, reason: collision with root package name and from kotlin metadata */
    public int emojiMaxSize;

    /* renamed from: t, reason: collision with root package name and from kotlin metadata */
    public int emojiMinSize;

    /* renamed from: u, reason: collision with root package name and from kotlin metadata */
    public di5.p downloadListener;

    /* renamed from: v, reason: collision with root package name and from kotlin metadata */
    public final mq.a delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveEmojiView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.f109499r = "MicroMsg.FinderLiveEmojiView";
        this.emojiMaxSize = context.getResources().getDimensionPixelSize(R.dimen.f36543dn);
        this.emojiMinSize = context.getResources().getDimensionPixelSize(R.dimen.f36526d7);
        com.tencent.mm.feature.emoji.api.k6 k6Var = (com.tencent.mm.feature.emoji.api.k6) bv4.n0.c(com.tencent.mm.feature.emoji.api.k6.class);
        v5 v5Var = new v5(this);
        ((com.tencent.mm.feature.emoji.b2) k6Var).getClass();
        this.delegate = new mq.m(this, v5Var);
    }

    @Override // com.tencent.mm.emoji.view.AbsEmojiView
    public mq.a getDelegate() {
        return this.delegate;
    }

    public final di5.p getDownloadListener() {
        return this.downloadListener;
    }

    public final int getEmojiMaxSize() {
        return this.emojiMaxSize;
    }

    public final int getEmojiMinSize() {
        return this.emojiMinSize;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getEmojiInfo() == null || getStatus() == 1) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("reload onAttachedToWindow ");
        IEmojiInfo emojiInfo = getEmojiInfo();
        sb6.append(emojiInfo != null ? emojiInfo.getMd5() : null);
        com.tencent.mm.sdk.platformtools.m2.j(this.f109499r, sb6.toString(), null);
        getDelegate().reload();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i16, int i17) {
        int intrinsicWidth;
        int intrinsicHeight;
        super.onMeasure(i16, i17);
        if (getStatus() == 1 || getEmojiInfo() == null) {
            intrinsicWidth = getIntrinsicWidth();
            intrinsicHeight = getIntrinsicHeight();
        } else {
            kotlin.jvm.internal.o.d(getEmojiInfo());
            intrinsicWidth = (int) (r3.h0() * getEmojiDensityScale());
            kotlin.jvm.internal.o.d(getEmojiInfo());
            intrinsicHeight = (int) (r4.s1() * getEmojiDensityScale());
            if (intrinsicWidth <= 0) {
                intrinsicWidth = this.emojiMaxSize;
            }
            if (intrinsicHeight <= 0) {
                intrinsicHeight = this.emojiMaxSize;
            }
            if (intrinsicWidth <= 0) {
                intrinsicWidth = 0;
            }
            if (intrinsicHeight <= 0) {
                intrinsicHeight = 0;
            }
        }
        if (intrinsicWidth <= 0) {
            intrinsicWidth = this.emojiMaxSize;
        }
        if (intrinsicHeight <= 0) {
            intrinsicHeight = this.emojiMaxSize;
        }
        int i18 = this.emojiMinSize;
        if (intrinsicHeight < i18 || intrinsicWidth < i18) {
            if (intrinsicWidth < intrinsicHeight) {
                intrinsicHeight = (int) (intrinsicHeight * (i18 / intrinsicWidth));
                intrinsicWidth = i18;
            } else if (intrinsicHeight < intrinsicWidth) {
                intrinsicWidth = (int) (intrinsicWidth * (i18 / intrinsicHeight));
                intrinsicHeight = i18;
            } else {
                intrinsicWidth = i18;
                intrinsicHeight = intrinsicWidth;
            }
        }
        int i19 = this.emojiMaxSize;
        if (intrinsicWidth > i19 || intrinsicHeight > i19) {
            if (intrinsicWidth > intrinsicHeight) {
                intrinsicHeight = (int) (intrinsicHeight * (i19 / intrinsicWidth));
                intrinsicWidth = i19;
            } else if (intrinsicHeight > intrinsicWidth) {
                intrinsicWidth = (int) (intrinsicWidth * (i19 / intrinsicHeight));
                intrinsicHeight = i19;
            } else {
                intrinsicWidth = i19;
                intrinsicHeight = intrinsicWidth;
            }
        }
        setMeasuredDimension(intrinsicWidth, intrinsicHeight);
    }

    public final void setDownloadListener(di5.p pVar) {
        this.downloadListener = pVar;
    }

    public final void setEmojiMaxSize(int i16) {
        this.emojiMaxSize = i16;
    }

    public final void setEmojiMinSize(int i16) {
        this.emojiMinSize = i16;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinderLiveEmojiView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }
}
