package com.tencent.mm.ui.chatting.viewitems.mvvmview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import bv4.n0;
import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.pluginsdk.ui.emoji.RTChattingEmojiView;
import com.tencent.mm.storage.emotion.EmojiInfo;
import cu1.h;
import gz.g;
import ju0.f;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import oh5.f0;
import qt1.s;
import yw0.p;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u00a2\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\n\u001a\u00020\u00038\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\u000e\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011\u00a8\u0006\u001a"}, d2 = {"Lcom/tencent/mm/ui/chatting/viewitems/mvvmview/ChattingEmojiMvvmView;", "Lcom/tencent/mm/mvvm/MvvmView;", "Lju0/f;", "Lcom/tencent/mm/pluginsdk/ui/emoji/RTChattingEmojiView;", "f", "Lcom/tencent/mm/pluginsdk/ui/emoji/RTChattingEmojiView;", "getContent", "()Lcom/tencent/mm/pluginsdk/ui/emoji/RTChattingEmojiView;", "setContent", "(Lcom/tencent/mm/pluginsdk/ui/emoji/RTChattingEmojiView;)V", "content", "", "g", "Z", "isEmojiInited", "()Z", "setEmojiInited", "(Z)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "def", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class ChattingEmojiMvvmView extends MvvmView<f> {

    /* renamed from: f, reason: from kotlin metadata */
    public RTChattingEmojiView content;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean isEmojiInited;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChattingEmojiMvvmView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.mvvm.MvvmView
    public View a(Context context) {
        o.g(context, "context");
        RTChattingEmojiView rTChattingEmojiView = new RTChattingEmojiView(context);
        setContent(rTChattingEmojiView);
        return rTChattingEmojiView;
    }

    @Override // com.tencent.mm.mvvm.MvvmView
    public void c(p pVar, p pVar2) {
        f fVar = (f) pVar2;
        if (fVar == null) {
            return;
        }
        if (!this.isEmojiInited) {
            int iO = fVar.o();
            if (iO == 0) {
                getContent().a();
                RTChattingEmojiView content = getContent();
                content.getClass();
                content.addView(content.f180397m, new FrameLayout.LayoutParams(-2, -2));
            } else if (iO == 1) {
                getContent().a();
                RTChattingEmojiView content2 = getContent();
                content2.getClass();
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.gravity = 3;
                content2.addView(content2.f180397m, layoutParams);
            } else if (iO == 2) {
                getContent().a();
                RTChattingEmojiView content3 = getContent();
                content3.getClass();
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
                layoutParams2.gravity = 5;
                content3.addView(content3.f180397m, layoutParams2);
            }
            this.isEmojiInited = true;
        }
        EmojiInfo emojiInfoN = ((h) ((g) ((s) n0.c(s.class))).aa()).N(fVar.p());
        if (emojiInfoN == null) {
            return;
        }
        getContent().c(emojiInfoN, fVar.k(), fVar.o() == 2, fVar.r());
        RTChattingEmojiView content4 = getContent();
        String strM = fVar.m();
        f0 f0Var = null;
        if (!(strM.length() > 0)) {
            strM = null;
        }
        if (strM == null) {
            strM = ((h) ((g) ((s) n0.c(s.class))).aa()).u(emojiInfoN.getMd5());
        }
        content4.setContentDescription(strM);
        View.OnClickListener onClickListener = fVar.f284178d;
        if (onClickListener != null) {
            getContent().setOnClickListener(onClickListener);
            f0Var = f0.f319900a;
        }
        if (f0Var == null) {
            getContent().setOnClickListener(new wz4.g(this, fVar));
        }
        getContent().setOnLongClickListener(fVar.f284179e);
        getContent().setOnTouchListener(fVar.f284180f);
    }

    public final RTChattingEmojiView getContent() {
        RTChattingEmojiView rTChattingEmojiView = this.content;
        if (rTChattingEmojiView != null) {
            return rTChattingEmojiView;
        }
        o.o("content");
        throw null;
    }

    public final void setContent(RTChattingEmojiView rTChattingEmojiView) {
        o.g(rTChattingEmojiView, "<set-?>");
        this.content = rTChattingEmojiView;
    }

    public final void setEmojiInited(boolean z16) {
        this.isEmojiInited = z16;
    }

    public /* synthetic */ ChattingEmojiMvvmView(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChattingEmojiMvvmView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
    }
}
