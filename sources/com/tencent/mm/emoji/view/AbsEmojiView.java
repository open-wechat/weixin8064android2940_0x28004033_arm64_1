package com.tencent.mm.emoji.view;

import android.content.Context;
import android.util.AttributeSet;
import bv4.m;
import bv4.n0;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.feature.emoji.api.k6;
import com.tencent.mm.plugin.gif.MMAnimateView;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import mq.a;
import mq.b;
import mq.l;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001:\u0002\u0006\u0012B'\b\u0007\u0012\u0006\u0010*\u001a\u00020)\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+\u0012\b\b\u0002\u0010-\u001a\u00020\u0002\u00a2\u0006\u0004\b.\u0010/J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u001a\u0010\u000b\u001a\u00020\u00068\u0016X\u0096\u0004\u00a2\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0019\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010!\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R(\u0010(\u001a\u0004\u0018\u00010\"2\b\u0010#\u001a\u0004\u0018\u00010\"8F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'\u00a8\u00060"}, d2 = {"Lcom/tencent/mm/emoji/view/AbsEmojiView;", "Lcom/tencent/mm/plugin/gif/MMAnimateView;", "", "status", "Loh5/f0;", "setStatusNotify", "Lmq/a;", "n", "Lmq/a;", "getDelegate", "()Lmq/a;", "delegate", "o", "I", "getStatus", "()I", "setStatus", "(I)V", "Lmq/b;", "p", "Lmq/b;", "getStatusListener", "()Lmq/b;", "setStatusListener", "(Lmq/b;)V", "statusListener", "", "q", "Z", "getGameUseCover", "()Z", "setGameUseCover", "(Z)V", "gameUseCover", "Lcom/tencent/mm/api/IEmojiInfo;", "value", "getEmojiInfo", "()Lcom/tencent/mm/api/IEmojiInfo;", "setEmojiInfo", "(Lcom/tencent/mm/api/IEmojiInfo;)V", "emojiInfo", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "emojisdk-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public abstract class AbsEmojiView extends MMAnimateView {

    /* renamed from: n, reason: from kotlin metadata */
    public final a delegate;

    /* renamed from: o, reason: from kotlin metadata */
    public int status;

    /* renamed from: p, reason: from kotlin metadata */
    public b statusListener;

    /* renamed from: q, reason: from kotlin metadata */
    public boolean gameUseCover;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbsEmojiView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    public a getDelegate() {
        return this.delegate;
    }

    public final IEmojiInfo getEmojiInfo() {
        return ((l) getDelegate()).f306176c;
    }

    public final boolean getGameUseCover() {
        return this.gameUseCover;
    }

    public final int getStatus() {
        return this.status;
    }

    public final b getStatusListener() {
        return this.statusListener;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        getDelegate().destroy();
        super.onDetachedFromWindow();
    }

    public final void setEmojiInfo(IEmojiInfo iEmojiInfo) {
        l lVar = (l) getDelegate();
        lVar.f306176c = iEmojiInfo;
        lVar.reload();
    }

    public final void setGameUseCover(boolean z16) {
        this.gameUseCover = z16;
    }

    public final void setStatus(int i16) {
        this.status = i16;
    }

    public final void setStatusListener(b bVar) {
        this.statusListener = bVar;
    }

    public final void setStatusNotify(int i16) {
        this.status = i16;
        b bVar = this.statusListener;
        if (bVar != null) {
            bVar.a(i16);
        }
    }

    public /* synthetic */ AbsEmojiView(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsEmojiView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        m mVarC = n0.c(k6.class);
        o.d(mVarC);
        this.delegate = new l(this);
        this.gameUseCover = true;
    }
}
